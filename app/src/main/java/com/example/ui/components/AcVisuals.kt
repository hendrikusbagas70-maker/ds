package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.AcBrand
import com.example.model.ComponentVisualType
import com.example.model.RepairActionType
import com.example.ui.theme.BlueprintForest
import com.example.ui.theme.BlueprintGridGreen
import com.example.ui.theme.BlueprintMint
import com.example.ui.theme.BlueprintSage
import com.example.ui.theme.GreenOnPrimaryLight
import com.example.ui.theme.InspectWhiteGreenBg
import com.example.ui.theme.InspectWhiteGreenText
import com.example.ui.theme.RepairMintContainer
import com.example.ui.theme.RepairMintText
import com.example.ui.theme.ReplaceSolidGreen
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ComponentVisualImage(
  visualType: ComponentVisualType,
  contentDescription: String,
  modifier: Modifier = Modifier,
) {
  val drawableRes =
    when (visualType) {
      ComponentVisualType.PHOTO_CAPACITOR -> R.drawable.img_ac_capacitor_1796705279266
      ComponentVisualType.PHOTO_EVAPORATOR -> R.drawable.img_ac_evaporator_1796705279247
      ComponentVisualType.PHOTO_PCB_THERMISTOR -> R.drawable.img_ac_pcb_thermistor_1796705280586
      ComponentVisualType.PHOTO_COMPRESSOR_FAN -> R.drawable.img_ac_compressor_fan_1796705280736
      else -> null
    }

  Box(
    modifier =
      modifier
        .clip(RoundedCornerShape(14.dp))
        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
        .border(
          width = 1.dp,
          color = MaterialTheme.colorScheme.outlineVariant,
          shape = RoundedCornerShape(14.dp),
        ),
    contentAlignment = Alignment.Center,
  ) {
    if (drawableRes != null) {
      Image(
        painter = painterResource(id = drawableRes),
        contentDescription = contentDescription,
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop,
      )
    } else {
      TechnicalBlueprintDiagram(
        visualType = visualType,
        modifier = Modifier.fillMaxSize(),
      )
    }
  }
}

@Composable
private fun TechnicalBlueprintDiagram(
  visualType: ComponentVisualType,
  modifier: Modifier = Modifier,
) {
  val bgColor = Color(0xFFF3FDF6)
  val primaryLine = BlueprintForest

  Canvas(modifier = modifier.background(bgColor)) {
    // Blueprint grid
    val step = size.minDimension / 8f
    var x = step
    while (x < size.width) {
      drawLine(BlueprintGridGreen, Offset(x, 0f), Offset(x, size.height), strokeWidth = 1f)
      x += step
    }
    var y = step
    while (y < size.height) {
      drawLine(BlueprintGridGreen, Offset(0f, y), Offset(size.width, y), strokeWidth = 1f)
      y += step
    }

    when (visualType) {
      ComponentVisualType.DIAGRAM_DRAIN_PIPE -> drawDrainPipeDiagram(primaryLine)
      ComponentVisualType.DIAGRAM_BLOWER_WHEEL -> drawBlowerWheelDiagram(primaryLine)
      ComponentVisualType.DIAGRAM_FREON_VALVE -> drawFreonValveDiagram(primaryLine)
      ComponentVisualType.DIAGRAM_FILTER_SWING -> drawSwingReceiverDiagram(primaryLine)
      else -> Unit
    }
  }
}

private fun DrawScope.drawDrainPipeDiagram(lineColor: Color) {
  val w = size.width
  val h = size.height
  // Evaporator tray cross-section
  drawRoundRect(
    color = lineColor,
    topLeft = Offset(w * 0.14f, h * 0.22f),
    size = Size(w * 0.36f, h * 0.26f),
    cornerRadius = CornerRadius(8f, 8f),
    style = Stroke(width = 5f),
  )
  // Condensate water inside tray
  drawRect(
    color = BlueprintMint.copy(alpha = 0.35f),
    topLeft = Offset(w * 0.16f, h * 0.36f),
    size = Size(w * 0.32f, h * 0.10f),
  )
  // Sloped drain hose to outside
  val hosePath =
    Path().apply {
      moveTo(w * 0.50f, h * 0.41f)
      lineTo(w * 0.85f, h * 0.68f)
    }
  drawPath(hosePath, color = lineColor, style = Stroke(width = 14f, cap = StrokeCap.Round))
  drawPath(hosePath, color = BlueprintMint, style = Stroke(width = 6f, cap = StrokeCap.Round))

  // Water drops
  drawCircle(BlueprintMint, radius = 6f, center = Offset(w * 0.88f, h * 0.78f))
  drawCircle(BlueprintMint, radius = 4f, center = Offset(w * 0.88f, h * 0.88f))
}

