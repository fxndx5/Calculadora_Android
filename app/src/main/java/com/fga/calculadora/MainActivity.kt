package com.fga.calculadora

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    private lateinit var etPantalla: EditText
    private var numeroActual = "0"
    private var operacionPendiente = false
    private var operador = ""
    private var primerNumero = 0.0
    private var segundoNumero = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etPantalla = findViewById(R.id.etPantalla)
        etPantalla.setText("0")
    }

    fun presionarNumero(view: View) {
        val boton = view as Button
        val numeroPresionado = boton.text.toString()

        if (etPantalla.text.toString() == "0" || operacionPendiente) {
            etPantalla.setText(numeroPresionado)
            operacionPendiente = false
        } else {
            etPantalla.append(numeroPresionado)
        }
    }

    fun presionarOperador(view: View) {
        val boton = view as Button
        operador = boton.text.toString()
        primerNumero = etPantalla.text.toString().toDouble()
        operacionPendiente = true
    }

    fun presionarIgual(view: View) {
        if (!operacionPendiente) return

        segundoNumero = etPantalla.text.toString().toDouble()
        var resultado = 0.0

        when (operador) {
            "+" -> resultado = primerNumero + segundoNumero
            "-" -> resultado = primerNumero - segundoNumero
            "×" -> resultado = primerNumero * segundoNumero
            "÷" -> {
                if (segundoNumero != 0.0) {
                    resultado = primerNumero / segundoNumero
                } else {
                    etPantalla.setText("Error")
                    return
                }
            }
        }

        etPantalla.setText(formatearResultado(resultado))
        operacionPendiente = false
    }

    fun presionarPunto(view: View) {
        val textoActual = etPantalla.text.toString()
        if (!textoActual.contains(".")) {
            etPantalla.append(".")
        }
    }

    fun presionarClear(view: View) {
        etPantalla.setText("0")
        numeroActual = "0"
        operacionPendiente = false
        operador = ""
        primerNumero = 0.0
        segundoNumero = 0.0
    }

    private fun formatearResultado(resultado: Double): String {
        return if (resultado % 1 == 0.0) {
            resultado.toInt().toString()
        } else {
            resultado.toString()
        }
    }


    fun presionarParentesis(view: View) {

    }
}