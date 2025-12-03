package com.prak.prak7_406

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.prak.prak7_406.databinding.ItemBooksBinding

class BookAdapter(
    private val list: List<Book>
) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemBooksBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.txtTitle.text = book.title ?: "No Title"
            binding.txtRelease.text = book.releaseDate ?: "Unknown Release Date"

            binding.imgCover.load(book.cover) {
                crossfade(true)
            }

            binding.root.setOnClickListener {
                val intent = Intent(binding.root.context, DetailActivity::class.java)

                intent.putExtra("title", book.title)
                intent.putExtra("originalTitle", book.originalTitle)
                intent.putExtra("release", book.releaseDate)    // <-- FIX
                intent.putExtra("pages", book.pages.toString())
                intent.putExtra("cover", book.cover)
                intent.putExtra("description", book.description)

                binding.root.context.startActivity(intent)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBooksBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int = list.size
}
