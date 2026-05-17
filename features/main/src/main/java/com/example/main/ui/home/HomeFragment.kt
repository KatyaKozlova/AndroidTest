package com.example.features.main.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.features.main.R
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import androidx.lifecycle.repeatOnLifecycle


@AndroidEntryPoint
class HomeFragment : Fragment() {
    private val viewModel: HomeViewModel by viewModels()
    private lateinit var rvCourses: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: CoursesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvCourses = view.findViewById(R.id.rvCourses)
        progressBar = view.findViewById(R.id.progressBar)

        val btnFilter: LinearLayout = view.findViewById(R.id.btnFilter)
        btnFilter.setOnClickListener {
            Toast.makeText(requireContext(), "Фильтр", Toast.LENGTH_SHORT).show()
        }

        val btnSort: LinearLayout = view.findViewById(R.id.btnSort)
        btnSort.setOnClickListener {
            viewModel.sortCourses()
            Toast.makeText(requireContext(), "Сортировка по дате добавления", Toast.LENGTH_SHORT).show()
        }

        setupRecyclerView()
        setupObservers()
        viewModel.loadCourses()
    }
    override fun onResume() {
        super.onResume()
        viewModel.loadCourses()
    }
    private fun setupRecyclerView() {
        adapter = CoursesAdapter { course, position ->
            viewModel.toggleFavorite(course)
        }
        rvCourses.layoutManager = LinearLayoutManager(requireContext())
        rvCourses.adapter = adapter
    }
    private fun setupObservers() {

        viewLifecycleOwner.lifecycleScope.launch {

            viewLifecycleOwner.repeatOnLifecycle(
                androidx.lifecycle.Lifecycle.State.STARTED
            ) {

                viewModel.courses.collect { courses ->
                    adapter.submitList(courses)
                }
            }
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            progressBar.visibility =
                if (isLoading) View.VISIBLE else View.GONE
        }
    }
}