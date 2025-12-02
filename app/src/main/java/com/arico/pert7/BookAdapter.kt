package com.arico.pert7

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.arico.pert7.databinding.ItemBookBinding
import com.bumptech.glide.Glide

class BookAdapter(private val list: List<Book>) :
    RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemBookBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = list[position]

        // Sesuaikan dengan id di item_book.xml: txtTitle, txtRelease, imgCover
        holder.binding.txtTitle.text = book.title ?: ""
        holder.binding.txtRelease.text = book.releaseDate ?: ""

        Glide.with(holder.itemView.context)
            .load(book.cover)          // gunakan properti cover
            .centerCrop()
            .into(holder.binding.imgCover)

        // klik item -> kirim data ke DetailActivity (kunci: "title","releaseDate","cover","description")
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java).apply {
                putExtra("title", book.title)
                putExtra("releaseDate", book.releaseDate)
                putExtra("cover", book.cover)
                putExtra("description", book.description)
            }
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}
