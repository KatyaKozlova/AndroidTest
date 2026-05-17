package com.example.core.data.repository

import com.example.core.data.api.CoursesApiService
import com.example.core.data.db.AppDatabase
import com.example.core.data.db.FavoriteCourseEntity
import com.example.core.domain.model.Course
import com.example.core.domain.repository.CoursesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CoursesRepositoryImpl @Inject constructor(
    private val apiService: CoursesApiService,
    private val database: AppDatabase
) : CoursesRepository {

    override suspend fun getCourses(): Result<List<Course>> {
        return try {

            val favoriteIds = database
                .favoriteCourseDao()
                .getAllFavorites()
                .first()
                .map { it.id }

            val response = apiService.getCourses()

            val courses = response.courses.map { dto ->

                Course(
                    id = dto.id,
                    title = dto.title,
                    text = dto.text,
                    price = dto.price,
                    rate = dto.rate,
                    startDate = dto.startDate,
                    hasLike = favoriteIds.contains(dto.id),
                    publishDate = dto.publishDate
                )
            }

            Result.success(courses)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getFavoriteCourses(): Flow<List<Course>> {

        return database.favoriteCourseDao()
            .getAllFavorites()
            .map { favorites ->

                val favoriteIds = favorites.map { it.id }

                val response = apiService.getCourses()

                response.courses
                    .filter { favoriteIds.contains(it.id) }
                    .map { dto ->

                        Course(
                            id = dto.id,
                            title = dto.title,
                            text = dto.text,
                            price = dto.price,
                            rate = dto.rate,
                            startDate = dto.startDate,
                            hasLike = true,
                            publishDate = dto.publishDate
                        )
                    }
            }
    }

    override suspend fun addToFavorites(courseId: Int) {
        database.favoriteCourseDao()
            .insertFavorite(FavoriteCourseEntity(courseId))
    }

    override suspend fun removeFromFavorites(courseId: Int) {
        database.favoriteCourseDao()
            .deleteFavorite(courseId)
    }

    override suspend fun isFavorite(courseId: Int): Boolean {
        return database.favoriteCourseDao()
            .isFavorite(courseId)
    }
}