package com.example.truco

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.truco.databinding.ActivityHistoryBinding

class HistoryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nomeE1 = intent.getStringExtra("NOME_E1") ?: "Equipe 1"
        val nomeE2 = intent.getStringExtra("NOME_E2") ?: "Equipe 2"
        val vitE1 = intent.getIntExtra("VIT_E1", 0)
        val vitE2 = intent.getIntExtra("VIT_E2", 0)

        binding.tvHistorialE1.text = "$nomeE1: $vitE1 partida(s) ganha(s)"
        binding.tvHistorialE2.text = "$nomeE2: $vitE2 partida(s) ganha(s)"

        binding.btnVoltar.setOnClickListener {
            finish()
        }
    }
}