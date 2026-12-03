package compose

import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import model.Car
import model.CarColor
import model.CarPosition
import model.Direction

private const val carWidthPercent = 0.5f
private const val carHeightPercent = 0.75f

@Composable
fun Car(
    car: Car,
    color: CarColor,
    tileSize: Dp,
    modifier: Modifier = Modifier,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier.size(tileSize)
    ) {
        Canvas(modifier = Modifier.size(tileSize)) {
            val topLeft = when (car.direction) {
                Direction.UP -> Offset(
                    x = (tileSize.toPx() * (1 - carWidthPercent) / 2),
                    y = (tileSize.toPx() * (1 - carHeightPercent))
                )

                Direction.DOWN -> Offset(
                    x = (tileSize.toPx() * (1 - carWidthPercent) / 2),
                    y = 0f
                )

                Direction.LEFT -> Offset(
                    x = (tileSize.toPx() * (1 - carHeightPercent)),
                    y = (tileSize.toPx() * (1 - carWidthPercent) / 2)
                )

                Direction.RIGHT -> Offset(
                    x = 0f,
                    y = (tileSize.toPx() * (1 - carWidthPercent) / 2)
                )
            }
            val size = when (car.direction) {
                Direction.UP, Direction.DOWN -> Size(
                    width = tileSize.toPx() * carWidthPercent,
                    height = tileSize.toPx() * carHeightPercent
                )

                Direction.LEFT, Direction.RIGHT -> Size(
                    width = tileSize.toPx() * carHeightPercent,
                    height = tileSize.toPx() * carWidthPercent
                )
            }
            drawRect(
                color = if (car.isTrolley) Color(0xFF536777) else Color(color.color),
                topLeft = topLeft,
                size = size
            )
        }
        val label = if (car.isTrolley) "T" else car.number.toString()
        val text = when (car.direction) {
            Direction.UP -> "^\n$label"
            Direction.DOWN -> "$label\nv"
            Direction.LEFT -> "<$label"
            Direction.RIGHT -> "$label>"
        }
        Text(
            text = text,
            color = Color.White,
            fontSize = 24.sp,
        )
    }
}

@Preview
@Composable
private fun CarPreview() {
    Car(
        Car(
            number = 1,
            position = CarPosition(0, 0, Direction.LEFT),
        ),
        CarColor.RED,
        100.dp,
    )
}
