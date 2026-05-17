package com.example.features.login.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.core.common.utils.Constants
import com.example.core.common.utils.EmailValidator
import com.example.features.login.databinding.ActivityLoginBinding
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint
@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val viewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupListeners()
        setupDisabledButtons()
    }
    private fun setupObservers() {
        viewModel.email.observe(this) { email ->
            if (binding.emailInput.text.toString() != email) {
                binding.emailInput.setText(email)
                binding.emailInput.setSelection(email.length)
            }
        }

        viewModel.password.observe(this) { password ->
            if (binding.passwordInput.text.toString() != password) {
                binding.passwordInput.setText(password)
                binding.passwordInput.setSelection(password.length)
            }
        }

        viewModel.isLoginEnabled.observe(this) { isEnabled ->
            binding.loginButton.isEnabled = isEnabled
            binding.loginButton.alpha = if (isEnabled) 1.0f else 0.5f
        }

        viewModel.loginState.observe(this) { state ->
            when (state) {
                is LoginState.Loading -> {
                    binding.loginButton.isEnabled = false
                    binding.loginButton.text = "Вход..."
                }

                is LoginState.Success -> {
                    binding.loginButton.isEnabled = true
                    binding.loginButton.text = "Вход"
                    Snackbar.make(binding.root, state.message, Snackbar.LENGTH_SHORT).show()
                }

                is LoginState.Error -> {
                    binding.loginButton.isEnabled = true
                    binding.loginButton.text = "Вход"
                    Snackbar.make(binding.root, state.message, Snackbar.LENGTH_LONG).show()
                }

                else -> {}
            }
        }
        viewModel.navigateToMain.observe(this) { shouldNavigate ->
            if (shouldNavigate) {
                navigateToMainScreen()
                viewModel.onNavigationHandled()
            }
        }
    }
    private fun setupListeners() {
        binding.emailInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                val input = s?.toString().orEmpty()
                val filtered = EmailValidator.filterLatinAndAllowedSymbols(input)
                if (filtered != input) {
                    binding.emailInput.setText(filtered)
                    binding.emailInput.setSelection(filtered.length)
                }
                viewModel.updateEmail(filtered)
            }
        })

        binding.passwordInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                viewModel.updatePassword(s?.toString().orEmpty())
            }
        })

        binding.loginButton.setOnClickListener {
            viewModel.onLoginClick()
        }

        binding.vkButton.setOnClickListener {
            openBrowser(Constants.VK_URL)
        }

        binding.okButton.setOnClickListener {
            openBrowser(Constants.OK_URL)
        }
    }
    private fun setupDisabledButtons() {
        binding.registerButton.isEnabled = false
        binding.registerButton.alpha = 0.5f
        binding.forgotPasswordButton.isEnabled = false
        binding.forgotPasswordButton.alpha = 0.5f
    }
    private fun openBrowser(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }
    private fun navigateToMainScreen() {
        try {
            val intent = Intent()
            intent.setClassName("com.example.androidtest", "com.example.androidtest.MainActivity")
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            e.printStackTrace()
            android.widget.Toast.makeText(
                this,
                "Ошибка перехода",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }
}