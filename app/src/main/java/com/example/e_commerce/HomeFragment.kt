package com.example.e_commerce

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.SearchView
import android.widget.TextView
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.e_commerce.modles.Product

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val v = inflater.inflate(R.layout.fragment_home, container, false)
        val viewBtn = v.findViewById<TextView>(R.id.category_viewbtn)
        val cartbtn = v.findViewById<ImageView>(R.id.carticbtn)
        val cartCount = v.findViewById<TextView>(R.id.cart_count)
        val searchView = v.findViewById<SearchView>(R.id.search_view)

        cartCount.text = ShoppingManager.cart.size.toString()

        cartbtn.setOnClickListener {
            findNavController().navigate(R.id.cart)
        }

        viewBtn.setOnClickListener {
            findNavController().navigate(R.id.catagories)
        }

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                Toast.makeText(context, "Searching for: $query", Toast.LENGTH_SHORT).show()
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean = true
        })

        val categoryIds = listOf(
            R.id.btn_cat_men, R.id.btn_cat_women, R.id.btn_cat_shoes,
            R.id.btn_cat_electronics, R.id.btn_cat_bags
        )
        categoryIds.forEach { id ->
            v.findViewById<View>(id)?.setOnClickListener {
                findNavController().navigate(R.id.catagories)
            }
        }

        val products = listOf(
            Product("1", "Nike Air Max", 120.0, R.drawable.img_nike),
            Product("2", "Apple Watch", 250.0, R.drawable.img_watch),
            Product("3", "Nike Air Jordan", 1500.0, R.drawable.ic_shoe),
            Product("4", "Backpack", 50.0, R.drawable.ic_bag),
            Product("5", "Galaxy S25", 545.0, R.drawable.ic_phone),
            Product("6", "Boat Nirvana", 20.0, R.drawable.buds),
            Product("7", "Lenovo Ideapad", 810.0, R.drawable.laptop),
            Product("8", "Office Chair", 480.0, R.drawable.chair),
            Product("9", "Creatine", 15.0, R.drawable.creatine),
            Product("10", "USB Hub", 25.0, R.drawable.usb_hub)
        )

        val wishlistIcons = listOf(
            v.findViewById<ImageView>(R.id.wishlist_nike) to products[0],
            v.findViewById<ImageView>(R.id.wishlist_apple_watch) to products[1],
            v.findViewById<ImageView>(R.id.wishlist_nike_jordan) to products[2],
            v.findViewById<ImageView>(R.id.wishlist_backpack) to products[3],
            v.findViewById<ImageView>(R.id.wishlist_galaxy) to products[4],
            v.findViewById<ImageView>(R.id.wishlist_boat) to products[5],
            v.findViewById<ImageView>(R.id.wishlist_lenovo) to products[6],
            v.findViewById<ImageView>(R.id.wishlist_chair) to products[7],
            v.findViewById<ImageView>(R.id.wishlist_creatine) to products[8],
            v.findViewById<ImageView>(R.id.wishlist_usb) to products[9]
        )

        wishlistIcons.forEach { (icon, product) ->
            if (icon != null) {
                updateWishlistIcon(icon, ShoppingManager.isInWishlist(product.id))
                icon.setOnClickListener {
                    val isAdded = ShoppingManager.toggleWishlist(product)
                    updateWishlistIcon(icon, isAdded)
                    if (isAdded) {
                        Toast.makeText(context, "${product.name} added to wishlist", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(context, "${product.name} removed from wishlist", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        return v
    }

    private fun updateWishlistIcon(icon: ImageView, isInWishlist: Boolean) {
        if (isInWishlist) {
            icon.setImageResource(R.drawable.wishlist_filled)
            icon.setColorFilter(Color.RED)
        } else {
            icon.setImageResource(R.drawable.wishlist)
            icon.clearColorFilter()
        }
    }

    override fun onResume() {
        super.onResume()
        view?.findViewById<TextView>(R.id.cart_count)?.text = ShoppingManager.cart.size.toString()
    }

    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) = HomeFragment()
    }
}
