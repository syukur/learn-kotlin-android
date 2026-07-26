package com.example.coursesapp

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Topic (
    @StringRes val titleResourceId: Int,
    val numberOfCourses: Int,
    @DrawableRes val imageResourceId: Int
)