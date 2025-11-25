package com.example.campusfoodmenu

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.campusfoodmenu.ui.days.FridayFragment
import com.example.campusfoodmenu.ui.days.MondayFragment
import com.example.campusfoodmenu.ui.days.SaturdayFragment
import com.example.campusfoodmenu.ui.days.SundayFragment
import com.example.campusfoodmenu.ui.days.ThursdayFragment
import com.example.campusfoodmenu.ui.days.TuesdayFragment
import com.example.campusfoodmenu.ui.days.WednesdayFragment

class DayPagerAdapter(fa: FragmentActivity) : FragmentStateAdapter(fa) {

    private val days = listOf(
        "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
    )

    override fun getItemCount(): Int = days.size

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> MondayFragment()
            1 -> TuesdayFragment()
            2 -> WednesdayFragment()
            3 -> ThursdayFragment()
            4 -> FridayFragment()
            5 -> SaturdayFragment()
            else -> SundayFragment()
        }
    }

    fun getPageTitle(position: Int): String {
        return days[position]
    }
}
