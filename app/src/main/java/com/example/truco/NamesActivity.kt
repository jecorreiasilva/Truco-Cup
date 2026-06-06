package com.example.truco

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.truco.databinding.ActivityNamesBinding

class NamesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNamesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNamesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Preenche com os nomes atuais vindos da MainActivity
        binding.etNomeE1.setText(intent.getStringExtra("CURRENT_E1"))
        binding.etNomeE2.setText(intent.getStringExtra("CURRENT_E2"))

        binding.btnConfirmarNomes.setOnClickListener {
            val novoNomeE1 = binding.etNomeE1.text.toString().ifBlank { "Equipe 1" }
            val novoNomeE2 = binding.etNomeE2.text.toString().ifBlank { "Equipe 2" }

            val resultIntent = Intent().apply {
                putExtra("NOME_E1", novoNomeE1)
                putExtra("NOME_E2", novoNomeE2)
            }
            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}