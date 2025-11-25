package com.example.campusfoodmenu.ui.days

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.campusfoodmenu.MenuRepository
import com.example.campusfoodmenu.MealsAdapter
import com.example.campusfoodmenu.databinding.FragmentDayBinding

abstract class DayFragment : Fragment() {

    private var _binding: FragmentDayBinding? = null

    abstract val dayName: String

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val binding = FragmentDayBinding.inflate(inflater, container, false)
        _binding = binding
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding?.let { binding ->
            val meals = MenuRepository.getMealsForDay(dayName)

            binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
            val adapter = MealsAdapter(meals)
            binding.recyclerView.adapter = adapter

            if (meals.isEmpty()) {
                binding.emptyText.visibility = View.VISIBLE
            } else {
                binding.emptyText.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
