package com.gunawan.pertemuan7_276

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class Book(
    @SerializedName("number")
    val number: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("releaseDate")
    val releaseDate: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("pages")
    val pages: Int,
    @SerializedName("cover")
    val coverUrl: String
) : Serializable
