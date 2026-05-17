package com.example.core.domain.repository

import com.example.core.domain.model.Course
import kotlinx.coroutines.flow.Flow

interface CoursesRepository {
    suspend fun getCourses(): Result<List<Course>>
    fun getFavoriteCourses(): Flow<List<Course>>
    suspend fun addToFavorites(courseId: Int)
    suspend fun removeFromFavorites(courseId: Int)
    suspend fun isFavorite(courseId: Int): Boolean
}