package com.example.lancong.dataStructure

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.lancong.R
import com.example.lancong.ui.style.RenderTool.renderMixedWithCambriaAndSimSun

class SearchAnswerAdapter(private val items: List<NamCharPreview>,
                          private val onItemClick: (NamCharPreview) -> Unit) :
    RecyclerView.Adapter<SearchAnswerAdapter.ViewHolder>()
{

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)
    {
        val tvHanzi: TextView = itemView.findViewById(R.id.tvHanzi)
        val tvExplain: TextView = itemView.findViewById(R.id.tvExplain)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder
    {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_search_answer, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int)
    {
        val item = items[position]
        holder.tvHanzi.text = renderMixedWithCambriaAndSimSun(holder.itemView.context, (item.hanzi ?: "")+(item.stdPy ?: ""))
        holder.tvExplain.text = renderMixedWithCambriaAndSimSun(holder.itemView.context, item.explain?:"")
        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount() = items.size
}
