package com.example.lancong.ui.mine

import android.R
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MineViewModel : ViewModel() {
    val menuItems = MutableLiveData<List<MineItem>>()

    init {
        loadMenuItems()
    }

    private fun loadMenuItems() {
//        menuItems.value = listOf(
//            MineItem("个人信息", R.drawable.ic_menu_set_as),
//            MineItem("账户安全", R.drawable.ic_menu_set_as),
//            MineItem("设置", R.drawable.ic_menu_set_as),
//            MineItem("帮助与反馈", R.drawable.ic_menu_set_as)
//        )
    }
}

data class MineItem(val title: String, val iconRes: Int)


//class MineViewModel : ViewModel()
//{
////    fun getMineItems(): List<MineItem>
////    {
////        val items: MutableList<MineItem> = ArrayList<MineItem>()
////        items.add(MineItem("个人资料", R.drawable.ic_profile))
////        items.add(MineItem("设置", R.drawable.ic_settings))
////        items.add(MineItem("帮助与反馈", R.drawable.ic_help))
////        return items
////    }
////    private val _text = MutableLiveData<String>().apply {
////        value = "我的界面"
////    }
////    val text: LiveData<String> = _text
//}