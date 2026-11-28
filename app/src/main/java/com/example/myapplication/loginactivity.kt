package com.example.controle

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val rbAdmin = findViewById<RadioButton>(R.id.rbAdmin)
        val rbClient = findViewById<RadioButton>(R.id.rbClient)

        btnLogin.setOnClickListener {
            if (rbAdmin.isChecked) {
                val intent = Intent(this, AjouterProduitActivity::class.java)
                startActivity(intent)
            } else if (!rbClient.isChecked) {
                Toast.makeText(this, "Choisissez Admin ou Client", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
