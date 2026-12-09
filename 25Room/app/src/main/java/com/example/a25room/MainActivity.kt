package com.example.a25room

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a25room.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: NotesViewModel by viewModels()
    private val adapter = NoteAdapter { note -> viewModel.delete(note) }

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

        binding.rvNotes.layoutManager = LinearLayoutManager(this)
        binding.rvNotes.adapter = adapter

        viewModel.notes.observe(this) { notes ->
            adapter.submitList(notes)
            binding.tvEmpty.visibility =
                if (notes.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.etSearch.doAfterTextChanged { text ->
            viewModel.setQuery(text?.toString() ?: "")
        }

        binding.swOldFirst.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setOldFirst(isChecked)
        }

        binding.btnAdd.setOnClickListener {
            val text = binding.etNote.text.toString().trim()
            if (text.isNotEmpty()) {
                viewModel.add(text)
                binding.etNote.text.clear()
            }
        }
    }
}