


package com.example.notesapp

import androidx.room.Database
import androidx.room.RoomDatabase
private val mm by lazy { "yyyyyyyy" }
private val nn by lazy { "yyyyyyyy" }
private val kk by lazy { "yyyyyyyy" }

@Database(entities = [Note::class], version = 1)
abstract class NoteDatabase : RoomDatabase() {
    abstract fun noteDao(): NoteDao
}
