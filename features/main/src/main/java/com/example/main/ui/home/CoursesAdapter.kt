package com.example.features.main.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.core.domain.model.Course
import com.example.features.main.R
import com.example.features.main.databinding.ItemCourseBinding

class CoursesAdapter(
    private val onFavoriteClick: (Course, Int) -> Unit
) : RecyclerView.Adapter<CoursesAdapter.CourseViewHolder>() {

    private var courses: List<Course> = emptyList()

    fun submitList(newList: List<Course>) {
        courses = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val binding = ItemCourseBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CourseViewHolder(binding, onFavoriteClick)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        holder.bind(courses[position], position)
    }

    override fun getItemCount(): Int = courses.size

    class CourseViewHolder(
        private val binding: ItemCourseBinding,
        private val onFavoriteClick: (Course, Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(course: Course, position: Int) {
            binding.tvTitle.text = course.title
            binding.tvPrice.text = "${course.price} ₽"
            binding.tvRate.text = course.rate
            binding.tvStartDate.text = "Старт: ${course.startDate}"
            binding.tvDescription.text = course.text
            binding.tvDescription.maxLines = 2

            val favoriteIcon = if (course.hasLike) {
                R.drawable.ic_favorite_filled
            } else {
                R.drawable.ic_favorite_border
            }
            binding.ivFavorite.setImageResource(favoriteIcon)

            binding.ivFavorite.setOnClickListener {
                onFavoriteClick(course, position)
            }
        }
    }
}