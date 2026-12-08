package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AcKnowledgeBase
import com.example.data.UserPrefsRepository
import com.example.model.AcBrand
import com.example.model.AcComponent
import com.example.model.AcSymptom
import com.example.model.AcSystemType
import com.example.model.BrandErrorCode
import com.example.model.DiagnosedResult
import com.example.model.ManualBook
import com.example.model.RepairActionType
import com.example.model.SymptomCategory
import kotlin.math.min
import kotlin.math.roundToInt
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DiagnosaUiState(
  val selectedBrand: AcBrand? = null,
  val selectedSystemType: AcSystemType = AcSystemType.ALL,
  val selectedSymptomCategory: SymptomCategory? = null,
  val selectedSymptomIds: Set<String> = emptySet(),
  val diagnosedResults: List<DiagnosedResult> = emptyList(),
  val componentSearchQuery: String = "",
  val componentActionFilter: RepairActionType? = null,
  val manualSearchQuery: String = "",
  val checkedManualSteps: Set<String> = emptySet(),
) {
  val visibleSymptoms: List<AcSymptom>
    get() =
      AcKnowledgeBase.symptoms.filter { symptom ->
        selectedSymptomCategory == null || symptom.category == selectedSymptomCategory
      }

  val filteredComponents: List<AcComponent>
    get() =
      AcKnowledgeBase.components.filter { comp ->
        val matchesAction =
          componentActionFilter == null || comp.actionType == componentActionFilter
        val matchesType =
          !(selectedSystemType == AcSystemType.INVERTER && comp.nonInverterPrimary)
        val q = componentSearchQuery.trim()
        val matchesQuery =
          q.isEmpty() ||
            comp.name.contains(q, ignoreCase = true) ||
            comp.summary.contains(q, ignoreCase = true) ||
            comp.unitLocation.contains(q, ignoreCase = true) ||
            comp.brandParts.any {
              it.partCode.contains(q, ignoreCase = true) ||
                it.brand.displayName.contains(q, ignoreCase = true)
            }
        matchesAction && matchesType && matchesQuery
      }

  val filteredErrorCodes: List<BrandErrorCode>
    get() =
      AcKnowledgeBase.brandErrorCodes.filter { err ->
        val matchesBrand = selectedBrand == null || err.brand == selectedBrand
        val q = manualSearchQuery.trim()
        val matchesQuery =
          q.isEmpty() ||
            err.code.contains(q, ignoreCase = true) ||
            err.meaning.contains(q, ignoreCase = true) ||
            err.brand.displayName.contains(q, ignoreCase = true)
        matchesBrand && matchesQuery
      }

  val filteredManualBooks: List<ManualBook>
    get() =
      AcKnowledgeBase.manualBooks.filter { manual ->
        val matchesBrand =
          selectedBrand == null || manual.applicableBrands.contains(selectedBrand)
        val q = manualSearchQuery.trim()
        val matchesQuery =
          q.isEmpty() ||
            manual.title.contains(q, ignoreCase = true) ||
            manual.subtitle.contains(q, ignoreCase = true) ||
            manual.steps.any {
              it.title.contains(q, ignoreCase = true) ||
                it.instruction.contains(q, ignoreCase = true)
            }
        matchesBrand && matchesQuery
      }
}

class DiagnosaAcViewModel(application: Application) : AndroidViewModel(application) {

  private val prefs = UserPrefsRepository(application.applicationContext)

  private data class LocalFilterState(
    val selectedSymptomCategory: SymptomCategory? = null,
    val selectedSymptomIds: Set<String> = emptySet(),
    val componentSearchQuery: String = "",
    val componentActionFilter: RepairActionType? = null,
    val manualSearchQuery: String = "",
  )

  private val localState = MutableStateFlow(LocalFilterState())

  val uiState: StateFlow<DiagnosaUiState> =
    combine(
      prefs.selectedBrandFlow,
      prefs.selectedSystemTypeFlow,
      prefs.checkedManualStepsFlow,
      localState,
    ) { brand, systemType, checkedSteps, local ->
      val results =
        computeDiagnosis(
          selectedSymptomIds = local.selectedSymptomIds,
          selectedBrand = brand,
          systemType = systemType,
        )
      DiagnosaUiState(
        selectedBrand = brand,
        selectedSystemType = systemType,
        selectedSymptomCategory = local.selectedSymptomCategory,
        selectedSymptomIds = local.selectedSymptomIds,
        diagnosedResults = results,
        componentSearchQuery = local.componentSearchQuery,
        componentActionFilter = local.componentActionFilter,
        manualSearchQuery = local.manualSearchQuery,
        checkedManualSteps = checkedSteps,
      )
    }.stateIn(
      scope = viewModelScope,
      started = SharingStarted.WhileSubscribed(5_000),
      initialValue = DiagnosaUiState(),
    )

