package com.example.lancong.ui.style

import android.content.Context
import android.graphics.Typeface
import android.text.SpannableString
import android.text.SpannableStringBuilder
import android.text.Spanned
import com.example.lancong.R

object RenderTool
{

    private var simsunTypeface: Typeface? = null
    private var simsunBTypeface: Typeface? = null
    private var cambriaTypeface: Typeface? = null

    @Synchronized
    fun initTypefaces(context: Context)
    {
        if (simsunTypeface == null)
        {
            try
            {
                simsunTypeface = context.resources.getFont(R.font.simsun)
            } catch (e: Exception)
            {
                e.printStackTrace()
            }
        }

        if (simsunBTypeface == null)
        {
            try
            {
                simsunBTypeface = context.resources.getFont(R.font.simsunb)
            } catch (e: Exception)
            {
                e.printStackTrace()
            }
        }

        if (cambriaTypeface == null)
        {
            try
            {
                cambriaTypeface = context.resources.getFont(R.font.cambria);
            } catch (e: Exception)
            {
                e.printStackTrace()
            }
        }
    }

    fun renderWithSimsunAutoSwitch(context: Context, text: String): SpannableString
    {
        if (simsunTypeface == null || simsunBTypeface == null)
        {
            initTypefaces(context)
        }

        val defaultFont = simsunTypeface ?: Typeface.DEFAULT
        val extendedFont = simsunBTypeface ?: Typeface.DEFAULT

        val spannable = SpannableString(text)

        var index = 0
        while (index < text.length)
        {
            val codePoint = Character.codePointAt(text, index)
            val charCount = Character.charCount(codePoint)

            val useExtended = isExtendedCJK(codePoint)
            val font = if (useExtended) extendedFont else defaultFont

            spannable.setSpan(
                CustomTypefaceSpan(font), index, index + charCount, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            index += charCount
        }

        return spannable
    }

    fun renderMixedWithCambriaAndSimSun(context: Context, text: String): SpannableString
    {
        if (cambriaTypeface == null || simsunTypeface == null || simsunBTypeface == null)
        {
            initTypefaces(context)
        }

        val cambriaFont = cambriaTypeface ?: Typeface.DEFAULT
        val spannableBuilder = SpannableStringBuilder()

        val pattern = Regex("//([^/]+)//")
        var lastIndex = 0

        for (match in pattern.findAll(text))
        {
            val start = match.range.first
            val end = match.range.last + 1

            // 前一段普通文本
            if (lastIndex < start)
            {
                val normalText = text.substring(lastIndex, start)
                val simsunSpannable = renderWithSimsunAutoSwitch(context, normalText)
                spannableBuilder.append(simsunSpannable)
            }

            // 匹配到的 Cambria 文本（去除 //）
            val innerText = match.groupValues[1]
            val cambriaSpan = SpannableString(innerText)
            cambriaSpan.setSpan(
                CustomTypefaceSpan(cambriaFont),
                0,
                innerText.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            spannableBuilder.append(cambriaSpan)

            lastIndex = end
        }

// 最后一段普通文本
        if (lastIndex < text.length)
        {
            val remainingText = text.substring(lastIndex)
            val simsunSpannable = renderWithSimsunAutoSwitch(context, remainingText)
            spannableBuilder.append(simsunSpannable)
        }

        return SpannableString(spannableBuilder)
    }

    fun renderMixedWithOnlyCambria(context: Context, text: String): SpannableString
    {
        if (cambriaTypeface == null)
        {
            initTypefaces(context)
        }

        val cambriaFont = cambriaTypeface ?: Typeface.DEFAULT
        val spannableBuilder = SpannableStringBuilder()

        val pattern = "//(.*?)//".toRegex()
        var lastIndex = 0

        for (match in pattern.findAll(text))
        {
            val start = match.range.first
            val end = match.range.last + 1

            // 前一段普通文本
            if (lastIndex < start)
            {
                val normalText = text.substring(lastIndex, start)
                spannableBuilder.append(normalText)
            }

            // 匹配到的 Cambria 文本（去除 //）
            val innerText = match.groupValues[1]
            val cambriaSpan = SpannableString(innerText)
            cambriaSpan.setSpan(
                CustomTypefaceSpan(cambriaFont),
                0,
                innerText.length,
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            spannableBuilder.append(cambriaSpan)

            lastIndex = end
        }

// 最后一段普通文本
        if (lastIndex < text.length)
        {
            val remainingText = text.substring(lastIndex)
            spannableBuilder.append(remainingText)
        }

        return SpannableString(spannableBuilder)
    }

    // 判断是否是 CJK 扩展区域字符（可根据需要细化）
    private fun isExtendedCJK(codePoint: Int): Boolean
    {
        return codePoint in 0x20000..0x2FA1F // CJK Ext B~F
    }
}