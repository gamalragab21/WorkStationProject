package net.workSation.workstationexampleapp.ui.componetns

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import net.workSation.workstationexampleapp.R
import net.workSation.workstationexampleapp.ui.models.Animal
import net.workSation.workstationexampleapp.ui.models.AnimalType
import net.worksation.core.common.data.model.exception.PetsException


@Composable
internal fun ShowUnAuthorizedDialog(
    dialogVisibleState: Boolean, onDismiss: () -> Unit,
) {
    MSAAlertDialog(
        dialogVisibleState,
        stringResource(R.string.error),
        stringResource(R.string.session_expired),
        okButtonText = stringResource(R.string.ok),
        onOK = {
            onDismiss()
        })
}

@Composable
internal fun ShowAlertDialog(
    exception: PetsException,
    dialogVisibleState: Boolean,
    onRetry: () -> Unit,
    onDismiss: () -> Unit,
) {
    val title = when (exception) {
        is PetsException.Local -> stringResource(R.string.invalid_inputs)

        is PetsException.Server -> stringResource(R.string.connection_error_title)

        is PetsException.Client.Unauthorized -> stringResource(R.string.unauthorized_title)

        else -> stringResource(net.worksation.core.R.string.error_unexpected_message)
    }

    MSAAlertDialog(
        dialogVisibleState,
        title,
        exception.message.orEmpty()
            .ifEmpty { stringResource(net.worksation.core.R.string.error_io_unexpected_message) },
        okButtonText = stringResource(R.string.ok),
        dismissButtonText = stringResource(R.string.retry_button),
        onDismissClick = {
            onRetry()
        },
        onOK = {
            onDismiss()
        })
}


@Composable
private fun MSAAlertDialog(
    dialogVisibility: Boolean,
    title: String,
    content: String,
    okButtonText: String,
    onOK: () -> Unit,
    dismissButtonText: String? = null, // Optional second button
    onDismissClick: (() -> Unit)? = null,
    onDismiss: () -> Unit = {},
    image: Int? = null
) {
    if (!dialogVisibility) return

    Dialog(onDismissRequest = { onDismiss() }) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth()
                .background(Color.White, shape = RoundedCornerShape(12.dp))
                .verticalScroll(rememberScrollState())
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceAround,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                image?.let {
                    Image(
                        painter = painterResource(it),
                        contentDescription = null,
                        modifier = Modifier.size(100.dp)
                    )
                }

                Spacer(
                    modifier = Modifier.size(15.dp)
                )
                Text(
                    title,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start
                )

                Spacer(
                    modifier = Modifier.size(7.dp)
                )
                Text(
                    content,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Start
                )

                Spacer(
                    modifier = Modifier.size(5.dp)
                )
                Row(
                    horizontalArrangement = if (dismissButtonText != null) Arrangement.SpaceAround else Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = okButtonText,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.clickable { onOK() }
                    )

                    dismissButtonText?.let {
                        Text(
                            text = it,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.clickable { onDismissClick?.invoke() }
                        )
                    }
                }

                Spacer(
                    modifier = Modifier.size(15.dp)
                )
            }
        }
    }
}

