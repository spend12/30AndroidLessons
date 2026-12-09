package com.example.a26

import java.io.File

data class FileItem(
    val file: File,
    val isFolder: Boolean,
    val size: Long?
)

data class FilesState(
    val folder: File,
    val items: List<FileItem> = emptyList(),
    val loading: Boolean = false,
    val query: String = ""
)