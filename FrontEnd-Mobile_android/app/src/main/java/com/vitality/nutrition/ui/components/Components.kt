package com.vitality.nutrition.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vitality.nutrition.ui.theme.PrimaryGreen
import com.vitality.nutrition.ui.theme.SecondaryBlue

@Composable
fun LoadingView(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = PrimaryGreen)
    }
}

@Composable
fun ErrorView(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Oops!",
            style = MaterialTheme.typography.h4,
            color = MaterialTheme.colors.error,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.body2,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colors.onBackground.copy(alpha = 0.7f)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.primary)
        ) {
            Text("Retry", color = Color.White)
        }
    }
}

@Composable
fun EmptyView(
    message: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.body1,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colors.onBackground.copy(alpha = 0.5f)
        )
    }
}

@Composable
fun MacroRing(
    progress: Float,
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 10.dp
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 1000),
        label = "MacroProgress"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(8.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.size(90.dp)
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val sizeMin = size.minDimension
                val strokePx = strokeWidth.toPx()
                val radius = (sizeMin - strokePx) / 2f

                // Draw background arc
                drawCircle(
                    color = color.copy(alpha = 0.15f),
                    radius = radius,
                    style = Stroke(width = strokePx)
                )

                // Draw progress arc
                drawArc(
                    color = color,
                    startAngle = -90f,
                    sweepAngle = animatedProgress * 360f,
                    useCenter = false,
                    topLeft = Offset(strokePx / 2f, strokePx / 2f),
                    size = Size(radius * 2f, radius * 2f),
                    style = Stroke(width = strokePx, cap = StrokeCap.Round)
                )
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.subtitle1.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colors.onSurface
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.subtitle2.copy(fontSize = 10.sp),
                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                )
            }
        }
    }
}

@Composable
fun WaterGlass(
    currentMl: Int,
    targetMl: Int,
    modifier: Modifier = Modifier
) {
    val progress = (currentMl.toFloat() / targetMl.toFloat()).coerceIn(0f, 1f)
    val animatedHeightProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(durationMillis = 800),
        label = "WaterLevel"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .width(100.dp)
            .height(140.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height

            // 1. Draw glass outline (trapezoid cup)
            val glassPath = Path().apply {
                moveTo(width * 0.15f, height * 0.05f) // top-left
                lineTo(width * 0.25f, height * 0.95f) // bottom-left
                lineTo(width * 0.75f, height * 0.95f) // bottom-right
                lineTo(width * 0.85f, height * 0.05f) // top-right
                close()
            }

            // Draw glass shading/background
            drawPath(
                path = glassPath,
                color = Color.White.copy(alpha = 0.1f)
            )

            // Draw glass outer rim
            drawPath(
                path = glassPath,
                color = SecondaryBlue.copy(alpha = 0.4f),
                style = Stroke(width = 4f, cap = StrokeCap.Round)
            )

            // 2. Draw water fill level inside the cup boundaries
            val waterLevelHeight = height * 0.9f * animatedHeightProgress
            if (waterLevelHeight > 0) {
                // Calculate coordinates for water surface
                val topY = height * 0.95f - waterLevelHeight
                val leftX = width * 0.25f - ((width * 0.1f) * (waterLevelHeight / (height * 0.9f)))
                val rightX = width * 0.75f + ((width * 0.1f) * (waterLevelHeight / (height * 0.9f)))

                val waterPath = Path().apply {
                    moveTo(leftX, topY)
                    lineTo(width * 0.25f, height * 0.95f)
                    lineTo(width * 0.75f, height * 0.95f)
                    lineTo(rightX, topY)
                    close()
                }

                drawPath(
                    path = waterPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(SecondaryBlue.copy(alpha = 0.8f), SecondaryBlue),
                        startY = topY,
                        endY = height * 0.95f
                    )
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.offset(y = 10.dp)
        ) {
            Text(
                text = "${(progress * 100).toInt()}%",
                style = MaterialTheme.typography.h4.copy(fontWeight = FontWeight.Bold),
                color = if (progress > 0.4f) Color.White else MaterialTheme.colors.onBackground
            )
            Text(
                text = "$currentMl / $targetMl ml",
                style = MaterialTheme.typography.subtitle2.copy(fontSize = 10.sp),
                color = if (progress > 0.6f) Color.White.copy(alpha = 0.8f) else MaterialTheme.colors.onBackground.copy(alpha = 0.6f)
            )
        }
    }
}

@Composable
fun CommonCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    border: BorderStroke? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .let { if (onClick != null) it.clickable(onClick = onClick) else it },
        shape = RoundedCornerShape(24.dp),
        backgroundColor = MaterialTheme.colors.surface,
        contentColor = MaterialTheme.colors.onSurface,
        elevation = 1.dp,
        border = border ?: BorderStroke(1.dp, Color(0xFFF1F5F9)),
        content = {
            Column(content = content)
        }
    )
}

@Composable
fun AppButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(25.dp),
        colors = ButtonDefaults.buttonColors(
            backgroundColor = MaterialTheme.colors.primary,
            contentColor = Color.White
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.subtitle1.copy(
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        )
    }
}
