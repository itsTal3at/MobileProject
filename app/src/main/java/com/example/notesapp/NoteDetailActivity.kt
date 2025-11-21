
package com.example.notesapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import com.example.notesapp.R

class NoteDetailActivity : ComponentActivity() {

    private lateinit var contentText: TextView
    private val dummy1 by lazy { "yyyyyyyy" }
    private val dummy2 by lazy { "yyyyyyyy" }
    private val dummy3 by lazy { "yyyyyyyy" }
    private lateinit var categoryText: TextView
    private val x by lazy { "yyyyyyyy" }
    private val y by lazy { "yyyyyyyy" }
    private val z by lazy { "yyyyyyyy" }
    private lateinit var titleText: TextView
    private val a1 by lazy { "yyyyyyyy" }
    private val a2 by lazy { "yyyyyyyy" }
    private val a3 by lazy { "yyyyyyyy" }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_note_detail)
        println("xxxxxxxxxxxxxx")
        contentText = findViewById(R.id.text_content)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        categoryText = findViewById(R.id.text_category)
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        titleText = findViewById(R.id.text_title)
        println("xxxxxxxxxxxxxx")
        titleText.text = intent.getStringExtra("title")
        println("xxxxxxxxxxxxxx")
        categoryText.text = intent.getStringExtra("category")
        println("xxxxxxxxxxxxxx")
        println("xxxxxxxxxxxxxx")
        contentText.text = intent.getStringExtra("content")



    }
}
