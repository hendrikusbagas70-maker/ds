package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AcBrand
import com.example.model.AcSystemType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "diagnosa_ac_prefs")

class UserPrefsRepository(private val context: Context) {

  private object Keys {
    val SELECTED_BRAND = stringPreferencesKey("selected_brand")
    val SELECTED_SYSTEM_TYPE = stringPreferencesKey("selected_system_type")
    val CHECKED_MANUAL_STEPS = stringSetPreferencesKey("checked_manual_steps")
  }

  val selectedBrandFlow: Flow<AcBrand?> =
    context.dataStore.data.map { prefs ->
      prefs[Keys.SELECTED_BRAND]?.let { name -> AcBrand.entries.firstOrNull { it.name == name } }
    }

  val selectedSystemTypeFlow: Flow<AcSystemType> =
    context.dataStore.data.map { prefs ->
      prefs[Keys.SELECTED_SYSTEM_TYPE]?.let { name ->
        AcSystemType.entries.firstOrNull { it.name == name }
      } ?: AcSystemType.ALL
    }

  val checkedManualStepsFlow: Flow<Set<String>> =
    context.dataStore.data.map { prefs -> prefs[Keys.CHECKED_MANUAL_STEPS] ?: emptySet() }

  suspend fun saveSelectedBrand(brand: AcBrand?) {
    context.dataStore.edit { prefs ->
      if (brand == null) {
        prefs.remove(Keys.SELECTED_BRAND)
      } else {
        prefs[Keys.SELECTED_BRAND] = brand.name
      }
    }
  }

  suspend fun saveSystemType(type: AcSystemType) {
    context.dataStore.edit { prefs -> prefs[Keys.SELECTED_SYSTEM_TYPE] = type.name }
  }

  suspend fun toggleManualStep(stepKey: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.CHECKED_MANUAL_STEPS] ?: emptySet()
      prefs[Keys.CHECKED_MANUAL_STEPS] =
        if (current.contains(stepKey)) current - stepKey else current + stepKey
    }
  }

  suspend fun clearManualChecklist(manualId: String) {
    context.dataStore.edit { prefs ->
      val current = prefs[Keys.CHECKED_MANUAL_STEPS] ?: emptySet()
      prefs[Keys.CHECKED_MANUAL_STEPS] = current.filterNot { it.startsWith("$manualId:") }.toSet()
    }
  }
}
