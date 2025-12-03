package com.gunawan.pertemuan7_276
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide // <-- Import Glide

class BookAdapter(private val bookList: List<Book>) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    interface OnItemClickListener {
        fun onItemClick(book: Book)
    }

    private var onItemClickListener: OnItemClickListener? = null

    fun setOnItemClickListener(listener: OnItemClickListener) {
        this.onItemClickListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = bookList[position]
        holder.bind(book)
    }

    override fun getItemCount(): Int = bookList.size

    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.txtTitle)
        private val tvDate: TextView = itemView.findViewById(R.id.txtRelease)
        private val ivCover: ImageView = itemView.findViewById(R.id.ivCover)
        private val context: Context = itemView.context

        fun bind(book: Book) {
            tvTitle.text = book.title
            tvDate.text = book.releaseDate

            Glide.with(context)
                .load(book.coverUrl)
                .placeholder(R.drawable.cover_dummy)
                .into(ivCover)

            itemView.setOnClickListener {
                onItemClickListener?.onItemClick(book)
            }
        }
    }
}
