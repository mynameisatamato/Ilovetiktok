package com.nonthakorn.nonochanomapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView // [CODE MODIFICATION/ADDITION]
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.textfield.TextInputEditText

class RegisterFragment : Fragment() {

    private lateinit var displayNameEditText: TextInputEditText
    private lateinit var emailEditText: TextInputEditText
    private lateinit var passwordEditText: TextInputEditText
    private lateinit var confirmPasswordEditText: TextInputEditText
    private lateinit var registerButton: Button
    private lateinit var loginLink: TextView
    private lateinit var backIcon: ImageView // [CODE MODIFICATION/ADDITION]

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // ซ่อน Bottom Navigation เมื่ออยู่หน้า Register
        (activity as? MainActivity)?.setBottomNavigationVisibility(false)
        return inflater.inflate(R.layout.fragment_register, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupClickListeners()
    }

    private fun initViews(view: View) {
        displayNameEditText = view.findViewById(R.id.edit_text_display_name)
        emailEditText = view.findViewById(R.id.edit_text_email)
        passwordEditText = view.findViewById(R.id.edit_text_password)
        confirmPasswordEditText = view.findViewById(R.id.edit_text_confirm_password)
        registerButton = view.findViewById(R.id.button_register)
        loginLink = view.findViewById(R.id.text_login_link)
        backIcon = view.findViewById(R.id.icon_back) // [CODE MODIFICATION/ADDITION]
    }

    private fun setupClickListeners() {
        registerButton.setOnClickListener {
            val displayName = displayNameEditText.text.toString()
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()
            val confirmPassword = confirmPasswordEditText.text.toString()

            if (displayName.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(context, "Please fill all fields.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(context, "Passwords do not match.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // จำลองการลงทะเบียน
            Toast.makeText(context, "Registration Successful for $displayName! Please Login.", Toast.LENGTH_LONG).show()
            (activity as? MainActivity)?.loadFragment(LoginFragment())
        }

        loginLink.setOnClickListener {
            (activity as? MainActivity)?.loadFragment(LoginFragment())
        }

        // [CODE MODIFICATION/ADDITION] คลิกปุ่ม Back
        backIcon.setOnClickListener {
            // ใช้ loadFragment เพื่อกลับไปหน้าหลัก (MenuFragment)
            (activity as? MainActivity)?.loadFragment(MenuFragment())
        }
    }
}