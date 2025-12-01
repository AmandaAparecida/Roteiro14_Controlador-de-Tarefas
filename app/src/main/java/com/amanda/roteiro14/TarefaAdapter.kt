package com.amanda.roteiro14

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.amanda.roteiro14.Tarefa

class TarefaAdapter(
    private val lista: List<Tarefa>,
    private val onTarefaClick: (Tarefa) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.VH>() {

    // --- 1. ViewHolder ---
    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtDescricao: TextView = itemView.findViewById(R.id.txtDescricao)
        val txtResponsavel: TextView = itemView.findViewById(R.id.txtResponsavel)
        val progressBar: ProgressBar = itemView.findViewById(R.id.progressBar)

        init {
            itemView.setOnClickListener {
                val pos = bindingAdapterPosition
                if (pos != RecyclerView.NO_POSITION) {
                    onTarefaClick(lista[pos])
                }
            }
        }
    }

    // --- 2. Inflar item_tarefa.xml ---
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarefa, parent, false)
        return VH(view)
    }

    // --- 3. Preencher os dados na tela ---
    override fun onBindViewHolder(holder: VH, position: Int) {
        val tarefa = lista[position]

        holder.txtDescricao.text = tarefa.descricao
        holder.txtResponsavel.text = "Responsável: ${tarefa.responsavel}"

        // Ajusta a ProgressBar com o valor vindo da Tarefa
        holder.progressBar.progress = tarefa.status
    }

    // --- 4. Quantos itens existem ---
    override fun getItemCount(): Int = lista.size
}
