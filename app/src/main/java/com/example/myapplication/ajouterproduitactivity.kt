package com.example.controle

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class AjouterProduitActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ajouter_produit)

        val etTitre = findViewById<EditText>(R.id.etTitre)
        val etPrix = findViewById<EditText>(R.id.etPrix)
        val btnCancel = findViewById<Button>(R.id.btnCancel)
        val btnCreate = findViewById<Button>(R.id.btnCreate)

        btnCreate.setOnClickListener {
            val titre = etTitre.text.toString()
            val prix = etPrix.text.toString().toDouble()

            val produit = Produit(1, titre, 0.0, prix)
            produit.afficher()
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }
}
