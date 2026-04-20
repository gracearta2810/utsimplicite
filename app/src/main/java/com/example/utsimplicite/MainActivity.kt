package com.example.utsimplicite

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // ====== INIT VIEW ======
        val edtMaps = findViewById<EditText>(R.id.edtMaps)
        val edtShare = findViewById<EditText>(R.id.edtShare)
        val edtWeb = findViewById<EditText>(R.id.edtWeb)

        val btnMaps = findViewById<Button>(R.id.btnMaps)
        val btnShare = findViewById<Button>(R.id.btnShare)
        val btnWeb = findViewById<Button>(R.id.btnWeb)
        val btnCamera = findViewById<Button>(R.id.btnCamera)

        // ====== GOOGLE MAPS ======
        btnMaps.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("geo:0,0?q=" + edtMaps.text.toString())
            startActivity(intent)
        }

        // ====== SHARE TEXT ======
        btnShare.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.putExtra(Intent.EXTRA_TEXT, edtShare.text.toString())
            intent.type = "text/plain"
            startActivity(intent)
        }

        // ====== WEBSITE ======
        btnWeb.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse(edtWeb.text.toString())
            startActivity(intent)
        }

        // ====== CAMERA ======
        btnCamera.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(intent)
        }
    }
}