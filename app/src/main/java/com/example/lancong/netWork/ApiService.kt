package com.example.lancong.netWork

import com.example.lancong.dataStructure.NamChar
import com.example.lancong.dataStructure.NamCharPreview
import com.example.lancong.ui.pronunciation.changeStyle.Nam.NamStyle
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService
{
    @GET("api/hello") // 测试连接用
    fun getHelloMessage(): Call<StringResponse>

    @POST("api/process")
    fun sendString(@Body input: Map<String, String>): Call<StringResponse>

    @GET("/api/search/byhanzi")
    fun getPreviewList(@Query("hanzi") hanzi: String?): Call<List<NamCharPreview>>

    @GET("api/setting/nam/pinyin")
    fun getNamSettingInit(): Call<NamStyle>


    @POST("api/setting/nam/preview")
    fun getStylePreview(@Body style: NamStyle): Call<StringResponse>

    @POST("api/search/byPreview")
    fun getNamCharByPreview(@Body preview: NamCharPreview): Call<NamChar>
}