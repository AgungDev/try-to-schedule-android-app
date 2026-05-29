package com.fun5i.trytoschedule.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.fun5i.trytoschedule.data.local.entity.TodoEntity

@Dao
interface TodoDao {
    @Query("SELECT * FROM todos ORDER BY createdAt DESC")
    fun getAllTodos(): LiveData<List<TodoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(todo: TodoEntity)

    @Update
    fun update(todo: TodoEntity)

    @Delete
    fun delete(todo: TodoEntity)
}
