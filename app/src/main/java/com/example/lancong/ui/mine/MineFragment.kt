package com.example.lancong.ui.mine

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.lancong.databinding.FragmentMineBinding
import com.example.lancong.ui.mine.changeDialect.ChangeDialectActivity
import com.example.lancong.ui.mine.testConnect.TestConnectActivity

/*
* 整理完成，見https://chatgpt.com/c/680ef955-eab8-8005-b309-2fc91cbbc0eb
*
* */

class MineFragment : Fragment()
{
    private var _binding: FragmentMineBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View
    {
        _binding = FragmentMineBinding.inflate(inflater, container, false)
        val root: View = binding.root
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?)
    {
        super.onViewCreated(view, savedInstanceState)

        // 给“切换方言”设置点击事件
        binding.changeDialact.setOnClickListener {
            // 导航到 ChangeDialectFragment
            val intent = Intent(requireContext(), ChangeDialectActivity::class.java)
            startActivity(intent)
        }

        binding.llSettings.setOnClickListener{
            val intent = Intent(requireContext(), TestConnectActivity::class.java)
            startActivity(intent)
        }

//        binding.favorite.setOnClickListener{
//            val intent = Intent(requireContext(), ChangeNamStyle::class.java)
//            startActivity(intent)
//        }

    }

    override fun onDestroyView()
    {
        super.onDestroyView()
        _binding = null
    }
}
