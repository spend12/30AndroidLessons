package com.example.a29

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.a29.databinding.ItemPasswordBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class PasswordAdapter(
    private val onDelete: (PasswordEntry) -> Unit
) : ListAdapter<PasswordEntry, PasswordAdapter.PasswordViewHolder>(DiffCallback) {

    class PasswordViewHolder(val binding: ItemPasswordBinding) :
        RecyclerView.ViewHolder(binding.root)

    object DiffCallback : DiffUtil.ItemCallback<PasswordEntry>() {
        override fun areItemsTheSame(oldItem: PasswordEntry, newItem: PasswordEntry) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: PasswordEntry, newItem: PasswordEntry) =
            oldItem == newItem
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasswordViewHolder {
        val binding = ItemPasswordBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PasswordViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PasswordViewHolder, position: Int) {
        val entry = getItem(position)
        val b = holder.binding

        b.tvSite.text = entry.site
        b.tvLogin.text = entry.login

        // Пароль по умолчанию скрыт точками
        var visible = false
        var decrypted: String? = null

        fun showHidden() {
            b.tvPassword.text = "••••••"
        }

        fun showVisible(password: String) {
            b.tvPassword.text = password
        }

        showHidden()

        // Кнопка «показать/скрыть»
        b.btnShow.setOnClickListener {
            visible = !visible
            if (visible) {
                if (decrypted == null) {
                    decrypted = try {
                        Crypto.decrypt(entry.encrypted)
                    } catch (e: Exception) {
                        null
                    }
                }
                if (decrypted != null) {
                    showVisible(decrypted!!)
                } else {
                    b.tvPassword.text = "Ошибка"
                }
            } else {
                showHidden()
            }
        }

        // Кнопка «копировать» — система пометит буфер как секретный
        b.btnCopy.setOnClickListener {
            if (decrypted == null) {
                decrypted = try {
                    Crypto.decrypt(entry.encrypted)
                } catch (e: Exception) {
                    null
                }
            }
            if (decrypted == null) return@setOnClickListener

            val cm = b.root.context.getSystemService(Context.CLIPBOARD_SERVICE)
                    as ClipboardManager
            val clip = ClipData.newPlainText("password", decrypted)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                clip.description.extras = android.os.PersistableBundle().apply {
                    putBoolean("android.content.extra.IS_SENSITIVE", true)
                }
            }
            cm.setPrimaryClip(clip)

            Toast.makeText(
                b.root.context,
                R.string.copied,
                Toast.LENGTH_SHORT
            ).show()
        }

        // Долгое нажатие — подтверждение удаления
        b.root.setOnLongClickListener {
            MaterialAlertDialogBuilder(b.root.context)
                .setTitle(R.string.delete_title)
                .setMessage(b.root.context.getString(R.string.delete_message, entry.site))
                .setPositiveButton(R.string.btn_delete) { _, _ -> onDelete(entry) }
                .setNegativeButton(R.string.btn_cancel, null)
                .show()
            true
        }
    }
}