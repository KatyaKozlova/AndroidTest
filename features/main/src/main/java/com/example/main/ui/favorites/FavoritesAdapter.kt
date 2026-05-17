package com.example.features.main.ui.favorites

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.core.domain.model.Course
import com.example.features.main.databinding.ItemFavoriteBinding
class FavoritesAdapter(
    private val onRemoveClick: (Course) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.FavoriteViewHolder>() {
    private var courses: List<Course> = emptyList()
    fun submitList(newList: List<Course>) {
        courses = newList
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavoriteViewHolder {

        val binding = ItemFavoriteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return FavoriteViewHolder(binding, onRemoveClick)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        holder.bind(courses[position])
    }

    override fun getItemCount(): Int = courses.size

    class FavoriteViewHolder(
        private val binding: ItemFavoriteBinding,
        private val onRemoveClick: (Course) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(course: Course) {

            binding.tvTitle.text = course.title
            binding.tvPrice.text = "${course.price} ₽"
            binding.tvRate.text = course.rate
            binding.tvStartDate.text = "Старт: ${course.startDate}"
            binding.tvDescription.text = course.text
            binding.tvDescription.maxLines = 2

            binding.btnRemove.setOnClickListener {
                onRemoveClick(course)
            }
        }
    }
}