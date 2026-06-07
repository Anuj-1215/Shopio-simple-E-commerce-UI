package com.example.e_commerce

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerce.modles.Product

class WishlistAdapter(
    private val products: MutableList<Product>,
    private val onRemove: () -> Unit
) : RecyclerView.Adapter<WishlistAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val productImage: ImageView = view.findViewById(R.id.wishlist_item_image)
        val productName: TextView = view.findViewById(R.id.wishlist_item_name)
        val productPrice: TextView = view.findViewById(R.id.wishlist_item_price)
        val btnRemove: ImageView = view.findViewById(R.id.btn_remove_wishlist)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_wishlist, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = products[holder.bindingAdapterPosition]
        holder.productImage.setImageResource(product.imageResource)
        holder.productName.text = product.name
        holder.productPrice.text = "$${String.format("%.2f", product.price)}"

        holder.btnRemove.setOnClickListener {
            val currentPos = holder.bindingAdapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                ShoppingManager.toggleWishlist(products[currentPos])
                notifyItemRemoved(currentPos)
                onRemove()
            }
        }
    }

    override fun getItemCount() = products.size
}
