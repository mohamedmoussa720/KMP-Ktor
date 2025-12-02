package com.expertapps.iostest.presentation.notes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expertapps.iostest.data.repository.NoteRepository
import com.expertapps.iostest.domain.model.Note
import com.expertapps.iostest.domain.usecase.GetAllNotesUseCase
import com.expertapps.iostest.util.currentTimeMillis
import com.expertapps.iostest.util.randomUUID
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(
    getAllNotesUseCase: GetAllNotesUseCase,
    private val noteRepository: NoteRepository
) : ViewModel() {

    val notes: StateFlow<List<Note>> = getAllNotesUseCase()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addNote(title: String, content: String) {
        viewModelScope.launch {
            val newNote = Note(
                id = randomUUID(),
                title = title,
                content = content
            )
            noteRepository.addNote(newNote)
        }
    }

    fun updateNote(note: Note) {
        viewModelScope.launch {
            noteRepository.updateNote(note.copy(updatedAt = currentTimeMillis()))
        }
    }

    fun deleteNote(id: String) {
        viewModelScope.launch {
            noteRepository.deleteNote(id)
        }
    }
}

