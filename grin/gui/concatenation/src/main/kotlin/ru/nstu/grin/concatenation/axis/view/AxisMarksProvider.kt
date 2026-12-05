package ru.nstu.grin.concatenation.axis.view

import ru.nstu.grin.concatenation.axis.model.ConcatenationAxis
import ru.nstu.grin.concatenation.axis.model.Direction
import ru.nstu.grin.concatenation.axis.model.MarksDistanceType

class AxisMarksProvider(
    private val horizontalPixelMarksArrayBuilder: HorizontalPixelMarksArrayBuilder,
    private val horizontalValueMarksArrayBuilder: HorizontalValueMarksArrayBuilder,
    private val verticalPixelMarksArrayBuilder: VerticalPixelMarksArrayBuilder,
    private val verticalValueMarksArrayBuilder: VerticalValueMarksArrayBuilder,
) {
    fun buildMarks(axis: ConcatenationAxis): List<DrawingMark> {
        if (axis.styleProperties.marksDistance <= 0.0) {
            return emptyList()
        }

        val scaleProperties = axis.scaleProperties
        val styleProperties = axis.styleProperties
        val direction = axis.direction

        return when (direction) {
            Direction.TOP, Direction.BOTTOM -> when (styleProperties.marksDistanceType) {
                MarksDistanceType.PIXEL -> horizontalPixelMarksArrayBuilder
                    .buildDoubleMarksArray(scaleProperties, styleProperties, direction)
                MarksDistanceType.VALUE -> horizontalValueMarksArrayBuilder
                    .buildDoubleMarksArray(scaleProperties, styleProperties, direction)
            }
            Direction.LEFT, Direction.RIGHT -> when (styleProperties.marksDistanceType) {
                MarksDistanceType.PIXEL -> verticalPixelMarksArrayBuilder
                    .buildDoubleMarksArray(scaleProperties, styleProperties, direction)
                MarksDistanceType.VALUE -> verticalValueMarksArrayBuilder
                    .buildDoubleMarksArray(scaleProperties, styleProperties, direction)
            }
        }
    }
}