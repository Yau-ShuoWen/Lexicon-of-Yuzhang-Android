package com.example.lancong.ui.search.searchAnswer

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.lancong.R
import com.example.lancong.dataStructure.NamChar
import com.example.lancong.dataStructure.NamCharPreview
import com.example.lancong.dataStructure.SearchAnswer
import com.example.lancong.dataStructure.SearchAnswerAdapter
import com.example.lancong.databinding.ActivitySearchAnswerBinding
import com.example.lancong.netWork.RetrofitClient
import com.example.lancong.ui.mine.testConnect.TestConnectActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SearchAnswerActivity : AppCompatActivity()
{
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: SearchAnswerAdapter

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search_answer)

        recyclerView = findViewById(R.id.recyclerView)

        val json = intent.getStringExtra("preview_list_json")
        if (json.isNullOrEmpty())
        {
            Toast.makeText(this, "没有收到数据", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val dataList: List<NamCharPreview> =
            Gson().fromJson(json, object : TypeToken<List<NamCharPreview>>()
            {}.type)

        adapter = SearchAnswerAdapter(dataList) { clickedPreview ->
            // 发送请求
            RetrofitClient.api.getNamCharByPreview(clickedPreview)
                .enqueue(object : Callback<NamChar>
                {
                    override fun onResponse(call: Call<NamChar>, response: Response<NamChar>) {
                        if (response.isSuccessful) {
                            val result = response.body()
                            AlertDialog.Builder(this@SearchAnswerActivity)
                                .setTitle("获取成功")
                                .setMessage("汉字: ${result?.hanzi}\n释义: ${result?.mean}")
                                .setPositiveButton("确定", null)
                                .show()
                        } else {
                            Toast.makeText(this@SearchAnswerActivity, "获取失败: ${response.code()}", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<NamChar>, t: Throwable) {
                        Toast.makeText(this@SearchAnswerActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                    }
                })
        }

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)
    }
}