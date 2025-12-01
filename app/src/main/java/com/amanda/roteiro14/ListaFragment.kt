package com.amanda.roteiro14


import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class Listafragment : Fragment(R.layout.fragment_lista) {

    private lateinit var adapter: TarefaAdapter
    private lateinit var helper: TarefaHelper
    private var recyclerView: RecyclerView? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Recupera o RecyclerView somente uma vez
        recyclerView = view.findViewById(R.id.recyclerView)
        recyclerView?.layoutManager = LinearLayoutManager(requireContext())
    }

    override fun onResume() {
        super.onResume()

        // 1️⃣ Instancia o Helper
        helper = TarefaHelper(requireContext())

        // 2️⃣ Busca dados atualizados do banco
        val listaTarefas = helper.listarTarefa()

        // 3️⃣ Configura o Adapter com a lista atualizada
        adapter = TarefaAdapter(listaTarefas) { tarefaClicada ->
            abrirPopupEdicao(tarefaClicada)
        }

        // 4️⃣ Define o adapter no RecyclerView
        recyclerView?.adapter = adapter
    }

    // Função que abre o Dialog de edição
    private fun abrirPopupEdicao(tarefa: Tarefa) {
        EditarDialog(tarefa).show(parentFragmentManager, "editar_tarefa")
    }
}
