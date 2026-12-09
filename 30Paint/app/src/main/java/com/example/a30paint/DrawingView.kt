package com.example.a30paint

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class DrawingView(context: Context, attrs: AttributeSet?) : View(context, attrs) {

    var strokes: MutableList<Stroke> = mutableListOf()
        set(value) {
            field = value
            invalidate()
        }

    var brushColor = Color.BLACK
    var brushWidth = 12f
    var onChanged: (() -> Unit)? = null

    private val paint = Paint().apply {
        isAntiAlias = true
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.WHITE)
        for (stroke in strokes) {
            paint.color = stroke.color
            paint.strokeWidth = stroke.width
            canvas.drawPath(stroke.path, paint)
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val x = event.x
        val y = event.y

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                val path = Path()
                path.moveTo(x, y)
                path.lineTo(x + 0.1f, y)
                strokes.add(Stroke(path, brushColor, brushWidth))
            }
            MotionEvent.ACTION_MOVE -> strokes.last().path.lineTo(x, y)
            MotionEvent.ACTION_UP -> {
                performClick()
                onChanged?.invoke()
            }
            else -> return false
        }
        invalidate()
        return true
    }

    override fun performClick(): Boolean = super.performClick()

    fun undo() {
        if (strokes.isEmpty()) return
        strokes.removeAt(strokes.lastIndex)
        invalidate()
        onChanged?.invoke()
    }

    fun clear() {
        strokes.clear()
        invalidate()
        onChanged?.invoke()
    }
}