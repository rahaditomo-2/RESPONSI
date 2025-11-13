package com.example.mynotes // DIUBAH: Menyesuaikan dengan package proyek Anda

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.responsi.Note

class NoteAdapter(var listNotes: MutableList<Note>) : RecyclerView.Adapter<NoteAdapter.ListViewHolder>() {

    private lateinit var onItemClickCallback: OnItemClickCallback

    fun setOnItemClickCallback(onItemClickCallback: OnItemClickCallback) {
        this.onItemClickCallback = onItemClickCallback
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_row_note, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val note = listNotes[position]
        holder.tvTitle.text = note.title
        holder.tvContent.text = note.content

        holder.itemView.setOnClickListener {
            if (::onItemClickCallback.isInitialized) {
                onItemClickCallback.onItemClicked(listNotes[holder.adapterPosition])
            }
        }
    }

    override fun getItemCount(): Int = listNotes.size

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tv_item_title)
        val tvContent: TextView = itemView.findViewById(R.id.tv_item_content)
    }

    interface OnItemClickCallback {
        fun onItemClicked(data: Note)
    }
}
