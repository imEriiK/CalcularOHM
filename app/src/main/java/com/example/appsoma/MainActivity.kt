package com.example.appsoma

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNum1 = findViewById<EditText>(R.id.edt_num1)
        val edtNum2 = findViewById<EditText>(R.id.edt_num2)
        val btnSomar = findViewById<Button>(R.id.btn_somar)
        val btnDividir = findViewById<Button>(R.id.btn_dividir)
        val btnSubtrair = findViewById<Button>(R.id.btn_subtrair)
        val btnMultiplicar = findViewById<Button>(R.id.btn_multiplicar)
        btnSomar.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val soma = num1+num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("A Soma é: $soma")
            val alert = builder.create()
            alert.show()
        }
        btnDividir.setOnClickListener {
            val num1 = edtNum1.text.toString().toIntOrNull() ?:0
            val num2 = edtNum2.text.toString().toIntOrNull() ?:0
            if (num2 == 0) {
                val builder = AlertDialog.Builder(this)
                builder.setTitle("Erro")
                builder.setMessage("Não é possível dividir por zero.")
                val alert = builder.create()
                alert.show()
            } else {
                val resultado = num1 / num2
                val builder = AlertDialog.Builder(this)
                builder.setTitle("Resultado")
                builder.setMessage("A Divisão é: $resultado")
                val alert = builder.create()
                alert.show()
            }
        }
        btnMultiplicar.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val soma = num1*num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("A Multiplicação é: $soma")
            val alert = builder.create()
            alert.show()
        }
        btnSubtrair.setOnClickListener {
            val num1 = edtNum1.text.toString().toInt()
            val num2 = edtNum2.text.toString().toInt()
            val soma = num1-num2
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Resultado")
            builder.setMessage("A Subtração é: $soma")
            val alert = builder.create()
            alert.show()
        }

    }
}