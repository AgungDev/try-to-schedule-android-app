package com.fun5i.trytoschedule.presentation.todo

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.fun5i.trytoschedule.data.local.database.AppDatabase
import com.fun5i.trytoschedule.data.repository.TodoRepositoryImpl
import com.fun5i.trytoschedule.domain.model.Todo
import com.fun5i.trytoschedule.domain.usecase.*

class TodoViewModel(application: Application) : AndroidViewModel(application) {
    private val addTodoUseCase: AddTodoUseCase
    private val getTodosUseCase: GetTodosUseCase
    private val updateTodoUseCase: UpdateTodoUseCase
    private val deleteTodoUseCase: DeleteTodoUseCase
    val allTodos: LiveData<List<Todo>>

    init {
        val db = AppDatabase.getDatabase(application)
        val repository = TodoRepositoryImpl(db.todoDao())

        addTodoUseCase = AddTodoUseCase(repository)
        getTodosUseCase = GetTodosUseCase(repository)
        updateTodoUseCase = UpdateTodoUseCase(repository)
        deleteTodoUseCase = DeleteTodoUseCase(repository)

        allTodos = getTodosUseCase.execute()
    }

    fun insert(todo: Todo) {
        addTodoUseCase.execute(todo)
    }

    fun update(todo: Todo) {
        updateTodoUseCase.execute(todo)
    }

    fun delete(todo: Todo) {
        deleteTodoUseCase.execute(todo)
    }
}
