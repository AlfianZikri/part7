package com.example.part7

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.part7.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Enable back button
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Get data from intent
        val title = intent.getStringExtra("TITLE") ?: ""
        val originalTitle = intent.getStringExtra("ORIGINAL_TITLE") ?: ""
        val releaseDate = intent.getStringExtra("RELEASE_DATE") ?: ""
        val pages = intent.getIntExtra("PAGES", 0)
        val description = intent.getStringExtra("DESCRIPTION") ?: ""
        val cover = intent.getStringExtra("COVER") ?: ""

        // Set title
        supportActionBar?.title = "Book Details"

        // Display data
        binding.tvDetailTitle.text = title
        binding.tvDetailOriginalTitle.text = originalTitle
        binding.tvDetailReleaseDate.text = "Released: $releaseDate"
        binding.tvDetailPages.text = "$pages pages"
        binding.tvDetailDescription.text = description

        // Load cover image
        Glide.with(this)
            .load(cover)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(binding.ivDetailCover)

        // Back button
        binding.btnBack.setOnClickListener {
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}