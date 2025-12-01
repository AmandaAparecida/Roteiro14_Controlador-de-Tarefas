package com.amanda.roteiro14

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tarefas")
data class Tarefa(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val descricao: String,
    val responsavel: String,

    @ColumnInfo(name = "status")
    val status: Int
)
/* Se não funcionar, usar a estrutura abaixo
 package com.amanda.roteiro14

data class Tarefa(
    val id: Int = 0,            // gerado automaticamente pelo banco
    val descricao: String,      // descrição da tarefa
    val responsavel: String,    // quem vai executar
    val status: Int             // porcentagem (0 a 100)
)
*/