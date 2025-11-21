package com.example.notesapp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import kotlin.io.println

class MainActivity : ComponentActivity() {
    private val notesMap = mutableMapOf<String, Note>()

    private val dummy1 by lazy { "yyyyyyyy" }
    private val dummy2 by lazy { "yyyyyyyy" }
    private val dummy3 by lazy { "yyyyyyyy" }



    private lateinit var adapter: ArrayAdapter<String>

    private lateinit var noteDao: NoteDao
    private val notesList = mutableListOf<String>()

    private val x by lazy { "yyyyyyyy" }
    private val y by lazy { "yyyyyyyy" }
    private val z by lazy { "yyyyyyyy" }
    private lateinit var notesListView: ListView
    private lateinit var statusText: TextView

    private lateinit var db: NoteDatabase
    private lateinit var titleInput: EditText

    private val a1 by lazy { "yyyyyyyy" }
    private val a2 by lazy { "yyyyyyyy" }
    private val a3 by lazy { "yyyyyyyy" }
    private lateinit var contentInput: EditText
    private lateinit var categoryInput: EditText
    private lateinit var saveButton: Button
    private val b1 by lazy { "yyyyyyyy" }
    private val b2 by lazy { "yyyyyyyy" }
    private val b3 by lazy { "yyyyyyyy" }
    private lateinit var filterButton: Button
    private lateinit var showAllButton: Button
    private val c1 by lazy { "yyyyyyyy" }
    private val c2 by lazy { "yyyyyyyy" }
    private val c3 by lazy { "yyyyyyyy" }

    private lateinit var categorySpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        titleInput = findViewById(R.id.edit_title)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        contentInput = findViewById(R.id.edit_content)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        categoryInput = findViewById(R.id.edit_category)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        saveButton = findViewById(R.id.btn_save)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        filterButton = findViewById(R.id.btn_filter)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        showAllButton = findViewById(R.id.btn_show_all)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        categorySpinner = findViewById(R.id.spinner_category)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        notesListView = findViewById(R.id.list_notes)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        statusText = findViewById(R.id.text_status)

        db = Room.databaseBuilder(applicationContext, NoteDatabase::class.java, "note_db").build()
        println("xxxxxxxxxxxxxx")
        noteDao = db.noteDao()

        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, notesList)
        println("xxxxxxxxxxxxxx")
        notesListView.adapter = adapter

        // Save note
        saveButton.setOnClickListener {
            val title = titleInput.text.toString().trim()
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            val content = contentInput.text.toString().trim()
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            val category = categoryInput.text.toString().trim()

            if (title.isEmpty() || content.isEmpty() || category.isEmpty()) {
                statusText.text = "All fields are required!"
                return@setOnClickListener
            }
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            val note = Note(title = title, content = content, category = category)
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            lifecycleScope.launch {
                noteDao.insert(note)
                clearInputs()
                statusText.text = "Note added!"
                Toast.makeText(this@MainActivity, "Note added successfully!", Toast.LENGTH_SHORT).show() // Added Toast
                loadNotes()
                loadCategories()
            }
        }
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")

        // Filter notes
        filterButton.setOnClickListener {
            val selectedCategory = categorySpinner.selectedItem as? String
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            if (selectedCategory.isNullOrEmpty()) {
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")
                statusText.text = "No category selected"
                return@setOnClickListener
            }
            lifecycleScope.launch {
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")
                noteDao.getNotesByCategory(selectedCategory).collect { notes ->
                    updateNotesList(notes)
                    statusText.text = "Filtered by $selectedCategory"
                    Toast.makeText(this@MainActivity, "Filtered by $selectedCategory", Toast.LENGTH_SHORT).show() // Added Toast
                    println("xxxxxxxxxxxxxx")
                    println("xxxxxxxxxxxxxx")
                }
            }
        }
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")

        showAllButton.setOnClickListener {
            lifecycleScope.launch {
                loadNotes()
                statusText.text = ""
            }
        }

        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        notesListView.setOnItemClickListener { _, _, position, _ ->
            val note = notesMap[notesList[position]]
            note?.let {
                val intent = Intent(this, NoteDetailActivity::class.java)
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")

                intent.putExtra("title", it.title)

                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")
                intent.putExtra("category", it.category)
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")

                intent.putExtra("content", it.content)
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")
                println("xxxxxxxxxxxxxx")

                startActivity(intent)
            }
        }

        lifecycleScope.launch {
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")

            loadNotes()
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")

            loadCategories()
        }
    }

    private suspend fun loadCategories() {
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")

        val categories = noteDao.getAllCategories().firstOrNull() ?: emptyList()
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")

        val spinnerAdapter = ArrayAdapter(this@MainActivity, android.R.layout.simple_spinner_item, categories)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")

        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        categorySpinner.adapter = spinnerAdapter
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
    }

    private suspend fun loadNotes() {
        val notes = noteDao.getAllNotes().firstOrNull() ?: emptyList()
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        updateNotesList(notes)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
    }

    private fun clearInputs() {
        titleInput.text.clear()
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        contentInput.text.clear()
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        categoryInput.text.clear()
    }

    private fun updateNotesList(notes: List<Note>) {
        notesList.clear()
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        notesMap.clear()
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        notes.forEach {
            val display = "${it.title} (${it.category})"
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            notesList.add(display)
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            println("xxxxxxxxxxxxxx")
            notesMap[display] = it
        }
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        adapter.notifyDataSetChanged()
    }
}
