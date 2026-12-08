package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AcBrand
import com.example.model.AcComponent
import com.example.model.RepairActionType
import com.example.ui.DiagnosaUiState
import com.example.ui.components.ActionBadge
import com.example.ui.components.ComponentVisualImage

@Composable
fun ComponentsScreen(
  uiState: DiagnosaUiState,
  onSearchChange: (String) -> Unit,
  onSelectActionFilter: (RepairActionType?) -> Unit,
  onOpenComponentDetail: (String) -> Unit,
  onOpenManualBook: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(modifier = modifier.fillMaxSize()) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
      verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      Text(
        text = "Katalog Komponen AC",
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.onSurface,
      )
      OutlinedTextField(
        value = uiState.componentSearchQuery,
        onValueChange = onSearchChange,
        placeholder = { Text("Cari komponen, merek, atau kode part...") },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = stringResource(R.string.cd_cari)) },
        trailingIcon =
          if (uiState.componentSearchQuery.isNotEmpty()) {
            {
              IconButton(onClick = { onSearchChange("") }) {
                Icon(Icons.Filled.Close, contentDescription = stringResource(R.string.cd_hapus_cari))
              }
            }
          } else null,
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth().testTag("component_search_input"),
      )
    }

    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      item {
        FilterChip(
          selected = uiState.componentActionFilter == null,
          onClick = { onSelectActionFilter(null) },
          label = { Text("Semua (${uiState.filteredComponents.size})") },
        )
      }
      items(RepairActionType.entries) { actionType ->
        FilterChip(
          selected = uiState.componentActionFilter == actionType,
          onClick = {
            onSelectActionFilter(if (uiState.componentActionFilter == actionType) null else actionType)
          },
          label = { Text(actionType.shortBadge) },
        )
      }
    }

    Spacer(Modifier.height(6.dp))

    LazyColumn(
      modifier = Modifier.fillMaxSize(),
      contentPadding = PaddingValues(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      if (uiState.filteredComponents.isEmpty()) {
        item {
          Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
          ) {
            Text(
              text = "Komponen tidak ditemukan. Coba ubah kata kunci pencarian.",
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.padding(24.dp),
            )
          }
        }
      } else {
        items(uiState.filteredComponents, key = { it.id }) { component ->
          ComponentCatalogCard(
            component = component,
            selectedBrand = uiState.selectedBrand,
            onClick = { onOpenComponentDetail(component.id) },
            onOpenManual = { onOpenManualBook(component.manualBookId) },
          )
        }
      }
    }
  }
}

@Composable
private fun ComponentCatalogCard(
  component: AcComponent,
  selectedBrand: AcBrand?,
  onClick: () -> Unit,
  onOpenManual: () -> Unit,
) {
  Card(
    onClick = onClick,
    modifier = Modifier.fillMaxWidth().testTag("catalog_card_${component.id}"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
      ComponentVisualImage(
        visualType = component.visualType,
        contentDescription = "Ilustrasi ${component.name}",
        modifier = Modifier.fillMaxWidth().height(164.dp),
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        ActionBadge(actionType = component.actionType)
        Surface(
          color = MaterialTheme.colorScheme.surfaceContainerHigh,
          shape = RoundedCornerShape(6.dp),
        ) {
          Text(
            text = component.unitLocation,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
          )
        }
      }

      Text(
        text = component.name,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
      )
      Text(
        text = component.summary,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )

      val brandHighlight =
        selectedBrand?.let { b -> component.brandParts.firstOrNull { it.brand == b } }
      if (brandHighlight != null) {
        Text(
          text = "${brandHighlight.brand.displayName}: ${brandHighlight.partCode}",
          style = MaterialTheme.typography.labelSmall,
          color = MaterialTheme.colorScheme.primary,
        )
      } else {
        Text(
          text = "Merek Part: ${component.recommendedSparepartBrands.take(3).joinToString(" • ")}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.primary,
        )
      }

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Text(
          text = "Estimasi: ${component.estimatedTime}",
          style = MaterialTheme.typography.labelMedium,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        TextButton(onClick = onOpenManual) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.MenuBook,
            contentDescription = null,
            modifier = Modifier.size(16.dp),
          )
          Spacer(Modifier.width(4.dp))
          Text("Manual Book")
        }
      }
    }
  }
}
