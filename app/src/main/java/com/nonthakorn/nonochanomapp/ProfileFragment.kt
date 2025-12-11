package com.nonthakorn.nonochanomapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment

// [CODE MODIFICATION/ADDITION] Mock Session Manager สำหรับการทดสอบ
object MockUserSession {
    var isLoggedIn: Boolean = false // สถานะเริ่มต้นเป็นยังไม่ได้ Login
}

class ProfileFragment : Fragment() {

    private lateinit var iconFlag: ImageView
    private lateinit var logoutButton: TextView
    // [CODE MODIFICATION/ADDITION] เพิ่มตัวแปรสำหรับ TextView ที่แสดงข้อมูล
    private lateinit var profileName: TextView
    private lateinit var profileEmail: TextView
    private lateinit var profilePhone: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // [CODE MODIFICATION/ADDITION] ตรวจสอบสถานะการ Login
        if (MockUserSession.isLoggedIn) {
            // ถ้า Login แล้ว, แสดง ProfileFragment และแสดง Bottom Nav
            (activity as? MainActivity)?.setBottomNavigationVisibility(true)
            return inflater.inflate(R.layout.fragment_profile, container, false)
        } else {
            // ถ้ายังไม่ได้ Login, ไปที่ LoginFragment และซ่อน Bottom Nav
            (activity as? MainActivity)?.setBottomNavigationVisibility(false)
            (activity as? MainActivity)?.loadFragment(LoginFragment())
            return null // ไม่ต้อง inflate view ของ ProfileFragment
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // โค้ดส่วนนี้จะทำงานเฉพาะเมื่อ MockUserSession.isLoggedIn เป็น true เท่านั้น
        if (MockUserSession.isLoggedIn) {
            initViews(view)
            setupClickListeners()
            updateFlagIcon()
            // [CODE MODIFICATION/ADDITION] โหลดข้อมูลผู้ใช้สมมติ
            loadUserProfileData()
        }
    }

    private fun initViews(view: View) {
        iconFlag = view.findViewById(R.id.icon_flag)
        logoutButton = view.findViewById(R.id.logout_user)
        // [CODE MODIFICATION/ADDITION]
        profileName = view.findViewById(R.id.profile_name)
        profileEmail = view.findViewById(R.id.profile_email)
        profilePhone = view.findViewById(R.id.profile_phone)
    }

    private fun loadUserProfileData() {
        // [CODE MODIFICATION/ADDITION] จำลองการโหลดข้อมูล
        profileName.text = getString(R.string.nonolnwza)
        profileEmail.text = getString(R.string.nongnono56_gmail_com)
        profilePhone.text = getString(R.string._0825169999)
    }

    private fun setupClickListeners() {
        // คลิกที่ธงเพื่อเปลี่ยนภาษา
        iconFlag.setOnClickListener {
            val languageFragment = LanguageSwitchFragment()
            (activity as? MainActivity)?.navigateToFragment(languageFragment)
        }

        // [CODE MODIFICATION/ADDITION] เพิ่ม Listener สำหรับปุ่ม Logout
        logoutButton.setOnClickListener {
            // จำลองการ Logout
            MockUserSession.isLoggedIn = false
            // ไปหน้า Login
            (activity as? MainActivity)?.loadFragment(LoginFragment())
        }
    }

    private fun updateFlagIcon() {
        if (LocaleHelper.isEnglishLanguage(requireContext())) {
            iconFlag.setImageResource(R.drawable.ic_thailand)
        } else {
            iconFlag.setImageResource(R.drawable.ic_thailand)
        }
    }

    override fun onResume() {
        super.onResume()
        // [CODE MODIFICATION/ADDITION] ตรวจสอบสถานะก่อนเรียก updateFlagIcon
        if (MockUserSession.isLoggedIn) {
            updateFlagIcon()
        }
    }
}