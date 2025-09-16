package com.example.lancong.ui.pronunciation

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.lancong.databinding.FragmentPronunciationBinding
import com.example.lancong.ui.pronunciation.changeStyle.Nam.ChangeNamStyle

class PronunciationFragment<EditText : View?> : Fragment()
{

    private var _binding: FragmentPronunciationBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View
    {
        _binding = FragmentPronunciationBinding.inflate(inflater, container, false)
        val root: View = binding.root
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        super.onViewCreated(view, savedInstanceState)

        val sp = requireContext().getSharedPreferences("UserSettings", Context.MODE_PRIVATE)
        val savedDialect = sp.getString("dialect", "")

        binding.ChooseIndividuation.setOnClickListener {

            val intent = when (savedDialect)
            {
                "南昌话" -> Intent(requireContext(), ChangeNamStyle::class.java)
                else -> null
            }
            if (intent != null) startActivity(intent)


        }

    }

    override fun onDestroyView()
    {
        super.onDestroyView()
        _binding = null
    }
}