package com.fun5i.trytoschedule.domain.usecase

import com.fun5i.trytoschedule.domain.model.Todo
import com.fun5i.trytoschedule.domain.repository.TodoRepository

class UpdateTodoUseCase(private val repository: TodoRepository) {
    fun execute(todo: Todo) {
        repository.update(todo)
    }
}
