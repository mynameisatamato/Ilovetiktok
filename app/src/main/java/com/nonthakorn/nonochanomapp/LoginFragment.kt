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

class LoginFragment : Fragment() {

    private lateinit var emailEditText: TextInputEditText
    private lateinit var passwordEditText: TextInputEditText
    private lateinit var loginButton: Button
    private lateinit var registerLink: TextView
    private lateinit var backIcon: ImageView // [CODE MODIFICATION/ADDITION]

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // ซ่อน Bottom Navigation เมื่ออยู่หน้า Login
        (activity as? MainActivity)?.setBottomNavigationVisibility(false)
        return inflater.inflate(R.layout.fragment_login, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupClickListeners()
    }

    private fun initViews(view: View) {
        emailEditText = view.findViewById(R.id.edit_text_email)
        passwordEditText = view.findViewById(R.id.edit_text_password)
        loginButton = view.findViewById(R.id.button_login)
        registerLink = view.findViewById(R.id.text_register_link)
        backIcon = view.findViewById(R.id.icon_back) // [CODE MODIFICATION/ADDITION]
    }

    private fun setupClickListeners() {
        loginButton.setOnClickListener {
            val email = emailEditText.text.toString()
            val password = passwordEditText.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(context, "Please enter email and password.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // จำลองการ Login:
            if (email == "test@test.com" && password == "123456") {
                Toast.makeText(context, "Login Successful!", Toast.LENGTH_SHORT).show()
                MockUserSession.isLoggedIn = true
                // [CODE MODIFICATION/ADDITION] กลับไปที่ MenuFragment หลัง Login
                (activity as? MainActivity)?.loadFragment(MenuFragment())
            } else {
                Toast.makeText(context, "Invalid credentials. Try test@test.com / 123456", Toast.LENGTH_LONG).show()
            }
        }

        registerLink.setOnClickListener {
            (activity as? MainActivity)?.navigateToFragment(RegisterFragment())
        }

        // [CODE MODIFICATION/ADDITION] คลิกปุ่ม Back
        backIcon.setOnClickListener {
            // ใช้ loadFragment เพื่อกลับไปหน้าหลัก (MenuFragment) และไม่เก็บไว้ใน Back Stack
            (activity as? MainActivity)?.loadFragment(MenuFragment())
        }
    }
}