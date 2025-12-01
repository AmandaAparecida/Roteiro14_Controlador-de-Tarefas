package com.amanda.roteiro14

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class CadastroFragment : Fragment(R.layout.fragment_cadastro) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val edtDescricao = view.findViewById<EditText>(R.id.edtDescricao)
        val edtResponsavel = view.findViewById<EditText>(R.id.edtResponsavel)
        val seekStatus = view.findViewById<SeekBar>(R.id.seekStatus)
        val txtStatusPercentual = view.findViewById<TextView>(R.id.txtStatusPercentual)
        val btnSalvar = view.findViewById<Button>(R.id.btnSalvar)

        // Atualiza o texto conforme o SeekBar é movido
        seekStatus.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                txtStatusPercentual.text = "Status: $progress%"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnSalvar.setOnClickListener {

            // 1. CAPTURAR OS TEXTOS
            val descricao = edtDescricao.text.toString().trim()
            val responsavel = edtResponsavel.text.toString().trim()

            // 2. CONVERTER O STATUS PARA INTEIRO
            val status = seekStatus.progress

            // Validação
            if (descricao.isEmpty() || responsavel.isEmpty()) {
                Toast.makeText(requireContext(),
                    "Preencha todos os campos!",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            // 3. INSTANCIAR O HELPER DO BANCO
            val helper = TarefaHelper(requireContext())

            // 4. INSERIR NO BANCO
            val tarefa = Tarefa(
                descricao = descricao,
                responsavel = responsavel,
                status = status
            )

            helper.inserirTarefa(tarefa)

            // 5. LIMPAR CAMPOS
            edtDescricao.text.clear()
            edtResponsavel.text.clear()
            seekStatus.progress = 0
            txtStatusPercentual.text = "Status: 0%"

            // Mensagem de sucesso
            Toast.makeText(requireContext(),
                "Tarefa salva com sucesso!",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
