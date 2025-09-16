package com.example.lancong.ui.style

import android.content.Context
import android.graphics.Paint
import android.graphics.Typeface
import android.text.SpannableString
import android.text.Spanned
import android.text.TextPaint
import android.text.style.MetricAffectingSpan
import com.example.lancong.R

class CustomTypefaceSpan(private val newType: Typeface) : MetricAffectingSpan()
{

    override fun updateDrawState(ds: TextPaint)
    {
        applyCustomTypeFace(ds, newType)
    }

    override fun updateMeasureState(paint: TextPaint)
    {
        applyCustomTypeFace(paint, newType)
    }

    private fun applyCustomTypeFace(paint: Paint, tf: Typeface)
    {
        val oldStyle: Int
        val old = paint.typeface
        oldStyle = old?.style ?: 0

        val fake = oldStyle and tf.style.inv()

        if (fake and Typeface.BOLD != 0)
        {
            paint.isFakeBoldText = true
        }

        if (fake and Typeface.ITALIC != 0)
        {
            paint.textSkewX = -0.25f
        }

        paint.typeface = tf
    }
}
