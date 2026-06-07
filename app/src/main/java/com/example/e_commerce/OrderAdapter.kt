package com.example.e_commerce

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerce.databinding.ItemOrderBinding
import com.example.e_commerce.modles.Order
import java.text.SimpleDateFormat
import java.util.Locale

class OrderAdapter(private val orders: List<Order>) : RecyclerView.Adapter<OrderAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val order = orders[position]
        val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

        holder.binding.tvOrderId.text = "Order ${order.orderId}"
        holder.binding.tvOrderDate.text = dateFormat.format(order.date)
        holder.binding.tvOrderStatus.text = order.status
        holder.binding.tvOrderTotal.text = "$${String.format("%.2f", order.totalAmount)}"
        holder.binding.tvOrderItemCount.text = "${order.items.size} ${if (order.items.size == 1) "Item" else "Items"}"


        holder.binding.itemImageContainer.removeAllViews()
        order.items.take(3).forEach { product ->
            val imageView = ImageView(holder.itemView.context)
            val params = LinearLayout.LayoutParams(
                holder.itemView.context.resources.getDimensionPixelSize(androidx.cardview.R.dimen.cardview_compat_inset_shadow) * 50 / 5,
                holder.itemView.context.resources.getDimensionPixelSize(androidx.cardview.R.dimen.cardview_compat_inset_shadow) * 50 / 5
            )

            val size = (50 * holder.itemView.context.resources.displayMetrics.density).toInt()
            val margin = (8 * holder.itemView.context.resources.displayMetrics.density).toInt()
            val fixedParams = LinearLayout.LayoutParams(size, size)
            fixedParams.setMargins(0, 0, margin, 0)
            
            imageView.layoutParams = fixedParams
            imageView.scaleType = ImageView.ScaleType.CENTER_CROP
            imageView.setImageResource(product.imageResource)
            holder.binding.itemImageContainer.addView(imageView)
        }
    }

    override fun getItemCount() = orders.size
}
