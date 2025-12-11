package com.nonthakorn.nonochanomapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : BaseActivity() {

    private lateinit var bottomNavigationView: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // **แนะนำให้ตรวจสอบชื่อ Layout ที่ถูกต้องในโปรเจกต์ของคุณ**
        // หากโค้ดเดิมใช้ activity_main_new ให้เปลี่ยนกลับดังนี้:
        setContentView(R.layout.activity_main_new)
        // หากคุณยืนยันว่าเปลี่ยนชื่อ Layout ใน XML แล้วเป็น activity_main ก็ให้ใช้โค้ดเดิม

        HistoryFragment.OrderRepository.initializeOrders(this)

        bottomNavigationView = findViewById(R.id.bottom_navigation)

        if (savedInstanceState == null) {
            loadFragment(MenuFragment())
        }

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_menu -> {
                    loadFragment(MenuFragment())
                    true
                }
                R.id.nav_history -> {
                    loadFragment(HistoryFragment())
                    true
                }
                R.id.nav_profile -> {
                    // [CODE MODIFICATION/ADDITION] ProfileFragment จะจัดการเรื่องการ Login เอง
                    loadFragment(ProfileFragment())
                    true
                }
                else -> false
            }
        }
    }

    fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    fun navigateToFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
    }

    fun setBottomNavigationVisibility(visible: Boolean) {
        bottomNavigationView.visibility = if (visible) {
            android.view.View.VISIBLE
        } else {
            android.view.View.GONE
        }
    }
}