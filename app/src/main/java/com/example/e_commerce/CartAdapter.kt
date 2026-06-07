package com.example.e_commerce

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerce.modles.Product

class CartAdapter(
    private val products: MutableList<Product>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<CartAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val productImage: ImageView = view.findViewById(R.id.cart_item_image)
        val productName: TextView = view.findViewById(R.id.cart_item_name)
        val productPrice: TextView = view.findViewById(R.id.cart_item_price)
        val productQuantity: TextView = view.findViewById(R.id.cart_item_quantity)
        val btnPlus: TextView = view.findViewById(R.id.btn_plus)
        val btnMinus: TextView = view.findViewById(R.id.btn_minus)
        val btnDelete: ImageView = view.findViewById(R.id.btn_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = products[holder.bindingAdapterPosition]
        holder.productImage.setImageResource(product.imageResource)
        holder.productName.text = product.name
        holder.productPrice.text = "$${String.format("%.2f", product.price * product.quantity)}"
        holder.productQuantity.text = product.quantity.toString()

        holder.btnPlus.setOnClickListener {
            val currentPos = holder.bindingAdapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                ShoppingManager.updateCartQuantity(products[currentPos].id, true)
                notifyItemChanged(currentPos)
                onUpdate()
            }
        }

        holder.btnMinus.setOnClickListener {
            val currentPos = holder.bindingAdapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                val p = products[currentPos]
                if (p.quantity > 1) {
                    ShoppingManager.updateCartQuantity(p.id, false)
                    notifyItemChanged(currentPos)
                    onUpdate()
                }
            }
        }

        holder.btnDelete.setOnClickListener {
            val currentPos = holder.bindingAdapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                val p = products[currentPos]
                ShoppingManager.removeFromCart(p.id)
                notifyItemRemoved(currentPos)
                notifyItemRangeChanged(currentPos, products.size)
                onUpdate()
            }
        }
    }

    override fun getItemCount() = products.size
}
