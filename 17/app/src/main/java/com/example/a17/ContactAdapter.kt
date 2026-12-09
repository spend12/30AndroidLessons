package com.example.a17

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.a17.databinding.ItemContactBinding

class ContactAdapter(private val contacts: List<Contact>) :
    RecyclerView.Adapter<ContactAdapter.ContactViewHolder>() {

    private val colors = listOf(
        Color.parseColor("#FF5C6BC0"), // Индиго
        Color.parseColor("#FF26A69A"), // Бирюзовый
        Color.parseColor("#FFEF5350"), // Красный
        Color.parseColor("#FF66BB6A"), // Зелёный
        Color.parseColor("#FFFFA726")  // Оранжевый
    )

    class ContactViewHolder(val binding: ItemContactBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ContactViewHolder {
        val binding = ItemContactBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ContactViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ContactViewHolder, position: Int) {
        val contact = contacts[position]
        holder.binding.tvInitial.text = contact.name.first().toString()
        holder.binding.tvName.text = contact.name
        holder.binding.tvPhone.text = contact.phone

        val color = colors[position % colors.size]
        holder.binding.tvInitial.background.setTint(color)
    }

    override fun getItemCount(): Int {
        return contacts.size
    }
}