package com.amanda.roteiro14

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper


class TarefaHelper(context: Context) :
        SQLiteOpenHelper(context, "biblioteca.db", null, 1) {
    // Constantes para facilitar manutenção
    companion object {
        const val TABLE_TAREFA = "tarefa"
        const val COL_ID = "id"
        const val COL_DESCRICAO = "descricao"
        const val COL_RESPONSAVEL = "responsavel"
        const val COL_STATUS = "status"
    }

// ... Métodos onCreate e onUpgrade virão a seguir

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
        CREATE TABLE $TABLE_TAREFA (
        $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
        $COL_DESCRICAO TEXT,
        $COL_RESPONSAVEL TEXT,
        $COL_STATUS INTEGER
      )
       """
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVer: Int, newVer: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_TAREFA")
        onCreate(db)
    }

    fun inserirTarefa(tarefa: Tarefa): Long {
        val db = this.writableDatabase
        val contentValues = ContentValues()

        contentValues.put(COL_DESCRICAO, tarefa.descricao)
        contentValues.put(COL_RESPONSAVEL, tarefa.responsavel)
        contentValues.put(COL_STATUS, tarefa.status)
        /* *O método insert retorna o ID da linha criada **/
        val result = db.insert(TABLE_TAREFA, null, contentValues)
        db.close()
        return result
    }

    fun listarTarefa(): ArrayList<Tarefa> {
        val lista = ArrayList<Tarefa>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_TAREFA", null)
        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID))
                val descricao = cursor.getString(cursor.getColumnIndexOrThrow(COL_DESCRICAO))
                val responsavel = cursor.getString(cursor.getColumnIndexOrThrow(COL_RESPONSAVEL))
                val status = cursor.getInt(cursor.getColumnIndexOrThrow(COL_STATUS))

                lista.add(Tarefa(id, descricao, responsavel, status))
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }

    fun atualizarTarefa(tarefa: Tarefa): Int {
        val db = this.writableDatabase
        val contentValues = ContentValues()

        contentValues.put(COL_DESCRICAO, tarefa.descricao)
        contentValues.put(COL_RESPONSAVEL, tarefa.responsavel)
        contentValues.put(COL_STATUS, tarefa.status)
   // Atualiza ONDE (WHERE) o ID for igual ao ID do objeto
        val sucesso = db.update(
            TABLE_TAREFA, contentValues,
            "$COL_ID = ?",
            arrayOf(tarefa.id.toString())
        )

        db.close()
        return sucesso
    }

    fun deletarTarefa(id: Int): Int {
        val db = this.writableDatabase

        // Deleta ONDE (WHERE) o ID for igual ao parâmetro passado
        val sucesso = db.delete(
            TABLE_TAREFA,
            "$COL_ID = ?",
            arrayOf(id.toString())
        )

        db.close()
        return sucesso
    }

    }