private fun DrawScope.drawBlowerWheelDiagram(lineColor: Color) {
  val w = size.width
  val h = size.height
  // Cross-flow fan cylinder body
  drawRoundRect(
    color = lineColor,
    topLeft = Offset(w * 0.18f, h * 0.28f),
    size = Size(w * 0.64f, h * 0.44f),
    cornerRadius = CornerRadius(14f, 14f),
    style = Stroke(width = 5f),
  )
  // Blades along cylinder
  for (i in 1..9) {
    val bx = w * (0.18f + 0.64f * (i / 10f))
    drawLine(
      color = lineColor.copy(alpha = 0.75f),
      start = Offset(bx, h * 0.30f),
      end = Offset(bx, h * 0.70f),
      strokeWidth = 3f,
    )
  }
  // Left rubber bearing bushing
  drawCircle(
    color = BlueprintSage,
    radius = h * 0.11f,
    center = Offset(w * 0.15f, h * 0.50f),
    style = Stroke(width = 6f),
  )
  // Right motor shaft
  drawLine(
    color = BlueprintSage,
    start = Offset(w * 0.82f, h * 0.50f),
    end = Offset(w * 0.92f, h * 0.50f),
    strokeWidth = 8f,
    cap = StrokeCap.Round,
  )
}

private fun DrawScope.drawFreonValveDiagram(lineColor: Color) {
  val w = size.width
  val h = size.height
  // Copper pipes
  drawLine(
    color = BlueprintSage,
    start = Offset(w * 0.10f, h * 0.62f),
    end = Offset(w * 0.45f, h * 0.62f),
    strokeWidth = 10f,
    cap = StrokeCap.Round,
  )
  drawLine(
    color = BlueprintSage,
    start = Offset(w * 0.10f, h * 0.78f),
    end = Offset(w * 0.45f, h * 0.78f),
    strokeWidth = 14f,
    cap = StrokeCap.Round,
  )
  // Brass 3-way valve block
  drawRoundRect(
    color = BlueprintSage,
    topLeft = Offset(w * 0.44f, h * 0.54f),
    size = Size(w * 0.22f, h * 0.30f),
    cornerRadius = CornerRadius(8f, 8f),
    style = Stroke(width = 5f),
  )
  // Manifold pressure gauge dial on top
  val gaugeCenter = Offset(w * 0.72f, h * 0.34f)
  val radius = h * 0.20f
  drawCircle(color = lineColor, radius = radius, center = gaugeCenter, style = Stroke(width = 5f))
  drawCircle(color = BlueprintMint.copy(alpha = 0.2f), radius = radius - 3f, center = gaugeCenter)
  // Gauge needle
  val angleRad = -0.65f
  drawLine(
    color = BlueprintForest,
    start = gaugeCenter,
    end = Offset(
      gaugeCenter.x + cos(angleRad) * (radius * 0.75f),
      gaugeCenter.y + sin(angleRad) * (radius * 0.75f),
    ),
    strokeWidth = 4f,
    cap = StrokeCap.Round,
  )
  // Hose connecting gauge to valve
  drawLine(
    color = BlueprintMint,
    start = Offset(w * 0.55f, h * 0.54f),
    end = Offset(gaugeCenter.x - radius * 0.5f, gaugeCenter.y + radius * 0.8f),
    strokeWidth = 5f,
  )
}

