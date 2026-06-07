package com.example.e_commerce

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.e_commerce.databinding.ActivityLoginBinding
import com.example.e_commerce.modles.signup_details
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class LoginActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase

    private lateinit var reference: DatabaseReference

    private lateinit var binding: ActivityLoginBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        database = FirebaseDatabase.getInstance()

        reference = database.getReference("Students")



        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val putMail = (intent.getStringExtra("Email"))

        binding.mail.setText(putMail)

        binding.signupbtn.setOnClickListener {
            val signupGo = Intent(this, SignUpActivity::class.java)
            startActivity(signupGo)
        }

        binding.loginbtn.setOnClickListener {
            val email = binding.mail.text.toString()
            val password = binding.password.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                reference.addListenerForSingleValueEvent(object : ValueEventListener {
                    override fun onDataChange(snapshot: DataSnapshot) {
                        var loginSuccessful = false
                        var userName = ""
                        var userEmail = ""
                        for (data in snapshot.children) {
                            val details = data.getValue(signup_details::class.java)
                            if (details != null && details.email == email && details.password == password) {
                                loginSuccessful = true
                                userName = details.name ?: ""
                                userEmail = details.email ?: ""
                                break
                            }
                        }

                        if (loginSuccessful) {
                            val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                            with(sharedPref.edit()) {
                                putBoolean("IS_LOGGED_IN", true)
                                putString("USER_NAME", userName)
                                putString("USER_EMAIL", userEmail)
                                apply()
                            }

                            Toast.makeText(this@LoginActivity, "Login Successful", Toast.LENGTH_SHORT).show()
                            val homeGo = Intent(this@LoginActivity, homeActivity::class.java)
                            homeGo.putExtra("NAME", userName)
                            homeGo.putExtra("EMAIL", userEmail)
                            startActivity(homeGo)
                            finish()
                        } else {
                            Toast.makeText(this@LoginActivity, "Invalid Email or Password", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onCancelled(error: DatabaseError) {
                        Toast.makeText(this@LoginActivity, "Database Error: ${error.message}", Toast.LENGTH_SHORT).show()
                    }
                })
            }
        }
    }
}
