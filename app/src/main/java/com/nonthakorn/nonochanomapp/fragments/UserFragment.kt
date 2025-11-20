package com.nonthakorn.nonochanomapp.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import com.nonthakorn.nonochanomapp.R
import com.nonthakorn.nonochanomapp.activity.LoginActivity

class UserFragment : Fragment() {

    private lateinit var logoutUser: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_user, container, false)

        setupViews(view)

        return view
    }

    private fun setupViews(view: View) {
        // ค้นหา TextView สำหรับ logout
        logoutUser = view.findViewById(R.id.logout_user)

        // ตั้งค่าการคลิกสำหรับ logout
        logoutUser.setOnClickListener {
            // ออกจากระบบและกลับไปหน้า Login
            val intent = Intent(requireContext(), LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            requireActivity().finish()
        }
    }

    override fun onResume() {
        super.onResume()
        // อัพเดทข้อมูลผู้ใช้เมื่อกลับมาหน้านี้
        // TODO: โหลดข้อมูลผู้ใช้จาก SharedPreferences หรือ Database
    }
}