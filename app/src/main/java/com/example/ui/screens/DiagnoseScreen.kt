package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.AcBrand
import com.example.model.AcSymptom
import com.example.model.AcSystemType
import com.example.model.SymptomCategory
import com.example.ui.DiagnosaUiState
import com.example.ui.components.BrandSelectorRow
import com.example.ui.components.SectionHeader

@Composable
fun DiagnoseScreen(
  uiState: DiagnosaUiState,
  onSelectBrand: (AcBrand?) -> Unit,
  onSelectSystemType: (AcSystemType) -> Unit,
  onSelectCategory: (SymptomCategory?) -> Unit,
  onToggleSymptom: (String) -> Unit,
  onQuickCheckSymptom: (String) -> Unit,
  onNavigateToResults: () -> Unit,
  onClearSymptoms: () -> Unit,
  modifier: Modifier = Modifier,
) {
  Box(modifier = modifier.fillMaxSize()) {
    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(bottom = if (uiState.diagnosedResults.isNotEmpty()) 112.dp else 24.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      // Hero diagnostic banner
      item {
        DiagnoseHeroHeader(
          selectedBrand = uiState.selectedBrand,
          selectedCount = uiState.selectedSymptomIds.size,
          resultCount = uiState.diagnosedResults.size,
          onClear = onClearSymptoms,
        )
      }

      // Brand selector & system type
      item {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          SectionHeader(
            title = "1. Pilih Merek & Tipe AC",
            subtitle = "Opsional — agar kode part & cara penanganan makin akurat",
          )
          BrandSelectorRow(
            selectedBrand = uiState.selectedBrand,
            onSelectBrand = onSelectBrand,
          )
          SingleChoiceSegmentedButtonRow(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
          ) {
            AcSystemType.entries.forEachIndexed { index, type ->
              SegmentedButton(
                selected = uiState.selectedSystemType == type,
                onClick = { onSelectSystemType(type) },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = AcSystemType.entries.size),
                label = {
                  Text(
                    text = type.label,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    style = MaterialTheme.typography.labelMedium,
                  )
                },
                modifier = Modifier.testTag("system_type_${type.name.lowercase()}"),
              )
            }
          }
        }
      }

      // Brand-specific official diagnostic hint card
      if (uiState.selectedBrand != null) {
        item {
          val brand = uiState.selectedBrand
          Surface(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
          ) {
            Row(
              modifier = Modifier.padding(12.dp),
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              verticalAlignment = Alignment.Top,
            ) {
              Icon(
                imageVector = Icons.Filled.Info,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(20.dp),
              )
              Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                  text = "Merek ${brand.displayName} (${brand.inverterSeriesName})",
                  style = MaterialTheme.typography.labelLarge,
                  color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
                Text(
                  text = "${brand.officialCodeHint} • Freon umum: ${brand.refrigerantTypical}",
                  style = MaterialTheme.typography.bodySmall,
                  color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
              }
            }
          }
        }
      }

      // Symptom category filter chips
      item {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          SectionHeader(
            title = "2. Klik Kerusakan / Gejala AC",
            subtitle = "Klik untuk memilih beberapa gejala, atau tekan 'Cek Langsung'",
            trailingContent =
              if (uiState.selectedSymptomIds.isNotEmpty()) {
                {
                  TextButton(
                    onClick = onClearSymptoms,
                    modifier = Modifier.testTag("reset_symptoms_button"),
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Refresh,
                      contentDescription = null,
                      modifier = Modifier.size(16.dp),
                    )
                    Spacer(Modifier.width(4.dp))
                    Text("Reset (${uiState.selectedSymptomIds.size})")
                  }
                }
              } else null,
          )
          LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            item {
              FilterChip(
                selected = uiState.selectedSymptomCategory == null,
                onClick = { onSelectCategory(null) },
                label = { Text("Semua Gejala") },
                modifier = Modifier.testTag("category_chip_all"),
              )
            }
            items(SymptomCategory.entries) { category ->
              FilterChip(
                selected = uiState.selectedSymptomCategory == category,
                onClick = {
                  onSelectCategory(if (uiState.selectedSymptomCategory == category) null else category)
                },
                label = { Text(category.title) },
                modifier = Modifier.testTag("category_chip_${category.name.lowercase()}"),
              )
            }
          }
        }
      }

      // Symptoms interactive list with 1-tap direct arrow AND multi-select
      items(uiState.visibleSymptoms, key = { it.id }) { symptom ->
        val isSelected = uiState.selectedSymptomIds.contains(symptom.id)
        SymptomSelectionCard(
          symptom = symptom,
          isSelected = isSelected,
          onToggle = { onToggleSymptom(symptom.id) },
          onQuickCheck = { onQuickCheckSymptom(symptom.id) },
          modifier = Modifier.padding(horizontal = 16.dp),
        )
      }
    }

    // Floating cheerful CTA bar when 1 or more symptoms are clicked
    AnimatedVisibility(
      visible = uiState.diagnosedResults.isNotEmpty(),
      enter = fadeIn() + slideInVertically { it / 2 },
      exit = fadeOut() + slideOutVertically { it / 2 },
      modifier = Modifier.align(Alignment.BottomCenter).padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
      val topResult = uiState.diagnosedResults.first()
      Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 8.dp,
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary),
      ) {
        Column(
          modifier = Modifier.fillMaxWidth().padding(12.dp),
          verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
          ) {
            Text(
              text = "${uiState.selectedSymptomIds.size} Gejala Dipilih • ${uiState.diagnosedResults.size} Solusi Ditemukan",
              style = MaterialTheme.typography.labelLarge,
              color = MaterialTheme.colorScheme.primary,
            )
            Text(
              text = "${topResult.matchScorePercent}% Cocok",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
          }
          Button(
            onClick = onNavigateToResults,
            shape = RoundedCornerShape(14.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp),
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("open_diagnosis_results_button"),
          ) {
            Text(
              text = "Lihat Kerusakan & Cara Penanganan",
              maxLines = 1,
              overflow = TextOverflow.Ellipsis,
            )
            Spacer(Modifier.width(6.dp))
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = null,
              modifier = Modifier.size(18.dp),
            )
          }
        }
      }
    }
  }
}

