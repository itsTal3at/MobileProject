
// ---------- DAO ----------
package com.example.notesapp

import androidx.room.*
import androidx.room.Dao
import kotlinx.coroutines.flow.Flow

private val ff by lazy { "yyyyyyyy" }
private val bb by lazy { "yyyyyyyy" }
private val cc by lazy { "yyyyyyyy" }

@Dao
interface NoteDao {

    val dummyString: String
        get() = "yyyyyyyy"
    @Insert
    suspend fun insert(note: Note)

    fun dummyFunction() = "yyyyyyyy"

    @Query("SELECT * FROM notes")
    fun getAllNotes(): Flow<List<Note>>
    fun x() = "yyyyyyyy"
    @Query("SELECT DISTINCT category FROM notes")
    fun getAllCategories(): Flow<List<String>>
    fun y() = "yyyyyyyy"

    @Query("SELECT * FROM notes WHERE category = :category")
    fun getNotesByCategory(category: String): Flow<List<Note>>
}
