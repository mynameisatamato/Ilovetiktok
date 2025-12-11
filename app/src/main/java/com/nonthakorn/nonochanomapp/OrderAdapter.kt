package com.nonthakorn.nonochanomapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nonthakorn.nonochanomapp.LocaleHelper
import com.nonthakorn.nonochanomapp.R
import com.nonthakorn.nonochanomapp.models.Order

class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    private val imageProduct: ImageView = itemView.findViewById(R.id.imageProduct)
    private val tvDateTime: TextView = itemView.findViewById(R.id.tvDateTime)
    private val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
    private val tvMenu: TextView = itemView.findViewById(R.id.tvMenu)
    private val tvMenuSize: TextView = itemView.findViewById(R.id.tvMenuSize)
    private val tvToppings: TextView = itemView.findViewById(R.id.tvToppings)

    fun bind(order: Order, isEnglish: Boolean) {
        imageProduct.setImageResource(order.imageResource)
        tvDateTime.text = order.dateTime
        tvStatus.text = order.getStatus(isEnglish)
        tvStatus.setTextColor(order.statusColor)

        val context = itemView.context
        tvMenu.text = if (isEnglish) {
            "Menu: ${order.getMenu(isEnglish)}"
        } else {
            "เมนู: ${order.getMenu(isEnglish)}"
        }

        tvMenuSize.text = if (isEnglish) {
            "Cup Size: ${order.getMenuSize(isEnglish)}"
        } else {
            "ขนาดแก้ว: ${order.getMenuSize(isEnglish)}"
        }

        tvToppings.text = order.getToppings(isEnglish)
    }
}

class OrderAdapter(private var orders: List<Order>) : RecyclerView.Adapter<OrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_history, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val isEnglish = LocaleHelper.isEnglishLanguage(holder.itemView.context)
        holder.bind(orders[position], isEnglish)
    }

    override fun getItemCount(): Int = orders.size

    fun updateOrders(newOrders: List<Order>) {
        orders = newOrders
        notifyDataSetChanged()
    }

    fun updateLanguage(context: android.content.Context) {
        // ไม่จำเป็นต้องเปลี่ยน isEnglish ใน Adapter แล้ว เนื่องจากมีการคำนวณใน onBindViewHolder
        notifyDataSetChanged()
    }

    fun addOrder(order: Order) {
        val mutableOrders = orders.toMutableList()
        mutableOrders.add(0, order)
        orders = mutableOrders
        notifyItemInserted(0)
    }
}