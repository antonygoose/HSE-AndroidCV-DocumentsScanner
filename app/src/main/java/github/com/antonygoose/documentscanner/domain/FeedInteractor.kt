package github.com.antonygoose.documentscanner.domain

import android.net.Uri
import github.com.antonygoose.documentscanner.utils.gallery.GalleryScanner

class FeedInteractor(
    private val galleryScanner: GalleryScanner
) {

    fun loadFeed(): List<Uri> {
        return galleryScanner.queryImages(
            album = Config.ALBUM_SCANS
        )
    }
}