package com.example.calculadoraicms

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.calculadoraicms.R

class MainActivity : AppCompatActivity() {

    private lateinit var editEstado: EditText
    private lateinit var editValor: EditText
    private lateinit var textPorcentagem: TextView
    private lateinit var textValorTotal: TextView
    private lateinit var buttonCalcular: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editEstado      = findViewById(R.id.editEstado)
        editValor       = findViewById(R.id.editValor)
        textPorcentagem = findViewById(R.id.textPorcentagem)
        textValorTotal  = findViewById(R.id.textValorTotal)
        buttonCalcular  = findViewById(R.id.buttonCalcular)

        buttonCalcular.setOnClickListener {
            calcularICMS()
        }
    }

    private fun calcularICMS() {
        val estado = editEstado.text.toString().trim().uppercase()
        val valor = editValor.text.toString().toFloatOrNull()

        if (estado.isEmpty()) {
            textPorcentagem.text = "Preencha o estado!"
            textPorcentagem.setTextColor(Color.YELLOW)
            textValorTotal.text = ""
            return
        }

        if (valor == null) {
            textPorcentagem.text = "Digite um valor válido!"
            textPorcentagem.setTextColor(Color.YELLOW)
            textValorTotal.text = ""
            return
        }

        val porcentagem: Float = when (estado) {
            "SC" -> 0.17f
            "ES" -> 0.17f
            "MS" -> 0.17f
            "RS" -> 0.17f
            "GO" -> 0.175f
            "SP" -> 0.18f
            "PR" -> 0.18f
            else -> -1f
        }

        if (porcentagem == -1f) {
            textPorcentagem.text = "Estado inválido!"
            textPorcentagem.setTextColor(Color.RED)
            textValorTotal.text = "Verifique a sigla digitada"
            return
        }

        val valorTotal = valor + (valor * porcentagem)
        val porcentagemEmTexto = "${(porcentagem * 100).toInt()}%"
        textPorcentagem.text = porcentagemEmTexto

        val valorFormatado = "R$ ${"%.2f".format(valorTotal).replace(".", ",")}"
        textValorTotal.text = valorFormatado

        if (porcentagem <= 0.17f) {
            textValorTotal.setTextColor(Color.GREEN)
            textPorcentagem.setTextColor(Color.GREEN)
        } else {
            textValorTotal.setTextColor(Color.RED)
            textPorcentagem.setTextColor(Color.RED)
        }
    }
}