@Composable
fun AnimatedCircularProgressWithLogo(
    logoRes: Int = R.drawable.pets_logo, // Using Int for drawable resource
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 8.dp,
    size: Dp = 200.dp,
    logoSize: Dp = 60.dp, // Made logo larger
    animationDuration: Int = 2000 // Duration in milliseconds
) {
    // Infinite animation for progress
    val infiniteTransition = rememberInfiniteTransition(label = "progress_animation")
    val progress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = animationDuration,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "progress"
    )

    // Rotation animation for logo border
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = animationDuration + 500, // Slightly different speed
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    // Center the entire dialog on screen
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f)), // Semi-transparent background
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = modifier.size(size),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val canvasSize = this.size
                val strokeWidthPx = strokeWidth.toPx()
                val radius = (canvasSize.minDimension - strokeWidthPx) / 2

                // Background circle (light green)
                drawCircle(
                    color = Color(0xFFE8F5E8), // Light green background
                    radius = radius,
                    style = Stroke(width = strokeWidthPx, cap = StrokeCap.Round)
                )

                // Animated progress arc with gradient
                val sweepAngle = 360f * progress
                val startAngle = -90f // Start from top

                val gradient = Brush.sweepGradient(
                    colors = listOf(
                        Color(0xFF4CAF50), // Green
                        Color(0xFF66BB6A), // Lighter green
                        Color(0xFF4CAF50)  // Back to green
                    ),
                    center = Offset(canvasSize.width / 2, canvasSize.height / 2)
                )

                drawArc(
                    brush = gradient,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    style = Stroke(width = strokeWidthPx, cap = StrokeCap.Round),
                    topLeft = Offset(strokeWidthPx / 2, strokeWidthPx / 2),
                    size = Size(
                        canvasSize.width - strokeWidthPx,
                        canvasSize.height - strokeWidthPx
                    )
                )
            }

            // Animated logo container with rotating border
            Box(
                modifier = Modifier
                    .size(120.dp) // Slightly larger for border effect
                    .rotate(rotation) // Rotating animation
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFF4CAF50),
                                Color(0xFF2E7D32),
                                Color(0xFF4CAF50)
                            ),
                            radius = 60.dp.value
                        ),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                // Inner logo container (stationary)
                Box(
                    modifier = Modifier
                        .size(200.dp)
                        .rotate(-rotation) // Counter-rotate to keep logo upright
                        .background(
                            color = Color(0xFF4CAF50),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(logoRes),
                        contentDescription = "Logo",
                        modifier = Modifier
                            .size(logoSize)
                            .rotate(-rotation * 0.3f), // Subtle logo rotation
                        colorFilter = ColorFilter.tint(Color.White)
                    )
                }
            }

            // Additional animated border rings
            Canvas(modifier = Modifier.size(130.dp)) {
                val center = Offset(this.size.width / 2, this.size.height / 2)
                val borderRadius = 65.dp.toPx()

                // Animated dashed border
                drawCircle(
                    color = Color(0xFF66BB6A).copy(alpha = 0.6f),
                    radius = borderRadius,
                    center = center,
                    style = Stroke(
                        width = 2.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(
                            floatArrayOf(
                                10.dp.toPx() * (1 + progress * 0.5f),
                                5.dp.toPx()
                            ),
                            phase = rotation * 2
                        )
                    )
                )
            }
        }
    }

}

@Composable
fun AnimalTypeCard(
    type: AnimalType,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier
            .height(140.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            // Gradient background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                type.color.copy(alpha = 0.1f),
                                type.color.copy(alpha = 0.2f)
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(type.color, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(type.icon),
                        contentDescription = type.name,
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = type.name,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun AnimalCard(animal: Animal, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            // Animal Image Placeholder
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFFFF6B9D),
                                Color(0xFFFFA07A)
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.pets),
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(48.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .align(Alignment.CenterVertically)
            ) {
                Text(
                    text = animal.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = animal.breed,
                    fontSize = 14.sp,
                    color = Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    InfoChip(animal.age, Color(0xFFFF6B9D))
                    InfoChip(animal.gender, Color(0xFF9D4EDD))
                    InfoChip(animal.size, Color(0xFF4ECDC4))
                }
            }

            IconButton(
                onClick = { },
                modifier = Modifier.align(Alignment.Top)
            ) {
                Icon(
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = Color(0xFFFF6B9D)
                )
            }
        }
    }
}

@Composable
fun InfoChip(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = color
        )
    }
}


@Composable
fun DetailInfoCard(
    icon: ImageVector,
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color(0xFFFF6B9D),
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Text(
                text = label,
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun DetailSection(title: String, content: @Composable () -> Unit) {
    Column {
        Text(
            text = title,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(12.dp))
        content()
    }
}

@Composable
fun AttributeRow(label: String, value: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, fontSize = 14.sp)
        Icon(
            imageVector = if (value) Icons.Default.CheckCircle else Icons.Default.Close,
            contentDescription = null,
            tint = if (value) Color(0xFF4CAF50) else Color.Gray,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color(0xFFFF6B9D),
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = text,
            fontSize = 14.sp,
            color = Color.DarkGray
        )
    }
}