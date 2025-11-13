package com.example.responsi

object NoteRepository {

    private val notes = mutableListOf<Note>()

    init {
        notes.add(Note("Tugas Responsi", "Selesaikan project aplikasi catatan.", "Tinggi"))
        notes.add(Note("Belanja Bulanan", "Beli sabun, sikat gigi, dan mie instan.", "Sedang"))
        notes.add(Note("Baca Buku", "Lanjutkan membaca buku 'Atomic Habits'.", "Rendah"))
    }

    fun getNotes(): MutableList<Note> {
        return notes
    }

    fun addNote(note: Note) {
        notes.add(note)
    }
}
