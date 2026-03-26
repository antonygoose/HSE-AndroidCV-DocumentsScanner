package github.com.antonygoose.documentscanner.presentation.screens.composer.stitcher

import android.net.Uri
import github.com.antonygoose.documentscanner.domain.DocumentsStitchingInteractor

data class DocumentsStitcherUiState(
    val isLoading: Boolean,
    val shouldStitch: Boolean,
    val shouldAddMoreDocuments: Boolean,
    val pages: List<DocumentsStitchingInteractor.DocumentPage>,
    val preparedDocumentUri: Uri?
) {
    companion object {
        val EMPTY = DocumentsStitcherUiState(
            isLoading = false,
            shouldStitch = false,
            shouldAddMoreDocuments = true,
            pages = emptyList(),
            preparedDocumentUri = null
        )
    }
}
