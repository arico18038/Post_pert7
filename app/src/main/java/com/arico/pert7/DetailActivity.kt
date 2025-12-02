package com.arico.pert7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.arico.pert7.databinding.ActivityDetailBinding
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari intent (kunci sesuai BookAdapter)
        val title = intent.getStringExtra("title")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val cover = intent.getStringExtra("cover")

        // Set ke view (id sesuai activity_detail.xml)
        binding.txtDetailTitle.text = title ?: ""
        binding.txtDetailRelease.text = releaseDate ?: ""
        binding.txtDetailDesc.text = description ?: ""

        Glide.with(this)
            .load(cover)
            .centerCrop()
            .into(binding.imgDetailCover)
    }
}
