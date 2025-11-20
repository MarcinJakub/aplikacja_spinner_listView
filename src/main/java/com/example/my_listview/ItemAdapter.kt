package com.example.my_listview

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class ItemAdapter (
    private val context: Context,
    private val images: List<Int>,
    private val titles: List<String>,
    private val descriptions: List<String>
): BaseAdapter() {
    override fun getCount(): Int {
        return images.size
    }

    override fun getItem(position: Int): Any? {
        return images[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(
        position: Int,
        p1: View?,
        p2: ViewGroup?
    ): View? {
        val itemLayer = View.inflate(context, R.layout.item_list, null)
        val imageView: ImageView = itemLayer.findViewById(R.id.zwierz)
        val title: TextView = itemLayer.findViewById(R.id.title)
        val description: TextView = itemLayer.findViewById(R.id.description)

        imageView.setImageResource(images[position])
        title.text = titles[position]
        description.text = descriptions[position]

        return itemLayer
    }
}