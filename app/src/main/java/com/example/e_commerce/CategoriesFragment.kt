package com.example.e_commerce

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class CategoriesFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.activity_catagories, container, false)
        
        view.findViewById<View>(R.id.btn_back_categories).setOnClickListener {
            findNavController().navigateUp()
        }


        val categoryIds = listOf(
            R.id.cat_men, R.id.cat_women, R.id.cat_shoes, 
            R.id.cat_electronics, R.id.cat_bags, R.id.cat_accessories
        )

        categoryIds.forEach { id ->
            view.findViewById<View>(id)?.setOnClickListener {
                Toast.makeText(context, "Browsing this category...", Toast.LENGTH_SHORT).show()
            }
        }
        
        return view
    }
}
