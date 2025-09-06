package com.example.spaceexplorer.data

import com.squareup.moshi.Json

data class Launch(
    val name: String,
    @Json(name = "date_utc") val date: String,
    val details: String?
)