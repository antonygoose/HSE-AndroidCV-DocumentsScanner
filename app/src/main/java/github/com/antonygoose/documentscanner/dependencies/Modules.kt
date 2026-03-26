package github.com.antonygoose.documentscanner.dependencies

import android.content.Context
import github.com.antonygoose.documentscanner.domain.CropInteractor
import github.com.antonygoose.documentscanner.domain.DocumentsStitchingInteractor
import github.com.antonygoose.documentscanner.domain.EditorInteractor
import github.com.antonygoose.documentscanner.domain.FeedInteractor
import github.com.antonygoose.documentscanner.utils.documents.DocumentScanner
import github.com.antonygoose.documentscanner.presentation.screens.composer.editor.DocumentsEditorViewModel
import github.com.antonygoose.documentscanner.presentation.screens.composer.cropper.DocumentCropperViewModel
import github.com.antonygoose.documentscanner.presentation.screens.composer.stitcher.DocumentsStitcherViewModel
import github.com.antonygoose.documentscanner.presentation.screens.feed.FeedScreenViewModel
import github.com.antonygoose.documentscanner.utils.BitmapWriter
import github.com.antonygoose.documentscanner.utils.DocumentsNameGenerator
import github.com.antonygoose.documentscanner.utils.LocalUriLoader
import github.com.antonygoose.documentscanner.utils.TempUriProvider
import github.com.antonygoose.documentscanner.utils.UriMimeTypeHandler
import github.com.antonygoose.documentscanner.utils.documents.ImageProcessor
import github.com.antonygoose.documentscanner.utils.documents.ImageStitcher
import github.com.antonygoose.documentscanner.utils.documents.KeyFrameDetector
import github.com.antonygoose.documentscanner.utils.gallery.GallerySaver
import github.com.antonygoose.documentscanner.utils.gallery.GalleryScanner
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

private val viewModelsModule = module {

    viewModel { DocumentsEditorViewModel(get()) }

    viewModel { FeedScreenViewModel(get()) }

    viewModel { DocumentsStitcherViewModel(get()) }

    viewModel { DocumentCropperViewModel(get()) }

}

private val domainModule = module {

    factory { CropInteractor(get(), get(), get(), get()) }

    factory { DocumentsStitchingInteractor(get(), get(), get(), get(), get(), get()) }

    factory { EditorInteractor(get(), get(), get(), get()) }

    factory { FeedInteractor(get()) }

}

private val utilsModule = module {

    single { get<Context>().contentResolver }

    single { BitmapWriter(get()) }

    single { DocumentScanner() }

    single { ImageProcessor() }

    single { ImageStitcher() }

    single { KeyFrameDetector(androidContext()) }

    factory { LocalUriLoader(get()) }

    factory { GallerySaver(get()) }

    factory { GalleryScanner(get()) }

    factory { TempUriProvider(androidContext()) }

    factory { DocumentsNameGenerator(androidContext()) }

    factory { UriMimeTypeHandler(get()) }

}

val appModules = viewModelsModule + domainModule + utilsModule
