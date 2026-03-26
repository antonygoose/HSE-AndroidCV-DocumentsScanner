package github.com.antonygoose.documentscanner.presentation.screens.composer.cropper

import android.graphics.Bitmap
import android.net.Uri
import github.com.antonygoose.documentscanner.utils.documents.DocumentScanner

data class DocumentCropperUiState(
    val isLoading: Boolean,
    val document: Bitmap?,
    val detectedCorners: DocumentScanner.Corners?,
    val preparedUriForEditing: Uri?,
) {
    companion object {
        val EMPTY = DocumentCropperUiState(
            isLoading = true,
            document = null,
            detectedCorners = null,
            preparedUriForEditing = null,
        )
    }
}
