package com.example.lancong.ui.pronunciation.changeStyle.Nam

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import retrofit2.Call
import retrofit2.Callback
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.lancong.R
import com.example.lancong.databinding.ActivityChangeNamStyleBinding
import com.example.lancong.netWork.RetrofitClient
import com.example.lancong.netWork.StringResponse
import com.example.lancong.ui.style.RenderTool
import com.example.lancong.ui.style.RenderTool.renderMixedWithOnlyCambria
import com.google.android.material.bottomsheet.BottomSheetDialog
import retrofit2.Response

class ChangeNamStyle : AppCompatActivity()
{
    private lateinit var binding: ActivityChangeNamStyleBinding

    private lateinit var upper: RadioGroup
    private lateinit var use26: RadioGroup
    private lateinit var tone: RadioGroup
    private lateinit var end: RadioGroup
    private lateinit var zcs: RadioGroup
    private lateinit var iu: RadioGroup


    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = ActivityChangeNamStyleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "方言拼音设置"
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // 返回按钮
        supportActionBar?.hide()

        init()

        val sp = getSharedPreferences("NamStyle", Context.MODE_PRIVATE)
        val all = sp.all
        if (!all.containsKey("text")) refreshPreview()
        else findViewById<TextView>(R.id.previewText).text =
            RenderTool.renderMixedWithCambriaAndSimSun(
                this@ChangeNamStyle,
                all["text"] as? String ?: ""
            )


        val submitButton = findViewById<Button>(R.id.submitButton)
        submitButton.setOnClickListener {
            sp.edit().remove("initialized").apply()
            init()
        }


        // 描述的写法 https://chatgpt.com/c/68365bd8-0f44-8005-83b2-e1fa6c6a6d3e

        findViewById<ImageView>(R.id.infoNam26).setOnClickListener {
            showInfoSheet(
                title = "字符是否限制于26个字母", content = """
            拼音方案包括26个字母和扩展字母 //ü ẹ// ，为了输入和显示方便，特别设计了限制在26字母以内的写法
            
            //ẹ// 可以写作 //ee// ，音调标注在后一个 //e// 上
            //ü// 可以写作 //yu// ，音调标注在 //u// 上
            
            注：不同于汉语拼音，无论是否以 //ü// 开头，都会替换为 //yu//

        """.trimIndent()
            )
        }

        findViewById<ImageView>(R.id.infoNamTone).setOnClickListener {
            showInfoSheet(
                title = "音调标注设计", content = """
                考虑到不同人对拼音的理解不同，特别设计了两套标注读音的方法
                    
                    名称   附标     数字调              示例
                
                    轻声      //a//             //0//            子   //zi//         //zi0//
                    阴平      //à//             //1//            温   //ùn//       //un1//
                    阳平      //á//             //2//            成   //cẹ́n//      //cẹn2//
                    上升      //ǎ//             //3//            眼   //ngǎn//   //ngan3//
                    阴去      //ā//             //4//            邻   //līn//       //lin4//
                    阳去      //ã//             //5//            定   //tiãng//   //tiang5//
                    阴入      //a̋//             //6//            辣   //la̋//         //la6//
                    阳入      //ȁ//             //7//            石   //sȁ//        //sa7//
                    
                """.trimIndent()
            )
        }

        findViewById<ImageView>(R.id.infoNamZCS).setOnClickListener {
            showInfoSheet(title="zi ci si 的韵母 i 的格式" , content = """
                
            由于普通话和南昌话中都不区分尖团音，所以不会出现混用
            
            但是为了清晰，可以调证这个选项，把 //z c s// 后的 //i// 做双写或隐藏处理，标注声调的时候标在最后一个字母上
               
            """.trimIndent())
        }

        findViewById<ImageView>(R.id.infoNamYW).setOnClickListener {
            showInfoSheet(title="是否使用代声母" , content = """
                
                普通话不允许 //i u ü// 出现在拼音开头，会根据规则变为 //yi wu yu// ，本意是连写时区分音节，但是一定程度上造成了同一读音的不同写法
                
                为了清晰，拟取消这个规则，但是为了适应，可以重新打开这个选项，程序会自动拟合成类似于汉语拼音的写法
                
            """.trimIndent())
        }

