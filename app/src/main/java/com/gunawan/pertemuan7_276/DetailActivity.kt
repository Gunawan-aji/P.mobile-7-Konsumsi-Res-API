package com.gunawan.pertemuan7_276

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.title = "Book Detail"

        val book = intent.getSerializableExtra("EXTRA_BOOK") as Book?

        if (book != null) {
            val ivCover: ImageView = findViewById(R.id.iv_detail_cover)
            val tvTitle: TextView = findViewById(R.id.tv_detail_title)
            val tvAuthorDate: TextView = findViewById(R.id.tv_detail_author_date)
            val tvDescription: TextView = findViewById(R.id.tv_detail_description)
            val tvPages: TextView = findViewById(R.id.tv_detail_pages)

            tvTitle.text = book.title

            tvAuthorDate.text = "${book.title}\n${book.releaseDate}"
            tvDescription.text = book.description
            tvPages.text = "Pages: ${book.pages}"

            Glide.with(this)
                .load(book.coverUrl)
                .into(ivCover)
        }
    }
}