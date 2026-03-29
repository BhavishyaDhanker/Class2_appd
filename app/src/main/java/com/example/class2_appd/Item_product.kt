package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.class2_appd.Product
import com.example.class2_appd.R

class ItemAdapter(private val itemList: List<Product>) :
    RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleText: TextView = itemView.findViewById(R.id.tvTitle)
        val priceText: TextView = itemView.findViewById(R.id.tvPrice)
        val descText:  TextView = itemView.findViewById(R.id.tvDesc)
        val qtyText:   TextView = itemView.findViewById(R.id.tvQty)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_card, parent, false)
        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val item = itemList[position]
        holder.titleText.text = item.title
        holder.priceText.text = "$" + item.price.toString()
        holder.descText.text = item.description
        holder.qtyText.text = "Quantity - " + item.minimumOrderQuantity.toString()
    }

    override fun getItemCount(): Int = itemList.size
}