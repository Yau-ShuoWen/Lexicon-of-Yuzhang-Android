package com.example.lancong.dataStructure

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class DynamicAdapter(
    activity: FragmentActivity,
    private val items: List<String>
) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = items.size

    override fun createFragment(position: Int): Fragment
    {
        return ContentFragment.newInstance(items[position])
    }
}