private fun DrawScope.drawSwingReceiverDiagram(lineColor: Color) {
  val w = size.width
  val h = size.height
  // Stepper motor circle
  val center = Offset(w * 0.34f, h * 0.48f)
  drawCircle(color = lineColor, radius = h * 0.22f, center = center, style = Stroke(width = 5f))
  drawCircle(color = BlueprintSage, radius = h * 0.08f, center = center)
  // 5-pin wire ribbon
  for (i in -2..2) {
    drawLine(
      color = BlueprintMint,
      start = Offset(center.x + h * 0.22f, center.y + i * 7f),
      end = Offset(w * 0.74f, center.y + i * 7f),
      strokeWidth = 3f,
    )
  }
  // IR receiver module box
  drawRoundRect(
    color = lineColor,
    topLeft = Offset(w * 0.74f, h * 0.30f),
    size = Size(w * 0.15f, h * 0.36f),
    cornerRadius = CornerRadius(6f, 6f),
    style = Stroke(width = 4f),
  )
  drawCircle(
    color = BlueprintMint,
    radius = 7f,
    center = Offset(w * 0.815f, h * 0.42f),
  )
}

@Composable
fun ActionBadge(
  actionType: RepairActionType,
  modifier: Modifier = Modifier,
) {
  val (bgColor, fgColor, icon) =
    when (actionType) {
      RepairActionType.REPLACE ->
        Triple(
          ReplaceSolidGreen,
          GreenOnPrimaryLight,
          Icons.Filled.SwapHoriz,
        )
      RepairActionType.REPAIR_CLEAN ->
        Triple(
          RepairMintContainer,
          RepairMintText,
          Icons.Filled.Build,
        )
      RepairActionType.INSPECT_REFILL ->
        Triple(
          InspectWhiteGreenBg,
          InspectWhiteGreenText,
          Icons.Filled.Search,
        )
    }

  Surface(
    modifier = modifier.then(
      if (actionType == RepairActionType.INSPECT_REFILL) {
        Modifier.border(1.dp, fgColor.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
      } else {
        Modifier
      }
    ),
    color = bgColor,
    shape = RoundedCornerShape(8.dp),
  ) {
    Row(
      modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = fgColor,
        modifier = Modifier.size(14.dp),
      )
      Text(
        text = actionType.shortBadge,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = fgColor,
      )
    }
  }
}

@Composable
fun BrandSelectorRow(
  selectedBrand: AcBrand?,
  onSelectBrand: (AcBrand?) -> Unit,
  modifier: Modifier = Modifier,
) {
  LazyRow(
    modifier = modifier.fillMaxWidth(),
    contentPadding = PaddingValues(horizontal = 16.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    item {
      FilterChip(
        selected = selectedBrand == null,
        onClick = { onSelectBrand(null) },
        label = { Text("Semua Merek") },
        leadingIcon =
          if (selectedBrand == null) {
            {
              Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = null,
                modifier = Modifier.size(FilterChipDefaults.IconSize),
              )
            }
          } else null,
        modifier = Modifier.testTag("brand_chip_all"),
      )
    }
    items(AcBrand.entries) { brand ->
      val isSelected = selectedBrand == brand
      FilterChip(
        selected = isSelected,
        onClick = { onSelectBrand(if (isSelected) null else brand) },
        label = { Text(brand.displayName) },
        leadingIcon =
          if (isSelected) {
            {
              Icon(
                imageVector = Icons.Filled.Check,
                contentDescription = null,
                modifier = Modifier.size(FilterChipDefaults.IconSize),
              )
            }
          } else null,
        modifier = Modifier.testTag("brand_chip_${brand.name.lowercase()}"),
      )
    }
  }
}

@Composable
fun SectionHeader(
  title: String,
  subtitle: String? = null,
  trailingContent: (@Composable () -> Unit)? = null,
  modifier: Modifier = Modifier,
) {
  Row(
    modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Box(modifier = Modifier.weight(1f)) {
      androidx.compose.foundation.layout.Column {
        Text(
          text = title,
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold,
          color = MaterialTheme.colorScheme.onSurface,
        )
        if (!subtitle.isNullOrBlank()) {
          Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
          )
        }
      }
    }
    if (trailingContent != null) {
      Spacer(modifier = Modifier.width(8.dp))
      trailingContent()
    }
  }
}
