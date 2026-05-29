package com.fun5i.trytoschedule.domain.usecase

import androidx.lifecycle.LiveData
import com.fun5i.trytoschedule.domain.model.Todo
import com.fun5i.trytoschedule.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    fun execute(): LiveData<List<Todo>> {
        return repository.getAllTodos()
    }
}
