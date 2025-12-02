package com.expertapps.iostest.data.repository

import com.expertapps.iostest.domain.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map

interface NoteRepository {
    fun getAllNotes(): Flow<List<Note>>
    fun getNoteById(id: String): Flow<Note?>
    suspend fun addNote(note: Note)
    suspend fun updateNote(note: Note)
    suspend fun deleteNote(id: String)
}

class NoteRepositoryImpl : NoteRepository {
    private val notes = MutableStateFlow<List<Note>>(
        listOf(
            Note(
                id = "1",
                title = "Welcome Note",
                content = "This is a sample note demonstrating the note-taking feature with Koin DI."
            ),
            Note(
                id = "2",
                title = "Kotlin Multiplatform",
                content = "Building cross-platform apps with shared business logic is amazing!"
            )
        )
    )

    override fun getAllNotes(): Flow<List<Note>> = notes.asStateFlow()

    override fun getNoteById(id: String): Flow<Note?> = notes.map { list ->
        list.find { it.id == id }
    }

    override suspend fun addNote(note: Note) {
        notes.value = notes.value + note
    }

    override suspend fun updateNote(note: Note) {
        notes.value = notes.value.map { if (it.id == note.id) note else it }
    }

    override suspend fun deleteNote(id: String) {
        notes.value = notes.value.filter { it.id != id }
    }
}



