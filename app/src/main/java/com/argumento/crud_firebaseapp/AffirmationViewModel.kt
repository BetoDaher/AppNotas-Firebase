package com.argumento.crud_firebaseapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class AffirmationViewModel: ViewModel() {

    private val firestoreRepository = FirestoreRepository()
    var affirmations by mutableStateOf<List<Pair<String, String>>>(emptyList())
        private set

    init {
        firestoreRepository.fetchAffirmations { updatedAaffirmations ->
            affirmations = updatedAaffirmations

        }
    }

    fun addAffirmation(affirmationText: String) = firestoreRepository.addAffirmation(affirmationText)
    fun deleteAffirmation(id: String) = firestoreRepository.deleteAffirmation(id)
    fun updateAffirmation(id: String, newAffirmationText: String) = firestoreRepository.updateAffirmation(id, newAffirmationText)

}