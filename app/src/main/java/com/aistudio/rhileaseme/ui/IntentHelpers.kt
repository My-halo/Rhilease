package com.aistudio.rhileaseme.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.material3.SnackbarHostState
import androidx.compose.ui.platform.ClipboardManager
import androidx.compose.ui.text.AnnotatedString
import com.aistudio.rhileaseme.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

fun openBuilderEmail(
    context: Context,
    email: String,
    subject: String? = null,
    clipboardManager: ClipboardManager,
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope
) {
    val mailtoUri = if (subject.isNullOrBlank()) {
        Uri.parse("mailto:$email")
    } else {
        Uri.parse("mailto:$email?subject=${Uri.encode(subject)}")
    }
    val intent = Intent(Intent.ACTION_SENDTO, mailtoUri)
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        clipboardManager.setText(AnnotatedString(email))
        scope.launch {
            snackbarHostState.showSnackbar(
                context.getString(R.string.no_email_app_snackbar)
            )
        }
    }
}

fun copyBuilderEmail(
    context: Context,
    email: String,
    clipboardManager: ClipboardManager,
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope
) {
    clipboardManager.setText(AnnotatedString(email))
    scope.launch {
        snackbarHostState.showSnackbar(
            context.getString(R.string.email_copied_snackbar)
        )
    }
}

fun openWebsite(
    context: Context,
    url: String,
    snackbarHostState: SnackbarHostState,
    scope: CoroutineScope
) {
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
    try {
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        scope.launch {
            snackbarHostState.showSnackbar(
                context.getString(R.string.no_browser_snackbar)
            )
        }
    }
}
