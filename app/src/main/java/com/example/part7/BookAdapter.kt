package com.example.part7

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.asisten.myapplication2.Book
import com.example.part7.databinding.ItemBookBinding

class BookAdapter(private val books: List<Book>) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(private val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.txtTitle.text = book.title
            binding.txtRelease.text = "Released: ${book.releaseDate}"

            // Tambahkan click listener
            binding.root.setOnClickListener {
                showBookDetail(book)
            }
        }

        private fun showBookDetail(book: Book) {
            val context = binding.root.context

            // Build detail text
            val details = """
                📚 Title: ${book.title}
                
                📖 Original Title: ${book.originalTitle}
                
                📅 Release Date: ${book.releaseDate}
                
                📄 Pages: ${book.pages}
                
                📝 Description:
                ${book.description}
            """.trimIndent()

            // Show dialog
            AlertDialog.Builder(context)
                .setTitle("Book Details")
                .setMessage(details)
                .setPositiveButton("Close") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BookViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(books[position])
    }

    override fun getItemCount() = books.size
}