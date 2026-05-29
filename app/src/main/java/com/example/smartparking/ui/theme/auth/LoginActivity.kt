package com.example.smartparking.ui.theme.auth

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.smartparking.MainActivity
import com.example.smartparking.R
import com.example.smartparking.ui.auth.RegisterActivity

import com.example.smartparking.viewmodel.AuthViewModel

class LoginActivity : AppCompatActivity() {

    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)

        val loginBtn = findViewById<Button>(R.id.loginBtn)

        val goRegister =
            findViewById<TextView>(R.id.goRegister)

        loginBtn.setOnClickListener {

            viewModel.login(
                email.text.toString(),
                password.text.toString()
            )
        }

        goRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }

        viewModel.loginState.observe(this) {

            when(it) {

                is UiState.Loading -> {
                    Toast.makeText(
                        this,
                        "Chargement...",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                is UiState.Success -> {

                    startActivity(
                        Intent(
                            this,
                            MainActivity::class.java
                        )
                    )

                    finish()
                }

                is UiState.Error -> {

                    Toast.makeText(
                        this,
                        it.message,
                        Toast.LENGTH_LONG
                    ).show()
                }

                else -> {}
            }
        }
    }
}