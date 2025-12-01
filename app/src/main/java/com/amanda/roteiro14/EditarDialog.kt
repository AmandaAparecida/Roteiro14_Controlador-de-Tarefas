package com.amanda.roteiro14

import android.app.AlertDialog
import android.app.Dialog
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.DialogFragment

class EditarDialog(private val tarefa: Tarefa) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val view = layoutInflater.inflate(R.layout.dialog_editar, null)

        // Preenche campos com dados da tarefa que foi clicada
        val edtDescricao = view.findViewById<EditText>(R.id.edtDescricao)
        val edtResponsavel = view.findViewById<EditText>(R.id.edtResponsavel)
        val edtPorcentagem = view.findViewById<EditText>(R.id.edtPorcentagem)

        edtDescricao.setText(tarefa.descricao)
        edtResponsavel.setText(tarefa.responsavel)
        edtPorcentagem.setText(tarefa.status.toString())

        builder.setView(view)
            .setTitle("Editar Tarefa")

            // Botão Positivo → Atualizar
            .setPositiveButton("Atualizar") { _, _ ->
                val helper = TarefaHelper(requireContext())

                // Cria NOVO objeto Tarefa mantendo o mesmo ID
                val tarefaAtualizada = Tarefa(
                    id = tarefa.id,
                    descricao = edtDescricao.text.toString(),
                    responsavel = edtResponsavel.text.toString(),
                    status = edtPorcentagem.text.toString().toInt()
                )

                helper.atualizarTarefa(tarefaAtualizada)

                Toast.makeText(context, "Tarefa atualizada!", Toast.LENGTH_SHORT).show()
            }

            // Botão Neutro ou Negativo → Excluir
            .setNeutralButton("Excluir") { _, _ ->
                val helper = TarefaHelper(requireContext())
                helper.deletarTarefa(tarefa.id)

                Toast.makeText(context, "Tarefa excluída!", Toast.LENGTH_SHORT).show()
            }

            .setNegativeButton("Cancelar", null)

        return builder.create()
    }
}
