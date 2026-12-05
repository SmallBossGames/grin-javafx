package ru.nstu.grin.concatenation.canvas.view

import javafx.scene.canvas.GraphicsContext
import javafx.scene.paint.Color
import javafx.scene.text.Font
import ru.nstu.grin.common.view.ChainDrawElement
import ru.nstu.grin.concatenation.canvas.controller.MatrixTransformer
import ru.nstu.grin.concatenation.canvas.model.EditModeViewModel
import java.util.Locale

class TraceDrawElement(
    private val editModeViewModel: EditModeViewModel,
    private val matrixTransformer: MatrixTransformer,
) : ChainDrawElement {
    override fun draw(context: GraphicsContext, canvasWidth: Double, canvasHeight: Double) {
        val traceSettings = editModeViewModel.traceSettings ?: return

        val pressedPoint = traceSettings.pressedPoint
        val pointX = matrixTransformer.transformUnitsToPixel(
            pressedPoint.x,
            traceSettings.xAxis.scaleProperties,
            traceSettings.xAxis.direction,
        )
        val pointY = matrixTransformer.transformUnitsToPixel(
            pressedPoint.y,
            traceSettings.yAxis.scaleProperties,
            traceSettings.yAxis.direction,
        )

        context.save()

        context.stroke = Color.DARKGRAY
        context.lineWidth = 1.0
        context.strokeLine(pointX - ARM_LENGTH, pointY, pointX + ARM_LENGTH, pointY)
        context.strokeLine(pointX, pointY - ARM_LENGTH, pointX, pointY + ARM_LENGTH)
        context.strokeOval(
            pointX - MARKER_RADIUS,
            pointY - MARKER_RADIUS,
            MARKER_RADIUS * 2.0,
            MARKER_RADIUS * 2.0,
        )

        context.fill = Color.BLACK
        context.font = LABEL_FONT
        context.fillText(formatPoint(pressedPoint.x, pressedPoint.y), pointX + LABEL_OFFSET, pointY - LABEL_OFFSET)

        context.restore()
    }

    private fun formatPoint(x: Double, y: Double): String =
        "x=${formatValue(x)}, y=${formatValue(y)}"

    private fun formatValue(value: Double): String =
        String.format(Locale.US, "%.3f", value)

    private companion object {
        const val ARM_LENGTH = 10.0
        const val MARKER_RADIUS = 4.0
        const val LABEL_OFFSET = 12.0
        val LABEL_FONT: Font by lazy { Font.font("Arial", 12.0) }
    }
}