package com.gunawan.pertemuan7_276

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import kotlin.jvm.java

class MainActivity : AppCompatActivity(), BookAdapter.OnItemClickListener {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = "Harry Potter Books (276)"

        recyclerView = findViewById(R.id.rv_books)
        recyclerView.layoutManager = LinearLayoutManager(this)

        fetchBooks()
    }

    private fun fetchBooks() {
        RetrofitClient.instance.getAllBooks().enqueue(object : Callback<List<Book>> {
            override fun onResponse(call: Call<List<Book>>, response: Response<List<Book>>) {
                if (response.isSuccessful) {
                    val bookList = response.body()
                    if (bookList != null) {

                        val adapter = BookAdapter(bookList)
                        adapter.setOnItemClickListener(this@MainActivity)
                        recyclerView.adapter = adapter
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Gagal memuat data: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Book>>, t: Throwable) {
                Log.e("API_CALL", "Error fetching books", t)
                Toast.makeText(this@MainActivity, "Gagal terhubung ke API: ${t.message}", Toast.LENGTH_LONG).show()
            }
        })
    }

    override fun onItemClick(book: Book) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("EXTRA_BOOK", book)
        }
        startActivity(intent)
    }
}