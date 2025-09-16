package com.example.lancong.dataStructure

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class ContentFragment : Fragment() {

    companion object {
        private const val ARG_TEXT = "arg_text"

        fun newInstance(text: String): ContentFragment {
            val fragment = ContentFragment()
            val args = Bundle()
            args.putString(ARG_TEXT, text)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View
    {
        val textView = TextView(requireContext()).apply {
            text = arguments?.getString(ARG_TEXT) ?: "无内容"
            gravity = Gravity.CENTER
            textSize = 24f
        }
        return textView
    }
}
