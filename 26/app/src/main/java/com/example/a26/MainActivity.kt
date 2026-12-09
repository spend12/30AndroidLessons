package com.example.a26

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import android.widget.Toast
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.a26.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import java.io.File

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: FilesViewModel by viewModels()
    private val adapter = FileAdapter { item -> onItemClick(item) }

    private val readPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            showContent()
            viewModel.open(viewModel.root)
        } else {
            showNoAccess()
        }
    }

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

        binding.rvFiles.adapter = adapter

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state -> render(state) }
            }
        }

        binding.btnUp.setOnClickListener {
            if (!viewModel.goUp()) {
                Toast.makeText(this, "Это корень памяти", Toast.LENGTH_SHORT).show()
            }
        }

        binding.etSearch.doAfterTextChanged { text ->
            viewModel.search(text?.toString()?.trim() ?: "")
        }

        binding.btnGrant.setOnClickListener { requestAccess() }

        onBackPressedDispatcher.addCallback(this) {
            if (!viewModel.goUp()) {
                isEnabled = false
                onBackPressedDispatcher.onBackPressed()
            }
        }

        if (hasAccess()) {
            showContent()
            viewModel.open(viewModel.root)
        } else {
            showNoAccess()
        }
    }

    private fun render(state: FilesState) {
        binding.tvPath.text = displayPath(state.folder)
        binding.progress.isVisible = state.loading

        if (state.loading) {
            binding.tvStatus.text = ""
        } else if (state.query.isNotEmpty()) {
            val folders = state.items.count { it.isFolder }
            val files = state.items.size - folders
            binding.tvStatus.text = "Найдено: папок $folders, файлов $files"
        } else {
            val folders = state.items.count { it.isFolder }
            val files = state.items.size - folders
            binding.tvStatus.text = "Папок: $folders, файлов: $files"
        }

        adapter.submitList(state.items)
    }

    private fun onItemClick(item: FileItem) {
        if (item.isFolder) {
            viewModel.open(item.file)
        } else {
            openFile(item.file)
        }
    }

    private fun openFile(file: File) {
        try {
            val uri = androidx.core.content.FileProvider.getUriForFile(
                this,
                "$packageName.fileprovider",
                file
            )
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, contentResolver.getType(uri) ?: "*/*")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Не удалось открыть: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    private fun displayPath(folder: File): String {
        val rootPath = Environment.getExternalStorageDirectory().absolutePath
        return if (folder.absolutePath == rootPath) "Память"
        else "Память / " + folder.absolutePath.removePrefix("$rootPath/")
    }

    private fun hasAccess(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Environment.isExternalStorageManager()
        } else {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.READ_EXTERNAL_STORAGE
            ) == PackageManager.PERMISSION_GRANTED
        }
    }

    private fun requestAccess() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val intent = Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION).apply {
                data = Uri.parse("package:$packageName")
            }
            startActivity(intent)
        } else {
            readPermissionLauncher.launch(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
    }

    private fun showContent() {
        binding.rvFiles.isVisible = true
        binding.layoutNoAccess.isVisible = false
    }

    private fun showNoAccess() {
        binding.rvFiles.isVisible = false
        binding.layoutNoAccess.isVisible = true
    }
}