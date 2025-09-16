package com.example.lancong.ui.mine.testConnect

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.lancong.R
import com.example.lancong.netWork.RetrofitClient
import com.example.lancong.netWork.StringResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TestConnectActivity : AppCompatActivity()
{

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_test_connect) // 确保你创建了对应的 XML 布局

        val ipEditText = findViewById<EditText>(R.id.IPtextView)
        val connectButton = findViewById<Button>(R.id.IPButton)
        val resultTextView = findViewById<TextView>(R.id.resultTextView)

        val sp=getSharedPreferences("IP",Context.MODE_PRIVATE)
        val ip=sp.getString("ip","")

        ipEditText.setText(ip)

        connectButton.setOnClickListener {
            val ipSegment = ipEditText.text.toString().trim()
            if (ipSegment.isEmpty())
            {
                Toast.makeText(this, "请输入 IP 段，如 1.100", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 设置动态 IP 地址
            RetrofitClient.setURL(ipSegment)

            // 测试连接
            RetrofitClient.api.getHelloMessage().enqueue(object : Callback<StringResponse>
            {
                override fun onResponse(
                    call: Call<StringResponse>,
                    response: Response<StringResponse>
                )
                {
                    if (response.isSuccessful)
                    {
                        val message = response.body()?.message ?: "无返回数据"
                        resultTextView.text = "✅ 连接成功：$message"
                        sp.edit().putString("ip",ipSegment).apply()
                    }
                    else
                    {
                        resultTextView.text = "❌ 连接失败，状态码: ${response.code()}"
                    }
                }

                override fun onFailure(call: Call<StringResponse>, t: Throwable)
                {
                    resultTextView.text = "🚫 连接异常：${t.localizedMessage}"
                    Toast.makeText(this@TestConnectActivity, "连接失败", Toast.LENGTH_SHORT).show()
                }
            })
        }
    }
}