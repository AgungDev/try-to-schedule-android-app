package com.fun5i.trytoschedule.domain.repository

import androidx.lifecycle.LiveData
import com.fun5i.trytoschedule.domain.model.Todo

interface TodoRepository {
    fun getAllTodos(): LiveData<List<Todo>>
    fun insert(todo: Todo)
    fun update(todo: Todo)
    fun delete(todo: Todo)
}
