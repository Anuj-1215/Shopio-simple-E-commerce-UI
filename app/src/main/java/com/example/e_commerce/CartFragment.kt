package com.example.e_commerce

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.e_commerce.databinding.ActivityCartBinding

class CartFragment : Fragment() {
    private var _binding: ActivityCartBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ActivityCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvCart.layoutManager = LinearLayoutManager(context)
        val adapter = CartAdapter(ShoppingManager.cart) {
            updateTotals()
        }
        binding.rvCart.adapter = adapter

        updateTotals()

        binding.back.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnCheckout.setOnClickListener {
            if (ShoppingManager.checkout()) {
                adapter.notifyDataSetChanged()
                updateTotals()
                Toast.makeText(context, "Order Placed Successfully!", Toast.LENGTH_LONG).show()
                findNavController().navigate(R.id.home)
            } else {
                Toast.makeText(context, "Your cart is empty", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateTotals() {
        val subtotal = ShoppingManager.cart.sumOf { it.price * it.quantity }
        val shipping = if (subtotal > 0) 20.0 else 0.0
        val total = subtotal + shipping

        binding.tvSubtotal.text = "$${String.format("%.2f", subtotal)}"
        binding.tvShipping.text = "$${String.format("%.2f", shipping)}"
        binding.tvTotal.text = "$${String.format("%.2f", total)}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
