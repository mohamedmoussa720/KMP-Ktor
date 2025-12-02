package com.expertapps.iostest.domain.usecase

import com.expertapps.iostest.data.repository.NoteRepository
import com.expertapps.iostest.domain.model.Note
import kotlinx.coroutines.flow.Flow

class GetAllNotesUseCase(private val noteRepository: NoteRepository) {
    operator fun invoke(): Flow<List<Note>> = noteRepository.getAllNotes()
}



