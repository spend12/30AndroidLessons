package com.example.a26

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.a26.databinding.ItemFileBinding

class FileAdapter(
    private val onClick: (FileItem) -> Unit
) : ListAdapter<FileItem, FileAdapter.FileViewHolder>(DiffCallback) {

    class FileViewHolder(val binding: ItemFileBinding) :
        RecyclerView.ViewHolder(binding.root)

    object DiffCallback : DiffUtil.ItemCallback<FileItem>() {
        override fun areItemsTheSame(oldItem: FileItem, newItem: FileItem): Boolean =
            oldItem.file == newItem.file

        override fun areContentsTheSame(oldItem: FileItem, newItem: FileItem): Boolean =
            oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FileViewHolder {
        val binding = ItemFileBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FileViewHolder, position: Int) {
        val item = getItem(position)
        val b = holder.binding
        b.tvIcon.text = iconFor(item)
        b.tvName.text = item.file.name
        b.tvDetails.text = "${formatSize(item.size)} · ${formatDate(item.file.lastModified())}"
        b.root.setOnClickListener { onClick(item) }
    }
}