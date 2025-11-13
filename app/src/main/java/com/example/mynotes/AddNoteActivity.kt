package com.example.mynotes

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.responsi.Note
import com.example.responsi.NoteRepository


class AddNoteActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val etTitle: EditText = findViewById(R.id.et_title)
        val etContent: EditText = findViewById(R.id.et_content)
        val rgPriority: RadioGroup = findViewById(R.id.rg_priority)
        val btnSave: Button = findViewById(R.id.btn_save)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Judul dan Isi Catatan tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedPriorityId = rgPriority.checkedRadioButtonId
            val priority = when (selectedPriorityId) {
                R.id.rb_penting -> "Penting"
                R.id.rb_normal -> "Normal"
                R.id.rb_rendah -> "Rendah"
                else -> "Normal"
            }

            val newNote = Note(title, content, priority)

            NoteRepository.addNote(newNote)

            Toast.makeText(this, "Catatan berhasil disimpan!", Toast.LENGTH_SHORT).show()

            finish()
        }
    }
}
