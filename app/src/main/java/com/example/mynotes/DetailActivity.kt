package com.example.mynotes

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    companion object {        const val EXTRA_TITLE = "extra_title"
        const val EXTRA_CONTENT = "extra_content"
        const val EXTRA_PRIORITY = "extra_priority"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvTitle: TextView = findViewById(R.id.tv_detail_title)
        val tvContent: TextView = findViewById(R.id.tv_detail_content)
        val tvPriority: TextView = findViewById(R.id.tv_detail_priority)

        val title = intent.getStringExtra(EXTRA_TITLE)
        val content = intent.getStringExtra(EXTRA_CONTENT)
        val priority = intent.getStringExtra(EXTRA_PRIORITY)

        tvTitle.text = title
        tvContent.text = content
        tvPriority.text = "Prioritas: $priority"
    }
}
