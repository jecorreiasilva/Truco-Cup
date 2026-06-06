package com.example.truco

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.truco.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // Variáveis em memória para o estado do jogo
    private var scoreEquipe1 = 0
    private var scoreEquipe2 = 0
    private var vitoriasEquipe1 = 0
    private var vitoriasEquipe2 = 0
    private var nomeEquipe1 = "Equipe 1"
    private var nomeEquipe2 = "Equipe 2"

    // Captura o retorno da tela de alteração de nomes
    private val changeNamesLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            nomeEquipe1 = data?.getStringExtra("NOME_E1") ?: "Equipe 1"
            nomeEquipe2 = data?.getStringExtra("NOME_E2") ?: "Equipe 2"
            updateUI()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        updateUI()
        setupScoreButtons()

        // Botão Informar Nomes
        binding.btnChangeNames.setOnClickListener {
            val intent = Intent(this, NamesActivity::class.java).apply {
                putExtra("CURRENT_E1", nomeEquipe1)
                putExtra("CURRENT_E2", nomeEquipe2)
            }
            changeNamesLauncher.launch(intent)
        }

        // Botão Histórico
        binding.btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java).apply {
                putExtra("NOME_E1", nomeEquipe1)
                putExtra("NOME_E2", nomeEquipe2)
                putExtra("VIT_E1", vitoriasEquipe1)
                putExtra("VIT_E2", vitoriasEquipe2)
            }
            startActivity(intent)
        }

        // Botão Zerar Histórico/Tudo
        binding.btnResetAll.setOnClickListener {
            zerarTudo()
        }
    }

    // Lógica de acréscimo de pontos
    private fun setupScoreButtons() {
        // Equipe 1
        binding.btnE11.setOnClickListener { adicionarPontos(1, 1) }
        binding.btnE13.setOnClickListener { adicionarPontos(1, 3) }
        binding.btnE16.setOnClickListener { adicionarPontos(1, 6) }
        binding.btnE19.setOnClickListener { adicionarPontos(1, 9) }
        binding.btnE112.setOnClickListener { adicionarPontos(1, 12) }

        // Equipe 2
        binding.btnE21.setOnClickListener { adicionarPontos(2, 1) }
        binding.btnE23.setOnClickListener { adicionarPontos(2, 3) }
        binding.btnE26.setOnClickListener { adicionarPontos(2, 6) }
        binding.btnE29.setOnClickListener { adicionarPontos(2, 9) }
        binding.btnE212.setOnClickListener { adicionarPontos(2, 12) }
    }

    private fun adicionarPontos(equipe: Int, pontos: Int) {
        if (equipe == 1) {
            scoreEquipe1 += pontos
            if (scoreEquipe1 >= 12) {
                vitoriasEquipe1++
                mostrarDialogVitoria(nomeEquipe1)
            }
        } else {
            scoreEquipe2 += pontos
            if (scoreEquipe2 >= 12) {
                vitoriasEquipe2++
                mostrarDialogVitoria(nomeEquipe2)
            }
        }
        updateUI()
    }

    // Mensagem informativa via AlertDialog
    private fun mostrarDialogVitoria(nomeGanhador: String) {
        AlertDialog.Builder(this)
            .setTitle("Fim da Partida!")
            .setMessage("A equipe $nomeGanhador venceu esta partida!")
            .setPositiveButton("Ok") { dialog, _ ->
                zerarPlacarRodada()
                dialog.dismiss()
            }
            .setCancelable(false)
            .show()
    }

    private fun zerarPlacarRodada() {
        scoreEquipe1 = 0
        scoreEquipe2 = 0
        updateUI()
    }

    // Zerar dados estruturais
    private fun zerarTudo() {
        scoreEquipe1 = 0
        scoreEquipe2 = 0
        vitoriasEquipe1 = 0
        vitoriasEquipe2 = 0
        nomeEquipe1 = "Equipe 1"
        nomeEquipe2 = "Equipe 2"
        updateUI()

        Toast.makeText(this, "Placar, histórico e nomes reiniciados!", Toast.LENGTH_SHORT).show()
    }

    private fun updateUI() {
        binding.tvNameEquipe1.text = nomeEquipe1
        binding.tvNameEquipe2.text = nomeEquipe2
        binding.tvScoreEquipe1.text = scoreEquipe1.toString()
        binding.tvScoreEquipe2.text = scoreEquipe2.toString()
    }
}