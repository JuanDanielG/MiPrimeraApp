package com.example.miprimeraapp.saludarapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.miprimeraapp.R

class SaludarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_saludar)

        val btnEnviar = findViewById<Button>(R.id.btnEnviar)
        val etNombre = findViewById<EditText>(R.id.etNombre)

        btnEnviar.setOnClickListener {
            val name = etNombre.text.toString()
            if(name.isNotEmpty()){
                val intent = Intent(this, ResultadoActivity::class.java)
                intent.putExtra( "EXTRA_NAME",name)
                startActivity(intent)
            }
        }
    }
}