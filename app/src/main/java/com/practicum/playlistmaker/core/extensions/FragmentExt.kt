package com.practicum.playlistmaker.core.extensions

import android.content.Intent
import android.os.Parcelable
import androidx.core.net.toUri
import androidx.core.os.BundleCompat
import androidx.fragment.app.Fragment

fun Fragment.intentActionSend(text: String): Intent {
    return Intent(Intent.ACTION_SEND).apply {
        putExtra(Intent.EXTRA_TEXT, text)
        type = "text/plain"
    }
}

fun Fragment.intentActionSendTo(
    email: String,
    subject: String,
    text: String
): Intent {
    return Intent(Intent.ACTION_SENDTO).apply {
        data = "mailto:".toUri()
        putExtra(Intent.EXTRA_EMAIL, arrayOf(email))
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, text)
    }
}

fun Fragment.intentActionView(uri: String): Intent {
    return Intent(Intent.ACTION_VIEW, uri.toUri())
}

inline fun <reified T : Parcelable> Fragment.getParcelableModel(
    key: String
): T? {
    return arguments?.let { BundleCompat.getParcelable(it, key, T::class.java) }
}