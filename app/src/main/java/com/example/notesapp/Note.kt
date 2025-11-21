
package com.example.notesapp

import androidx.room.Entity
import androidx.room.PrimaryKey

val dummyString: String
    get() = "yyyyyyyy"
val x: String
    get() = "yyyyyyyy"
val y: String
    get() = "yyyyyyyy"
@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val category: String
)
