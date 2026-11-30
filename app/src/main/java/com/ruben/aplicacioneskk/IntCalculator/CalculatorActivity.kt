package com.ruben.aplicacioneskk.IntCalculator

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ruben.aplicacioneskk.R
import com.ruben.aplicacioneskk.databinding.ActivityCalculatorBinding

class CalculatorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCalculatorBinding
    private lateinit var buttons: List<TextView>

    private var step = 1
    private var n1 = 0
    private var n2 = 0
    private var op = "+"
    private var texto = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initUI()
    }

    private fun initUI() {
        buttons = listOf(
            binding.btn0,
            binding.btn1,
            binding.btn2,
            binding.btn3,
            binding.btn4,
            binding.btn5,
            binding.btn6,
            binding.btn7,
            binding.btn8,
            binding.btn9,
            binding.btnAdd,
            binding.btnSubstract,
            binding.btnMultiply,
            binding.btnDivide,
            binding.btnRest,
            binding.btnEqual
        )
        for (view in buttons) {
            view.setOnClickListener { operate(view.text.toString()) }
        }
    }

    private fun operate(text: String) {
        if (step == 1) {
            when (text) {
                in "0".."9" -> {
                    texto = ""
                    texto += text
                    n1 = text.toInt()
                    step++
                    binding.tvMessage.text = "Elige una operación"
                }
                else -> {
                    binding.tvMessage.text = "Elige un número, ¡zoquete!"
                }
            }
        } else if (step == 2) {
            when (text) {
                in "0".."9", "=" -> {
                    binding.tvMessage.text = "Elige una operación, ¡zoquete!"
                }
                else -> {
                    texto += " $text"
                    op = text
                    step++
                    binding.tvMessage.text = "Elige una operación"
                }
            }
        } else if (step == 3) {
            when (text) {
                in "0".."9" -> {
                    if((op=="/" || op=="%") && text == "0") {
                        binding.tvMessage.text = "No puedes dividir por 0, ¿te sacaste la primaria?"
                    } else {
                        texto += " $text"
                        n2 = text.toInt()
                        step++
                        binding.tvMessage.text = "Dale al igual"
                    }
                }
                else -> {
                    binding.tvMessage.text = "Pero a ver, ¿qué pretendes que calcule?"
                }
            }
        } else if (step == 4) {
            when (text) {
                in "0".."9" -> {
                    binding.tvMessage.text = "Que le des al igual, inútil. ¿Te lo dibujo? IGUAL -> ="
                }
                "=" -> {
                    calculate(op)
                }
                else -> {
                    binding.tvMessage.text = "Solo puedo hacer una operación, soy así de limitadita :("
                }
            }
        }
        binding.tvScreen.text = texto
    }

    private fun calculate(operador: String) {
        val res: Int
        when(operador) {
            "+" -> {
                res = n1+n2
                texto += " = $res"
            }
            "-" -> {
                res = n1-n2
                texto += " = $res"
            }
            "x" -> {
                res = n1*n2
                texto += " = $res"
            }
            "/" -> {
                res = n1/n2
                texto += " = $res"
            }
            "%" -> {
                res = n1%n2
                texto += " = $res"
            }
        }
        binding.tvScreen.text = texto
        binding.tvMessage.text = "Elige un número"
        step = 1
        n1 = 0
        n2 = 0
        op = ""
    }
}