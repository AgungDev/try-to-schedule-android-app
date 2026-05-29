package com.fun5i.trytoschedule.domain.usecase

import com.fun5i.trytoschedule.domain.model.Todo
import com.fun5i.trytoschedule.domain.repository.TodoRepository

class AddTodoUseCase(private val repository: TodoRepository) {
    fun execute(todo: Todo) {
        repository.insert(todo)
    }
}
