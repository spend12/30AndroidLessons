package com.example.a20fragments

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.example.a20fragments.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ★ Четыре вкладки с иконками
        binding.tabLayout.addTab(
            binding.tabLayout.newTab()
                .setText(R.string.tab_home)
                .setIcon(R.drawable.ic_home)
        )
        binding.tabLayout.addTab(
            binding.tabLayout.newTab()
                .setText(R.string.tab_counter)
                .setIcon(R.drawable.ic_counter)
        )
        binding.tabLayout.addTab(
            binding.tabLayout.newTab()
                .setText(R.string.tab_about)
                .setIcon(R.drawable.ic_about)
        )
        binding.tabLayout.addTab(
            binding.tabLayout.newTab()
                .setText(R.string.tab_dice)
                .setIcon(R.drawable.ic_dice)
        )

        // При первом запуске показываем главную вкладку
        if (savedInstanceState == null) {
            showFragment(HomeFragment())
        }

        binding.tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                when (tab.position) {
                    0 -> showFragment(HomeFragment())
                    1 -> showFragment(CounterFragment())
                    2 -> showFragment(AboutFragment())
                    else -> showFragment(DiceFragment())
                }
            }

            override fun onTabUnselected(tab: TabLayout.Tab) { /* не нужно */ }

            override fun onTabReselected(tab: TabLayout.Tab) { /* не нужно */ }
        })
    }

    // Поставить фрагмент в контейнер вместо предыдущего
    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.commit {
            replace(R.id.fragmentContainer, fragment)
        }
    }
}