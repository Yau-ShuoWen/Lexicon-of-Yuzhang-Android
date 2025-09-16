package com.example.lancong.ui.mine.changeDialect

import android.content.Context
import android.os.Bundle
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.lancong.R
import com.example.lancong.databinding.ActivityChangeDialectBinding

// 聊天：https://chatgpt.com/c/6800bbce-9dd0-8005-8530-403d3ba98553

class ChangeDialectActivity : AppCompatActivity()
{
    private lateinit var binding: ActivityChangeDialectBinding

    override fun onCreate(savedInstanceState: Bundle?)
    {
        super.onCreate(savedInstanceState)
        binding = ActivityChangeDialectBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "切换方言"
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // 返回按钮



        val sp = getSharedPreferences("UserSettings", Context.MODE_PRIVATE)
        val savedDialect = sp.getString("dialect", "")


        val color = resources.getColor(R.color.choosed, theme)
        when (savedDialect)
        {
            "南昌话" -> binding.ChooseNam.findViewById<ImageView>(R.id.Nam_choosed)
                .setColorFilter(color)

            "四川话" -> binding.chooseSiCuan.findViewById<ImageView>(R.id.SiCuan_choosed)
                .setColorFilter(color)

            "粤语" -> binding.chooseJyut.findViewById<ImageView>(R.id.Jyut_choosed)
                .setColorFilter(color)
        }


        val dialectBindings = listOf(
            Triple("南昌话", binding.ChooseNam, R.string.welcome_Nam),
            Triple("四川话", binding.chooseSiCuan, R.string.welcome_SiCuan),
            Triple("粤语", binding.chooseJyut, R.string.welcome_Jyut)
        )

        dialectBindings.forEach()//
        { (name, layout, toastResId) ->
            layout.setOnClickListener()//
            {
                if (savedDialect != name)
                {
                    showConfirmDialog(name) //
                    {
                        sp.edit().putString("dialect", name).apply()
                        Toast.makeText(this, getString(toastResId), Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            }
        }
    }

    private fun showConfirmDialog(dialectName: String, onConfirm: () -> Unit)
    {
        AlertDialog.Builder(this)//.setTitle("确认切换")
            .setMessage("确认切换「$dialectName」词典？").setPositiveButton("确定") { _, _ ->
                onConfirm() // 用户确认，执行回调
            }.setNegativeButton("取消", null).show()
    }

    override fun onSupportNavigateUp(): Boolean
    {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

}