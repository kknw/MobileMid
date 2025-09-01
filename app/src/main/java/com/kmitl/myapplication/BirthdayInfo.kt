package com.kmitl.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class BirthdayInfo(
    val toName: String,
    val date: String,
    val fromName: String
) : Parcelable
