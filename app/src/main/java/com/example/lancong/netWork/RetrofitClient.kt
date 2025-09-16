package com.example.lancong.netWork

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private var baseUrl = "http://10.0.2.2:8080"
    private var retrofit: Retrofit? = null

    fun setURL(ipSuffix: String) {
        baseUrl = "http://192.168.$ipSuffix:8080"
        retrofit = null // 清空旧的 Retrofit 实例，强制下次重新创建
    }

    val api: ApiService
        get() {
            if (retrofit == null) {
                retrofit = Retrofit.Builder()
                    .baseUrl(baseUrl)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build()
            }
            return retrofit!!.create(ApiService::class.java)
        }
}



//object RetrofitClient
//{
//    var BASE_URL = "http://10.0.2.2:8080" // Android 模拟器访问本地服务器用这个地址
//
//    fun setURL(string: String)//在沒有上傳雲端之前輸入不斷變化的ip
//    {
//        BASE_URL = "http://192.168.$string:8080"
//    }
//
//    val api: ApiService by lazy {
//        Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create())
//            .build().create(ApiService::class.java)
//    }
//}