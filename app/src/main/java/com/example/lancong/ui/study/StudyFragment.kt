package com.example.lancong.ui.study

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.EditText
import android.widget.Button
import com.example.lancong.databinding.FragmentStudyBinding
import com.example.lancong.R
import com.example.lancong.netWork.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import com.example.lancong.netWork.StringResponse
import com.example.lancong.ui.style.RenderTool


class StudyFragment : Fragment()
{
    private var _binding: FragmentStudyBinding? = null
    private val binding get() = _binding!!

    //private lateinit var cambria: Typeface
    //private lateinit var simsun: Typeface


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View
    {
        _binding = FragmentStudyBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        val inputPinyin = view.findViewById<EditText>(R.id.searchContent)
        val submitPinyin = view.findViewById<Button>(R.id.submitPinyin)
        val showPinyin = view.findViewById<TextView>(R.id.showPinyin)

        submitPinyin.setOnClickListener {
            val inputString = inputPinyin.text.toString()

            val requestBody = mapOf("input" to inputString)
            RetrofitClient.api.sendString(requestBody).enqueue(object : Callback<StringResponse>
            {
                override fun onResponse(
                    call: Call<StringResponse>, response: Response<StringResponse>
                )
                {
                    if (response.isSuccessful)
                    {
                        val message = response.body()?.message ?: "没有返回数据"
                        // 使用渲染器处理 IPA 内容并设置字体
                        showPinyin.text =RenderTool.renderMixedWithCambriaAndSimSun(requireContext(), message)
                       // showPinyin.text = message//RenderPinyinIPA.render(message, cambria,simsun)
                    }
                    else
                    {
                        showPinyin.text = "提交失败: ${response.code()}"
                    }
                }

                override fun onFailure(call: Call<StringResponse>, t: Throwable)
                {
                    showPinyin.text = "提交失败，请检查网络"
                }
            })
        }
    }

    override fun onDestroyView()
    {
        super.onDestroyView()
        _binding = null
    }
}