  fun selectBrand(brand: AcBrand?) {
    viewModelScope.launch { prefs.saveSelectedBrand(brand) }
  }

  fun selectSystemType(type: AcSystemType) {
    viewModelScope.launch { prefs.saveSystemType(type) }
  }

  fun selectSymptomCategory(category: SymptomCategory?) {
    localState.update { it.copy(selectedSymptomCategory = category) }
  }

  fun toggleSymptom(symptomId: String) {
    localState.update { state ->
      val updated =
        if (state.selectedSymptomIds.contains(symptomId)) {
          state.selectedSymptomIds - symptomId
        } else {
          state.selectedSymptomIds + symptomId
        }
      state.copy(selectedSymptomIds = updated)
    }
  }

  fun selectQuickSymptom(symptomId: String) {
    localState.update { state ->
      state.copy(selectedSymptomIds = setOf(symptomId))
    }
  }

  fun clearSelectedSymptoms() {
    localState.update { it.copy(selectedSymptomIds = emptySet()) }
  }

  fun updateComponentSearch(query: String) {
    localState.update { it.copy(componentSearchQuery = query) }
  }

  fun selectComponentActionFilter(action: RepairActionType?) {
    localState.update { it.copy(componentActionFilter = action) }
  }

  fun updateManualSearch(query: String) {
    localState.update { it.copy(manualSearchQuery = query) }
  }

  fun toggleManualStep(manualId: String, stepNumber: Int) {
    viewModelScope.launch { prefs.toggleManualStep("$manualId:$stepNumber") }
  }

  fun resetManualChecklist(manualId: String) {
    viewModelScope.launch { prefs.clearManualChecklist(manualId) }
  }

  private fun computeDiagnosis(
    selectedSymptomIds: Set<String>,
    selectedBrand: AcBrand?,
    systemType: AcSystemType,
  ): List<DiagnosedResult> {
    if (selectedSymptomIds.isEmpty()) return emptyList()

    val selectedSymptoms = AcKnowledgeBase.symptoms.filter { it.id in selectedSymptomIds }

    return AcKnowledgeBase.components
      .mapNotNull { component ->
        if (systemType == AcSystemType.INVERTER && component.nonInverterPrimary) {
          return@mapNotNull null
        }

        val matched =
          selectedSymptoms.filter { sym -> component.symptomWeights.containsKey(sym.id) }
        if (matched.isEmpty()) return@mapNotNull null

        val rawWeightSum = matched.sumOf { component.symptomWeights[it.id] ?: 0 }
        val maxPossibleForSelection = selectedSymptoms.size * 50.0
        val coverageRatio = matched.size.toDouble() / selectedSymptoms.size.toDouble()
        val weightScore = (rawWeightSum / maxPossibleForSelection) * 70.0
        val coverageBonus = coverageRatio * 35.0
        val inverterBoost =
          if (systemType == AcSystemType.INVERTER && component.id == "comp_pcb_module") 10 else 0

        val percent = min(98, maxOf(35, (weightScore + coverageBonus + inverterBoost).roundToInt()))

        val matchedNames = matched.joinToString(", ") { "\"${it.title}\"" }
        val brandSuffix =
          if (selectedBrand != null) {
            val brandPart = component.brandParts.firstOrNull { it.brand == selectedBrand }
            if (brandPart != null) {
              " Pada AC ${selectedBrand.displayName}, periksa kode part ${brandPart.partCode}."
            } else {
              " Sesuaikan ukuran sparepart dengan spesifikasi unit ${selectedBrand.displayName}."
            }
          } else {
            ""
          }

        val actionSummary =
          when (component.actionType) {
            RepairActionType.REPLACE -> "Disarankan GANTI KOMPONEN bila hasil ukur menyimpang."
            RepairActionType.REPAIR_CLEAN -> "Umumnya cukup DIPERBAIKI / DICUCI tanpa ganti baru."
            RepairActionType.INSPECT_REFILL -> "Lakukan CEK KEBOCORAN dahulu sebelum isi ulang freon."
          }

        DiagnosedResult(
          component = component,
          matchScorePercent = percent,
          matchedSymptoms = matched,
          reasoning = "Cocok dengan $matchedNames. $actionSummary$brandSuffix",
        )
      }
      .sortedWith(
        compareByDescending<DiagnosedResult> { it.matchScorePercent }
          .thenByDescending { it.matchedSymptoms.size }
      )
  }
}
