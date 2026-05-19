package com.example.aplikasiandroidkelompokpert11dan12.model

import java.io.Serializable

data class Internship(
    val id: Int,
    val companyName: String,
    val position: String,
    val location: String,
    val description: String,
    val imageResId: Int
) : Serializable
