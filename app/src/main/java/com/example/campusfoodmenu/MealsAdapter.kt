package com.example.campusfoodmenu

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.campusfoodmenu.databinding.ItemMealBinding

class MealsAdapter(private val items: List<Meal>) :
    RecyclerView.Adapter<MealsAdapter.MealViewHolder>() {

    inner class MealViewHolder(private val binding: ItemMealBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(meal: Meal) {
            binding.mealName.text = meal.name
            binding.mealDesc.text = meal.description
            binding.mealCalories.text = "${meal.calories} kcal"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MealViewHolder {
        val binding = ItemMealBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MealViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MealViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}
