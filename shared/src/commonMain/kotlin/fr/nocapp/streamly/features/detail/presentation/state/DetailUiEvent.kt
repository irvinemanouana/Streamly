package fr.nocapp.streamly.features.detail.presentation.state

sealed class DetailUiEvent {
    data object Retry : DetailUiEvent()
    data object AddToList : DetailUiEvent()
}