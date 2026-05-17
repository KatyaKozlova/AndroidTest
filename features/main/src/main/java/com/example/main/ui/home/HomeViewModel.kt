package com.example.features.main.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.domain.model.Course
import com.example.core.domain.repository.CoursesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val coursesRepository: CoursesRepository
) : ViewModel() {

    private val _courses = MutableStateFlow<List<Course>>(emptyList())
    val courses: StateFlow<List<Course>> = _courses

    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading

    fun loadCourses() {
        viewModelScope.launch {
            _isLoading.value = true
            val result = coursesRepository.getCourses()
            result.onSuccess { courses ->
                _courses.value = courses
            }
            _isLoading.value = false
        }
    }

    fun sortCourses() {
        val sorted = _courses.value.sortedByDescending { it.publishDate }
        _courses.value = sorted
    }

    fun toggleFavorite(course: Course) {
        viewModelScope.launch {

            val isCurrentlyFavorite =
                coursesRepository.isFavorite(course.id)

            if (isCurrentlyFavorite) {
                coursesRepository.removeFromFavorites(course.id)
            } else {
                coursesRepository.addToFavorites(course.id)
            }

            _courses.value = _courses.value.map {
                if (it.id == course.id) {
                    it.copy(hasLike = !isCurrentlyFavorite)
                } else {
                    it
                }
            }
        }
    }
}