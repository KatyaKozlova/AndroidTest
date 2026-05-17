package com.example.core.data.api

import retrofit2.http.GET

interface CoursesApiService {

    @GET("courses.json")
    suspend fun getCourses(): CoursesResponse
}

data class CoursesResponse(
    val courses: List<CourseDto>
)

data class CourseDto(
    val id: Int,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val hasLike: Boolean,
    val publishDate: String
)