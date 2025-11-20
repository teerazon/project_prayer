package com.nonthakorn.nonochanomapp.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.nonthakorn.nonochanomapp.activity.LoginActivity
import com.nonthakorn.nonochanomapp.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_maincontent)

//        // ค้นหาปุ่มด้วย ID ที่กำหนดไว้
//        val loginButton: Button = findViewById(R.id.login_button)
//
//        // ตั้งค่า OnClickListener ให้กับปุ่ม
//        loginButton.setOnClickListener {
//            // สร้าง Intent เพื่อย้ายไป HomeActivity
//            val intent = Intent(this, LoginActivity::class.java)
//            startActivity(intent)
//        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}