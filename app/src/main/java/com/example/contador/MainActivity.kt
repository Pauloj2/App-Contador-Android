package com.example.contador

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    private  var contador = 0

    private lateinit var textResultado: TextView
    private lateinit var btnDiminuir: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        textResultado = findViewById(R.id.textResultado)
        btnDiminuir = findViewById(R.id.btnDiminuir)

       val recup = getSharedPreferences("contador_recup", Context.MODE_PRIVATE)
       contador = recup.getInt("valor_contador", 0)

       atualizarTela()
    }
    fun aumentar(view : View){
        contador += 1
        atualizarTela()
    }
    fun diminuir(view: View) {
        if (contador > 0) contador -= 1
        atualizarTela()
    }
    fun resetar(view: View) {

        AlertDialog.Builder(this)
            .setTitle("Confirmar")
            .setMessage("Você realmente deseja zerar o contador?")

            .setPositiveButton("Sim") { _, _ ->
                contador = 0
                atualizarTela()
            }
            .setNegativeButton("Não", null)
            .show()
    }
    fun salvar(view: View) {
        val recup = getSharedPreferences("contador_recup", Context.MODE_PRIVATE)
        recup.edit().putInt("valor_contador", contador).apply()
    }
    private fun atualizarTela() {
        textResultado.text = contador.toString()
        btnDiminuir.isEnabled = contador > 0
    }

}