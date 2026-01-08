package com.merdeka777.projectutsnmp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.merdeka777.projectutsnmp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val adapter = MyAdapter(this)
        binding.viewPager.adapter = adapter

        // Sinkronisasi Klik Menu Bawah ke ViewPager
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.itemHome -> binding.viewPager.currentItem = 0
                R.id.itemFriends -> binding.viewPager.currentItem = 1
                R.id.itemSettings -> binding.viewPager.currentItem = 2
            }
            true
        }

        // Sinkronisasi Swipe ViewPager ke Menu Bawah
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                binding.bottomNav.menu.getItem(position).isChecked = true
            }
        })
    }
}