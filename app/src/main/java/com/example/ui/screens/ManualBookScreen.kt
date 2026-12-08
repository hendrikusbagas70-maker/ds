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
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import com.example.model.BrandErrorCode
import com.example.model.ManualBook
import com.example.ui.DiagnosaUiState
import com.example.ui.components.BrandSelectorRow
import com.example.ui.components.SectionHeader

@Composable
fun ManualBookScreen(
  uiState: DiagnosaUiState,
  onSelectBrand: (AcBrand?) -> Unit,
  onSearchChange: (String) -> Unit,
  onOpenManualBook: (String) -> Unit,
  onOpenComponentDetail: (String) -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyColumn(
    modifier = modifier.fillMaxSize(),
    contentPadding = PaddingValues(bottom = 24.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp),
  ) {
    item {
      Column(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = "Manual Book & Kode Error",
          style = MaterialTheme.typography.headlineMedium,
          color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
          text = "Panduan teknis pembongkaran, standar ukur multimeter, dan tabel kode error resmi per merek AC.",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        OutlinedTextField(
          value = uiState.manualSearchQuery,
          onValueChange = onSearchChange,
          placeholder = { Text("Cari kode error (mis. U4, CH05, H11) atau panduan...") },
          leadingIcon = { Icon(Icons.Filled.Search, contentDescription = stringResource(R.string.cd_cari)) },
          trailingIcon =
            if (uiState.manualSearchQuery.isNotEmpty()) {
              {
                IconButton(onClick = { onSearchChange("") }) {
                  Icon(Icons.Filled.Close, contentDescription = stringResource(R.string.cd_hapus_cari))
                }
              }
            } else null,
          singleLine = true,
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.fillMaxWidth().testTag("manual_search_input"),
        )
      }
    }

    item {
      BrandSelectorRow(
        selectedBrand = uiState.selectedBrand,
        onSelectBrand = onSelectBrand,
      )
    }

    // Error codes horizontal deck
    if (uiState.filteredErrorCodes.isNotEmpty()) {
      item {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          SectionHeader(
            title = "Kode Error Resmi (${uiState.filteredErrorCodes.size})",
            subtitle = "Klik kartu kode error untuk melihat komponen & manual perbaikannya",
          )
          LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
          ) {
            items(uiState.filteredErrorCodes, key = { it.id }) { errorCode ->
              ErrorCodeCard(
                errorCode = errorCode,
                onOpenManual = { onOpenManualBook(errorCode.manualBookId) },
                onOpenComponent = { onOpenComponentDetail(errorCode.componentId) },
              )
            }
          }
        }
      }
    }

    item {
      SectionHeader(
        title = "Daftar Buku Manual (${uiState.filteredManualBooks.size})",
        subtitle = "Lengkap dengan spesifikasi alat ukur dan checklist langkah kerja",
        modifier = Modifier.padding(top = 4.dp),
      )
    }

    items(uiState.filteredManualBooks, key = { it.id }) { manual ->
      val doneSteps =
        manual.steps.count { step ->
          uiState.checkedManualSteps.contains("${manual.id}:${step.stepNumber}")
        }
      ManualBookSummaryCard(
        manual = manual,
        completedSteps = doneSteps,
        onClick = { onOpenManualBook(manual.id) },
        modifier = Modifier.padding(horizontal = 16.dp),
      )
    }
  }
}

@Composable
private fun ErrorCodeCard(
  errorCode: BrandErrorCode,
  onOpenManual: () -> Unit,
  onOpenComponent: () -> Unit,
) {
  Card(
    onClick = onOpenManual,
    modifier = Modifier.width(268.dp).testTag("error_card_${errorCode.id}"),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          color = MaterialTheme.colorScheme.errorContainer,
          shape = RoundedCornerShape(8.dp),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Icon(
              imageVector = Icons.Filled.Warning,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.onErrorContainer,
              modifier = Modifier.size(14.dp),
            )
            Text(
              text = errorCode.code,
              style = MaterialTheme.typography.labelSmall,
              fontWeight = FontWeight.Bold,
              color = MaterialTheme.colorScheme.onErrorContainer,
            )
          }
        }
        Surface(
          color = MaterialTheme.colorScheme.primaryContainer,
          shape = RoundedCornerShape(50),
        ) {
          Text(
            text = errorCode.brand.displayName,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
          )
        }
      }

      Text(
        text = errorCode.meaning,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )
      Text(
        text = errorCode.actionHint,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        TextButton(onClick = onOpenComponent, contentPadding = PaddingValues(horizontal = 6.dp)) {
          Text("Lihat Part", style = MaterialTheme.typography.labelMedium)
        }
        TextButton(onClick = onOpenManual, contentPadding = PaddingValues(horizontal = 6.dp)) {
          Text("Buka Manual", style = MaterialTheme.typography.labelMedium)
          Spacer(Modifier.width(2.dp))
          Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(14.dp))
        }
      }
    }
  }
}

@Composable
private fun ManualBookSummaryCard(
  manual: ManualBook,
  completedSteps: Int,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val totalSteps = manual.steps.size.coerceAtLeast(1)
  val progress = completedSteps.toFloat() / totalSteps.toFloat()

  Card(
    onClick = onClick,
    modifier = modifier.fillMaxWidth().testTag("manual_card_${manual.id}"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
  ) {
    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Row(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Surface(
          color = MaterialTheme.colorScheme.primaryContainer,
          shape = RoundedCornerShape(12.dp),
          modifier = Modifier.size(44.dp),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.MenuBook,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onPrimaryContainer,
            modifier = Modifier.padding(10.dp),
          )
        }
        Column(modifier = Modifier.weight(1f)) {
          Text(
            text = manual.title,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
          )
          Text(
            text = manual.unitLocation,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary,
          )
        }
      }

      Text(
        text = manual.subtitle,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
      )

      Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
          Icon(
            imageVector = Icons.Filled.Schedule,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = "~${manual.estimatedMinutes} menit",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
          Icon(
            imageVector = Icons.Filled.Build,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = "${manual.steps.size} langkah kerja",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }

      if (completedSteps > 0) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
          LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth().height(6.dp),
          )
          Text(
            text = "$completedSteps dari ${manual.steps.size} langkah selesai ditandai",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
          )
        }
      }
    }
  }
}
