package com.fun5i.trytoschedule.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.map
import com.fun5i.trytoschedule.core.utils.Logger
import com.fun5i.trytoschedule.data.local.dao.TodoDao
import com.fun5i.trytoschedule.data.local.entity.TodoEntity
import com.fun5i.trytoschedule.domain.model.Todo
import com.fun5i.trytoschedule.domain.repository.TodoRepository
import java.util.concurrent.Executors

class TodoRepositoryImpl(private val todoDao: TodoDao) : TodoRepository {
    private val executorService = Executors.newFixedThreadPool(4)

    override fun getAllTodos(): LiveData<List<Todo>> {
        return todoDao.getAllTodos().map { entities ->
            entities.map { it.toTodo() }
        }
    }

    override fun insert(todo: Todo) {
        executorService.execute {
            Logger.d("Inserting todo: ${todo.title}")
            todoDao.insert(TodoEntity.fromTodo(todo))
        }
    }

    override fun update(todo: Todo) {
        executorService.execute {
            Logger.d("Updating todo: ${todo.title}")
            todoDao.update(TodoEntity.fromTodo(todo))
        }
    }

    override fun delete(todo: Todo) {
        executorService.execute {
            Logger.d("Deleting todo: ${todo.title}")
            todoDao.delete(TodoEntity.fromTodo(todo))
        }
    }
}
