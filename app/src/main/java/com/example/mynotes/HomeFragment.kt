package com.example.mynotes

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.responsi.Note
import com.example.responsi.NoteRepository
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var fab: FloatingActionButton
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        recyclerView = view.findViewById(R.id.recycler_view_notes)
        fab = view.findViewById(R.id.fab_add_note)

        setupRecyclerView()
        setupFab()

        return view
    }

    private fun setupRecyclerView() {
        noteAdapter = NoteAdapter(NoteRepository.getNotes())

        recyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = noteAdapter
        }

        noteAdapter.setOnItemClickCallback(object : NoteAdapter.OnItemClickCallback {
            override fun onItemClicked(data: Note) {
                val intent = Intent(activity, DetailActivity::class.java).apply {
                    putExtra(DetailActivity.EXTRA_TITLE, data.title)
                    putExtra(DetailActivity.EXTRA_CONTENT, data.content)
                    putExtra(DetailActivity.EXTRA_PRIORITY, data.priority)
                }
                startActivity(intent)
            }
        })
    }

    private fun setupFab() {
        fab.setOnClickListener {
            val intent = Intent(activity, AddNoteActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        if (::noteAdapter.isInitialized) {
            noteAdapter.listNotes = NoteRepository.getNotes()
            noteAdapter.notifyDataSetChanged()
        }
    }
}
