package com.fun5i.trytoschedule.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.fun5i.trytoschedule.domain.model.Todo

@Entity(tableName = "todos")
data class TodoEntity(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    val title: String,
    val description: String?,
    val isCompleted: Boolean,
    val createdAt: Long
) {
    fun toTodo(): Todo {
        return Todo(id, title, description, isCompleted, createdAt)
    }

    companion object {
        fun fromTodo(todo: Todo): TodoEntity {
            return TodoEntity(
                id = todo.id,
                title = todo.title,
                description = todo.description,
                isCompleted = todo.isCompleted,
                createdAt = todo.createdAt
            )
        }
    }
}
