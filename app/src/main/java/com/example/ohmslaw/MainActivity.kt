package com.example.ohmslaw

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val etn_tensao = findViewById<EditText>(R.id.etn_tensao)
        val etn_corrente = findViewById<EditText>(R.id.etn_corrente)
        val etn_resistencia = findViewById<EditText>(R.id.etn_resistencia)
        val btn_calc = findViewById<Button>(R.id.btn_calc)
        val tv_resultado = findViewById<TextView>(R.id.textView_result)

        btn_calc.setOnClickListener {
            // Get text from EditTexts
            val tensaoStr = etn_tensao.text.toString()
            val correnteStr = etn_corrente.text.toString()
            val resistenciaStr = etn_resistencia.text.toString()

            // Count how many fields are empty
            var emptyFieldCount = 0
            if (tensaoStr.isBlank()) emptyFieldCount++
            if (correnteStr.isBlank()) emptyFieldCount++
            if (resistenciaStr.isBlank()) emptyFieldCount++

            if (emptyFieldCount > 1) {
                tv_resultado.text = "Erro: Preencha pelo menos dois campos."
                Toast.makeText(this, "Preencha pelo menos dois campos para calcular o terceiro.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (emptyFieldCount == 0) {
                tv_resultado.text = "Aviso: Todos os campos estão preenchidos. Apague um para calcular."
                Toast.makeText(this, "Todos os campos estão preenchidos. Apague um para recalcular.", Toast.LENGTH_LONG).show()

                return@setOnClickListener
            }


            try {
                var tensao: Double? = tensaoStr.toDoubleOrNull()
                var corrente: Double? = correnteStr.toDoubleOrNull()
                var resistencia: Double? = resistenciaStr.toDoubleOrNull()
                var resultadoCalculado = ""

                when {

                    tensaoStr.isBlank() -> {
                        if (corrente != null && resistencia != null) {
                            tensao = corrente * resistencia
                            resultadoCalculado = "Tensão (U): ${"%.2f".format(tensao)}"
                            etn_tensao.setText("%.2f".format(tensao))
                        } else {
                            tv_resultado.text = "Erro: Valores inválidos para corrente ou resistência."
                            return@setOnClickListener
                        }
                    }


                    correnteStr.isBlank() -> {
                        if (tensao != null && resistencia != null) {
                            if (resistencia == 0.0) {
                                tv_resultado.text = "Erro: Resistência não pode ser zero para calcular corrente."
                                return@setOnClickListener
                            }
                            corrente = tensao / resistencia
                            resultadoCalculado = "Corrente (I): ${"%.2f".format(corrente)}"
                            etn_corrente.setText("%.2f".format(corrente))
                        } else {
                            tv_resultado.text = "Erro: Valores inválidos para tensão ou resistência."
                            return@setOnClickListener
                        }
                    }


                    resistenciaStr.isBlank() -> {
                        if (tensao != null && corrente != null) {
                            if (corrente == 0.0) {
                                tv_resultado.text = "Erro: Corrente não pode ser zero para calcular resistência."
                                return@setOnClickListener
                            }
                            resistencia = tensao / corrente
                            resultadoCalculado = "Resistência (R): ${"%.2f".format(resistencia)}"
                            etn_resistencia.setText("%.2f".format(resistencia))
                        } else {
                            tv_resultado.text = "Erro: Valores inválidos para tensão ou corrente."
                            return@setOnClickListener
                        }
                    }
                     else -> {
                        tv_resultado.text = "Erro: Apague um campo para calcular."
                     }
                }

                if (resultadoCalculado.isNotEmpty()) {
                    tv_resultado.text = "Resultado:\n$resultadoCalculado"
                }
 
            } catch (e: NumberFormatException) {
                tv_resultado.text = "Erro: Insira valores numéricos válidos."
                Toast.makeText(this, "Por favor, insira números válidos nos campos.", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                tv_resultado.text = "Erro: Ocorreu um erro inesperado."
                Toast.makeText(this, "Ocorreu um erro: ${e.localizedMessage}", Toast.LENGTH_LONG).show()
                e.printStackTrace() // For debugging
            }
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}