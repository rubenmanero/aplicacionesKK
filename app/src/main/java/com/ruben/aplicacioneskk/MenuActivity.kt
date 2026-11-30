package com.ruben.aplicacioneskk

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.ruben.aplicacioneskk.BoardgamesApp.BoardgamesActivity
import com.ruben.aplicacioneskk.Calcutreladora.CalcutreladoraActivity
import com.ruben.aplicacioneskk.DotHunter.DotHunterActivity
import com.ruben.aplicacioneskk.HelloApp.MainActivity
import com.ruben.aplicacioneskk.ImcApp.ImcActivity
import com.ruben.aplicacioneskk.IntCalculator.CalculatorActivity
import com.ruben.aplicacioneskk.Memory.MemoryActivity
import com.ruben.aplicacioneskk.MessageApp.MessageActivity
import com.ruben.aplicacioneskk.ReviewApp.ReviewActivity
import com.ruben.aplicacioneskk.SuperheroApp.SuperheroListActivity
import com.ruben.aplicacioneskk.TicTacToe.TicTacToeActivity
import kotlin.jvm.java

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        var btnHelloApp = findViewById<Button>(R.id.btnHelloApp)
        btnHelloApp.setOnClickListener { navigateToHelloApp() }

        var btnMessageApp = findViewById<Button>(R.id.btnMessageApp)
        btnMessageApp.setOnClickListener { navigateToMessageApp() }

        var btnImcApp = findViewById<Button>(R.id.btnImcApp)
        btnImcApp.setOnClickListener { navigateToImcApp() }

        var btnBoardgamesApp = findViewById<Button>(R.id.btnBoardgamesApp)
        btnBoardgamesApp.setOnClickListener { navigateToBoardgamesApp() }

        var btnSuperheroApp = findViewById<Button>(R.id.btnSuperheroApp)
        btnSuperheroApp.setOnClickListener { navigateToSuperheroApp() }

        var btnReviewApp = findViewById<Button>(R.id.btnRepaso)
        btnReviewApp.setOnClickListener { navigateToReviewApp() }

        var btnCalcutreladora = findViewById<Button>(R.id.btnCalcutreladora)
        btnCalcutreladora.setOnClickListener { navigateToCalcutreladora() }

        var btnDotHunter = findViewById<Button>(R.id.btnDotHunter)
        btnDotHunter.setOnClickListener { navigateToDotHunter() }

        var btnMemory = findViewById<Button>(R.id.btnMemory)
        btnMemory.setOnClickListener { navigateToMemory() }

        var btnTicTacToe = findViewById<Button>(R.id.btnTicTacToe)
        btnTicTacToe.setOnClickListener { navigateToTicTacToe() }

        var btnIntCalculator = findViewById<Button>(R.id.btnIntCalculator)
        btnIntCalculator.setOnClickListener { navigateToIntCalculator() }
    }

    private fun navigateToHelloApp() {
        var intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToMessageApp() {
        var intent = Intent(this, MessageActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToImcApp() {
        var intent = Intent(this, ImcActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToBoardgamesApp() {
        var intent = Intent(this, BoardgamesActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToSuperheroApp() {
        var intent = Intent(this, SuperheroListActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToReviewApp() {
        var intent = Intent(this, ReviewActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToCalcutreladora() {
        var intent = Intent(this, CalcutreladoraActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToDotHunter() {
        var intent = Intent(this, DotHunterActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToMemory() {
        var intent = Intent(this, MemoryActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToTicTacToe() {
        var intent = Intent(this, TicTacToeActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToIntCalculator() {
        var intent = Intent(this, CalculatorActivity::class.java)
        startActivity(intent)
    }
}