package com.example.a18

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a18.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val items = mutableListOf<ShoppingItem>()
    private var nextId = 1L

    private val adapter = ShoppingAdapter(
        onToggle = { item -> toggleItem(item) },
        onDelete = { item -> deleteItem(item) },
        onQuantityChange = { item, qty -> changeQuantity(item, qty) }
    )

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

        binding.rvItems.layoutManager = LinearLayoutManager(this)
        binding.rvItems.adapter = adapter

        binding.btnAdd.setOnClickListener { addItem() }

        binding.etItem.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                addItem()
                true
            } else {
                false
            }
        }

        binding.btnClearBought.setOnClickListener {
            items.removeAll { it.bought }
            updateList()
        }

        updateList()
    }

    private fun addItem() {
        val name = binding.etItem.text.toString().trim()
        if (name.isEmpty()) {
            Toast.makeText(this, "Введи название", Toast.LENGTH_SHORT).show()
            return
        }
        items.add(ShoppingItem(nextId, name, false, quantity = 1))
        nextId++
        binding.etItem.text.clear()
        updateList()
    }

    private fun toggleItem(item: ShoppingItem) {
        val index = items.indexOf(item)
        items[index] = item.copy(bought = !item.bought)
        updateList()
    }

    private fun deleteItem(item: ShoppingItem) {
        items.remove(item)
        updateList()
    }

    private fun changeQuantity(item: ShoppingItem, newQuantity: Int) {
        if (newQuantity < 1) return
        val index = items.indexOf(item)
        items[index] = item.copy(quantity = newQuantity)
        updateList()
    }

    private fun updateList() {
        adapter.submitList(items.toList())
        binding.tvEmpty.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        val boughtCount = items.count { it.bought }
        binding.tvStats.text = "Куплено $boughtCount из ${items.size}"
    }
}