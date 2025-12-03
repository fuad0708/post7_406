package com.prak.prak7_406

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import coil.load
import com.prak.prak7_406.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val release = intent.getStringExtra("release")
        val pages = intent.getStringExtra("pages")
        val cover = intent.getStringExtra("cover")
        val description = intent.getStringExtra("description")


        binding.detailTitle.text = title
        binding.detailoriginalTitle.text = originalTitle
        binding.detailRelease.text = "Released: $release"
        binding.detailPages.text = "Pages: $pages"


        binding.detailDescription.text = description ?: "No description available."


        binding.detailImage.load(cover) {
            crossfade(true)
        }
    }
}
