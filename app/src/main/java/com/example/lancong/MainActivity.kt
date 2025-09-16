package com.example.lancong

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.example.lancong.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity()
{
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?)
    {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val navView: BottomNavigationView = binding.navView

        val navController = findNavController(R.id.nav_host_fragment_activity_main)

        initializeDefaultPreferences(this)

        // 获取方言设置
        val sharedPref = getSharedPreferences("UserSettings", Context.MODE_PRIVATE)
        val savedDialect = sharedPref.getString("dialect", "ganeral") ?: "ganeral"
        updateNavBarTitles(savedDialect)


        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_search,
                R.id.navigation_study,
                R.id.navigation_pronunciation,
                R.id.navigation_mine
            )
        )
        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)



        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true)
        {
            override fun handleOnBackPressed()
            {
                // 将应用程序移动到后台而不是关闭
                moveTaskToBack(true)
            }
        })
    }

    private fun updateNavBarTitles(savedDialect: String)
    {
        val navView: BottomNavigationView = binding.navView
        when (savedDialect)
        {
            "南昌话" ->
            {
                navView.menu.findItem(R.id.navigation_search).title =
                    getString(R.string.title_search_Nam)
                navView.menu.findItem(R.id.navigation_study).title =
                    getString(R.string.title_study_Nam)
                navView.menu.findItem(R.id.navigation_pronunciation).title =
                    getString(R.string.title_translate_Nam)
                navView.menu.findItem(R.id.navigation_mine).title =
                    getString(R.string.title_mine_Nam)
            }

            "粤语" ->
            {
                navView.menu.findItem(R.id.navigation_search).title =
                    getString(R.string.title_search_Jyut)
                navView.menu.findItem(R.id.navigation_study).title =
                    getString(R.string.title_study_Jyut)
                navView.menu.findItem(R.id.navigation_pronunciation).title =
                    getString(R.string.title_translate_Jyut)
                navView.menu.findItem(R.id.navigation_mine).title =
                    getString(R.string.title_mine_Jyut)
            }

            else ->
            { // 默认为 ganeral
                navView.menu.findItem(R.id.navigation_search).title =
                    getString(R.string.title_search_ganeral)
                navView.menu.findItem(R.id.navigation_study).title =
                    getString(R.string.title_study_ganeral)
                navView.menu.findItem(R.id.navigation_pronunciation).title =
                    getString(R.string.title_translate_ganeral)
                navView.menu.findItem(R.id.navigation_mine).title =
                    getString(R.string.title_mine_ganeral)
            }
        }
    }

    /**
     * 第一次打开应用的设置
     * */
    private fun initializeDefaultPreferences(context: Context)
    {
        val prefs = context.getSharedPreferences("setting", Context.MODE_PRIVATE)
        val isFirstRun = prefs.getBoolean("is_first_run", true)

        if (isFirstRun)
        {
            with(prefs.edit()) {
                putString("dialect", "南昌话").apply()



                putBoolean("is_first_run", false)
                apply()
            }
        }
    }

}