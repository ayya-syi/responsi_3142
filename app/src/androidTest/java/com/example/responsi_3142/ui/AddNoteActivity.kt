package com.example.responsi_3142.ui

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.responsi_3142.R
import com.example.responsi_3142.data.Note
import com.example.responsi_3142.data.NoteRepository

class AddNoteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val rgPriority = findViewById<RadioGroup>(R.id.rgPriority)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()
            val priority = findViewById<RadioButton>(
                rgPriority.checkedRadioButtonId
            ).text.toString()

            NoteRepository.notes.add(Note(title, content, priority))
            finish() // kembali ke HomeFragment
        }
    }
}
