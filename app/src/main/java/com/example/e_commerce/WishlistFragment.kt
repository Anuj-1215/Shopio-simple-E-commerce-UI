package com.example.e_commerce

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.navigation.fragment.findNavController
import com.example.e_commerce.databinding.FragmentWishlistBinding

class WishlistFragment : Fragment() {

    private var _binding: FragmentWishlistBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWishlistBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvWishlist.layoutManager = LinearLayoutManager(context)
        val adapter = WishlistAdapter(ShoppingManager.wishlist) {
        }
        binding.rvWishlist.adapter = adapter

        binding.btnAddToCart.setOnClickListener {
            if (ShoppingManager.wishlist.isNotEmpty()) {
                ShoppingManager.addAllWishlistToCart()
                adapter.notifyDataSetChanged()
                Toast.makeText(context, "All items added to cart", Toast.LENGTH_SHORT).show()

                findNavController().navigate(R.id.cart)
            } else {
                Toast.makeText(context, "Wishlist is empty", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
