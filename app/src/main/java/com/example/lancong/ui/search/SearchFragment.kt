package com.example.lancong.ui.search

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsetsAnimation
import android.widget.*
import androidx.fragment.app.Fragment
import com.example.lancong.R
import com.example.lancong.dataStructure.NamCharPreview
import com.example.lancong.databinding.FragmentSearchBinding
import com.example.lancong.netWork.RetrofitClient
import com.example.lancong.ui.mine.testConnect.TestConnectActivity
import com.example.lancong.ui.search.searchAnswer.SearchAnswerActivity
import com.google.gson.Gson
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SearchFragment : Fragment()
{

    private var _binding: FragmentSearchBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View
    {
        _binding = FragmentSearchBinding.inflate(inflater, container, false)
        val root: View = binding.root
        return root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        super.onViewCreated(view, savedInstanceState)


        binding.submitButton.setOnClickListener {
            val hanziInput = binding.searchContent.text.toString() // 取输入框文本

            if (hanziInput.isBlank())
            {
                Toast.makeText(requireContext(), "请输入汉字", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            RetrofitClient.api.getPreviewList(hanziInput)
                .enqueue(object : Callback<List<NamCharPreview>>
                {
                    override fun onResponse(
                        call: Call<List<NamCharPreview>>, response: Response<List<NamCharPreview>>
                    )
                    {
                        if (response.isSuccessful && response.body() != null)
                        {
                            val dataList = response.body()!!

                            val json = Gson().toJson(dataList)
                            val intent = Intent(requireContext(), SearchAnswerActivity::class.java)
                            intent.putExtra("preview_list_json", json)
                            startActivity(intent)
                        }
                        else
                        {
                            // 打印调试信息
                            val errorBody = response.errorBody()?.string()
                            Toast.makeText(
                                requireContext(),
                                "失败: ${response.code()}\n$errorBody",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }

                    override fun onFailure(call: Call<List<NamCharPreview>>, t: Throwable)
                    {
                        Toast.makeText(
                            requireContext(),
                            "网络错误: ${t.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                })
        }
//        val inputText = view.findViewById<EditText>(R.id.searchContent)
//        val submitButton = view.findViewById<Button>(R.id.submitButton)
//        val outputText = view.findViewById<EditText>(R.id.outputText)

//        binding.submitButton.setOnClickListener {
//            val intent = Intent(requireContext(), SearchAnswerActivity::class.java)
//            startActivity(intent)
//        }
//        // 按钮点击时，把第一个输入框的内容传输到第二个框
//        binding.submitButton.setOnClickListener {
//            val text = inputText.text.toString()
//            outputText.setText(text)
//        }
    }

    override fun onDestroyView()
    {
        super.onDestroyView()
        _binding = null
    }
}

