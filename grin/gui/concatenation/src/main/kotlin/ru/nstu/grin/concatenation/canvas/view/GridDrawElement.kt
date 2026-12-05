package ru.nstu.grin.concatenation.canvas.view

import javafx.scene.canvas.GraphicsContext
import javafx.scene.paint.Color
import ru.nstu.grin.common.view.ChainDrawElement
import ru.nstu.grin.concatenation.axis.model.ConcatenationAxis
import ru.nstu.grin.concatenation.axis.view.AxisMarksProvider
import ru.nstu.grin.concatenation.canvas.model.ConcatenationCanvasViewModel

class GridDrawElement(
    private val xAxis: ConcatenationAxis,
    private val yAxis: ConcatenationAxis,
    private val color: Color,
    private val canvasViewModel: ConcatenationCanvasViewModel,
    private val marksProvider: AxisMarksProvider,
) : ChainDrawElement {
    override fun draw(context: GraphicsContext, canvasWidth: Double, canvasHeight: Double) {
        val functionsArea = canvasViewModel.functionsArea

        val minYPixel = functionsArea.top
        val maxYPixel = canvasHeight - functionsArea.bottom
        val minXPixel = functionsArea.left
        val maxXPixel = canvasWidth - functionsArea.right

        context.stroke = color
        context.lineWidth = 1.0

        for (mark in marksProvider.buildMarks(xAxis)) {
            context.strokeLine(mark.coordinate, minYPixel, mark.coordinate, maxYPixel)
        }

        for (mark in marksProvider.buildMarks(yAxis)) {
            context.strokeLine(minXPixel, mark.coordinate, maxXPixel, mark.coordinate)
        }
    }
}