@Composable
private fun DiagnoseHeroHeader(
  selectedBrand: AcBrand?,
  selectedCount: Int,
  resultCount: Int,
  onClear: () -> Unit,
) {
  Box(
    modifier =
      Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 8.dp)
        .clip(RoundedCornerShape(20.dp))
        .background(
          Brush.linearGradient(
            colors =
              listOf(
                MaterialTheme.colorScheme.primary,
                MaterialTheme.colorScheme.tertiary,
              )
          )
        )
        .padding(18.dp),
  ) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.22f),
          shape = RoundedCornerShape(50),
        ) {
          Text(
            text = selectedBrand?.let { "Merek: ${it.displayName}" } ?: "Semua Merek AC",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
          )
        }
        if (selectedCount > 0) {
          Surface(
            color = MaterialTheme.colorScheme.onPrimary,
            shape = RoundedCornerShape(50),
            modifier = Modifier.clickable(onClick = onClear),
          ) {
            Text(
              text = "$selectedCount Gejala • $resultCount Solusi",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
              modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            )
          }
        }
      }
      Text(
        text = "Cek Kerusakan AC",
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onPrimary,
      )
      Text(
        text = "Klik gejala kerusakan di bawah ini untuk langsung diarahkan ke komponen penyebab, gambar, serta cara penanganannya.",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.94f),
      )
    }
  }
}

@Composable
private fun SymptomSelectionCard(
  symptom: AcSymptom,
  isSelected: Boolean,
  onToggle: () -> Unit,
  onQuickCheck: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val containerColor =
    if (isSelected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
    else MaterialTheme.colorScheme.surfaceContainer
  val borderColor =
    if (isSelected) MaterialTheme.colorScheme.primary
    else MaterialTheme.colorScheme.outlineVariant

  Card(
    onClick = onToggle,
    modifier = modifier.fillMaxWidth().minimumInteractiveComponentSize().testTag("symptom_card_${symptom.id}"),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = containerColor),
    border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, borderColor),
  ) {
    Column(
      modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
      ) {
        Surface(
          modifier = Modifier.size(40.dp),
          shape = CircleShape,
          color =
            if (isSelected) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.surfaceContainerHigh,
        ) {
          Box(contentAlignment = Alignment.Center) {
            Icon(
              imageVector = categoryIcon(symptom.category),
              contentDescription = null,
              tint =
                if (isSelected) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(20.dp),
            )
          }
        }

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
          Text(
            text = symptom.title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface,
          )
          Text(
            text = symptom.description,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
          )
        }

        Icon(
          imageVector = if (isSelected) Icons.Filled.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
          contentDescription = if (isSelected) "Gejala dipilih" else "Pilih gejala",
          tint = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
          modifier = Modifier.size(24.dp),
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = symptom.category.title,
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Surface(
          onClick = onQuickCheck,
          color = MaterialTheme.colorScheme.surfaceContainerHigh,
          shape = RoundedCornerShape(50),
          border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
          modifier = Modifier.testTag("quick_check_${symptom.id}"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = "Cek Penanganan",
              style = MaterialTheme.typography.labelMedium,
              color = MaterialTheme.colorScheme.primary,
            )
            Icon(
              imageVector = Icons.AutoMirrored.Filled.ArrowForward,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(14.dp),
            )
          }
        }
      }
    }
  }
}

private fun categoryIcon(category: SymptomCategory): ImageVector =
  when (category) {
    SymptomCategory.COOLING -> Icons.Filled.AcUnit
    SymptomCategory.WATER_ICE -> Icons.Filled.WaterDrop
    SymptomCategory.SOUND_VIBRATION -> Icons.Filled.VolumeUp
    SymptomCategory.POWER_ERROR -> Icons.Filled.ElectricBolt
    SymptomCategory.AIR_ODOR -> Icons.Filled.CleaningServices
  }