        findViewById<ImageView>(R.id.infoNamEnd).setOnClickListener{
            showInfoSheet(title = "是否显示入声韵尾", content = """
            
            南昌话里入声韵尾接近退化，理论上区分//t//、//k//，实际上都可以读作喉塞音// [ ʔ ] //，所以默认隐藏
                
            如果要详细研究，可以调整这个选项，同时参考国际音标。同时，统一变换为 //q// 是其他方言拼音方案的实践
            """.trimIndent())
        }
    }

    private fun init()
    {
        val sp = getSharedPreferences("NamStyle", Context.MODE_PRIVATE)
        val all = sp.all

        if (!all.containsKey("initialized"))
        {
            RetrofitClient.api.getNamSettingInit().enqueue(object : Callback<NamStyle>
            {
                override fun onResponse(call: Call<NamStyle>, response: Response<NamStyle>)
                {
                    if (response.isSuccessful)
                    {
                        val setting = response.body();
                        if (setting != null)
                        {
                            saveNameSettingToPrefs(sp, setting)
                            //Toast.makeText(this@ChangeNamStyle, "初始化成功", Toast.LENGTH_SHORT).show()
                            setUI()
                        }
                        else
                        {
                            Toast.makeText(this@ChangeNamStyle, "返回数据为空", Toast.LENGTH_SHORT)
                                .show()
                        }
                    }
                    else
                    {
                        Toast.makeText(
                            this@ChangeNamStyle,
                            "初始化失败，code: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(call: Call<NamStyle>, t: Throwable)
                {
                    Toast.makeText(
                        this@ChangeNamStyle, "网络请求失败: ${t.message}", Toast.LENGTH_SHORT
                    ).show()
                }
            })
        }
        else
        {
            setUI()
        }
    }

    private fun setUI()
    {
        val sp = getSharedPreferences("NamStyle", Context.MODE_PRIVATE)
        val all = sp.all

        val localSetting = NamStyle(
            yu = all["yu"] as? Int ?: -1,
            gn = all["gn"] as? Int ?: -1,
            ee = all["ee"] as? Int ?: -1,
            oe = all["oe"] as? Int ?: -1,
            ii = all["ii"] as? Int ?: -1,
            ptk = all["ptk"] as? Int ?: -1,
            alt = all["alt"] as? Int ?: -1,
            capital = all["capital"] as? Int ?: -1,
            num = all["num"] as? Int ?: -1,
        )

        upper = binding.radioNamUpper
        use26 = binding.radioNam26
        tone = binding.radioNamTone
        end = binding.radioNamEnd
        zcs = binding.radioNamZCS
        iu = binding.radioNamYW

        when (Pair(localSetting.yu, localSetting.ee))
        {
            Pair(1, 2) -> use26.check(R.id.radioNamUse28)
            Pair(2, 0) -> use26.check(R.id.radioNamUse26)
        }

        when (localSetting.num)
        {
            0 -> tone.check(R.id.radioNamHideTone)
            1 -> tone.check(R.id.radioNamUseIndex)
            3 -> tone.check(R.id.radioNamUseNum)
        }

        when (localSetting.capital)
        {
            0 -> upper.check(R.id.radioNamAllLower)
            1 -> upper.check(R.id.radioNamAllUpper)
            2 -> upper.check(R.id.radioNamFirst)
        }

        when (localSetting.ii)
        {
            0 -> zcs.check(R.id.radioNamUseII)
            1 -> zcs.check(R.id.radioNamUseI)
            2 -> zcs.check(R.id.radioNamHideI)
        }

        when (localSetting.capital)
        {
            0 -> upper.check(R.id.radioNamAllLower)
            1 -> upper.check(R.id.radioNamAllUpper)
            2 -> upper.check(R.id.radioNamFirst)
        }

        when (localSetting.alt)
        {
            0 -> iu.check(R.id.radioNamUseIU)
            1 -> iu.check(R.id.radioNamUseYW)
        }

        when (localSetting.ptk)
        {
            0 -> end.check(R.id.radioNamUseTK)
            1 -> end.check(R.id.radioNamHideEnd)
            3 -> end.check(R.id.radioNamUseQ)
        }

        upper.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId)
            {
                R.id.radioNamAllLower -> submit("capital", 0)
                R.id.radioNamAllUpper -> submit("capital", 1)
                R.id.radioNamFirst -> submit("capital", 2)
            }
            refreshPreview()
        }

        zcs.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId)
            {
                R.id.radioNamUseII -> submit("ii", 0)
                R.id.radioNamUseI -> submit("ii", 1)
                R.id.radioNamHideI -> submit("ii", 2)
            }
            refreshPreview()
        }

        // 音调显示规则监听器
        tone.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId)
            {
                R.id.radioNamHideTone -> submit("num", 0)
                R.id.radioNamUseIndex -> submit("num", 1)
                R.id.radioNamUseNum -> submit("num", 3)
            }
            refreshPreview()
        }

        // 结尾辅音规则监听器
        end.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId)
            {
                R.id.radioNamUseTK -> submit("ptk", 0)
                R.id.radioNamHideEnd -> submit("ptk", 1)
                R.id.radioNamUseQ -> submit("ptk", 3)
            }
            refreshPreview()
        }

        // iu/yu 变体规则监听器
        iu.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId)
            {
                R.id.radioNamUseIU -> submit("alt", 0)
                R.id.radioNamUseYW -> submit("alt", 1)
            }
            refreshPreview()
        }

        use26.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId)
            {
                R.id.radioNamUse26 ->
                {
                    submit("yu", 2)
                    submit("ee", 0)
                    submit("oe", 2)
                }

                R.id.radioNamUse28 ->
                {
                    submit("yu", 1)
                    submit("ee", 2)
                    submit("oe", 2)
                }
            }
            refreshPreview()
        }
    }

    private fun submit(string: String, int: Int)
    {
        val sp = getSharedPreferences("NamStyle", Context.MODE_PRIVATE)
        sp.edit().putInt(string, int).apply()
    }

    private fun saveNameSettingToPrefs(sp: SharedPreferences, setting: NamStyle)
    {
        sp.edit().apply {
            putInt("yu", setting.yu)
            putInt("gn", setting.gn)
            putInt("ee", setting.ee)
            putInt("oe", setting.oe)
            putInt("ii", setting.ii)
            putInt("ptk", setting.ptk)
            putInt("alt", setting.alt)
            putInt("capital", setting.capital)
            putInt("num", setting.num)
            putBoolean("initialized", true)
            apply()
        }
    }

    private fun refreshPreview()
    {
        val sp = getSharedPreferences("NamStyle", Context.MODE_PRIVATE)

        val style = NamStyle(
            yu = sp.getInt("yu", -1),
            gn = sp.getInt("gn", -1),
            ee = sp.getInt("ee", -1),
            oe = sp.getInt("oe", -1),
            ii = sp.getInt("ii", -1),
            ptk = sp.getInt("ptk", -1),
            alt = sp.getInt("alt", -1),
            capital = sp.getInt("capital", -1),
            num = sp.getInt("num", -1),
        )

        RetrofitClient.api.getStylePreview(style).enqueue(object : Callback<StringResponse>
        {
            override fun onResponse(call: Call<StringResponse>, response: Response<StringResponse>)
            {
                if (response.isSuccessful)
                {
                    val result = response.body()?.message ?: "暂无预览内容"
                    findViewById<TextView>(R.id.previewText).text =
                        RenderTool.renderMixedWithCambriaAndSimSun(this@ChangeNamStyle, result)
                    sp.edit().putString("text", result).apply()
                }
                else
                {
                    findViewById<TextView>(R.id.previewText).text = "拼音预览失败，请稍后再试"
                }
            }

            override fun onFailure(call: Call<StringResponse>, t: Throwable)
            {
                findViewById<TextView>(R.id.previewText).text = "网络连接失败，请检查网络"
            }
        })
    }

    /**
     * 展示相关信息
     * */
    private fun showInfoSheet(title: String, content: String)
    {
        val dialogView = layoutInflater.inflate(R.layout.dialog_info_bottom_sheet, null)

        val titleView = dialogView.findViewById<TextView>(R.id.bottomSheetTitle)
        val contentView = dialogView.findViewById<TextView>(R.id.bottomSheetContent)

        titleView.text = title
        contentView.text = renderMixedWithOnlyCambria(this, content)

        BottomSheetDialog(this).apply {
            setContentView(dialogView)
            show()
        }
    }


    override fun onSupportNavigateUp(): Boolean
    {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}

// 绑定视图
//        genderGroup = findViewById(R.id.radioNamUpper)
//        hobbyGroup = findViewById(R.id.radioNam26)
//
//        val submitButton = findViewById<Button>(R.id.submitButton) // 假设你有个按钮
//        submitButton.setOnClickListener {
//            // 获取被选中的 RadioButton ID
//            val selectedGenderId = genderGroup.checkedRadioButtonId
//            val selectedHobbyId = hobbyGroup.checkedRadioButtonId
//
//            // 判断是否有选择
//            if (selectedGenderId != -1 && selectedHobbyId != -1)
//            {
//                val selectedGender = findViewById<RadioButton>(selectedGenderId).text
//                val selectedHobby = findViewById<RadioButton>(selectedHobbyId).text
//
//                Toast.makeText(
//                    this,
//                    "性别: $selectedGender, 爱好: $selectedHobby",
//                    Toast.LENGTH_SHORT
//                ).show()
//            }
//            else
//            {
//                Toast.makeText(this, "请选择性别和爱好", Toast.LENGTH_SHORT).show()
//            }
//        }