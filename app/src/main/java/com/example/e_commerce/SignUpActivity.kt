package com.example.e_commerce

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.e_commerce.databinding.ActivitySignUpBinding
import com.example.e_commerce.modles.signup_details
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class SignUpActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase

    private lateinit var reference: DatabaseReference

    private lateinit var binding: ActivitySignUpBinding
    override fun onCreate(savedInstanceState: Bundle?) {

        database = FirebaseDatabase.getInstance()

        reference = database.getReference("Students")


        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySignUpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        reference = FirebaseDatabase.getInstance().getReference("Students")

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.signUpbtn.setOnClickListener {
            val name = binding.fullName.text.toString()
            val email = binding.mail.text.toString()
            val password = binding.createPass.text.toString()
            val confirmPassword = binding.confirmPass.text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password == confirmPassword) {
                val studentId = reference.push().key!!
                val details = signup_details(
                    name = name,
                    email = email,
                    password = password,
                    confirm_password = confirmPassword,
                )

                reference.child(studentId).setValue(details).addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                        val loginGo = Intent(this, LoginActivity::class.java)
                        loginGo.putExtra("Email", email)
                        loginGo.putExtra("Name", name)
                        startActivity(loginGo)
                        finish()
                    } else {
                        Toast.makeText(this, "Registration Failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                    }
                }
            } else {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            }
        }

        binding.login.setOnClickListener {
            val loginGo = Intent(this, LoginActivity::class.java)
            startActivity(loginGo)
        }
    }
}