package com.example.campusfoodmenu

import android.content.Context
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import java.io.IOException

object MenuRepository {

    private var menuData: Map<String, List<Meal>>? = null

    // Synchronized to prevent race conditions if called from different threads
    @Synchronized
    fun init(context: Context) {
        // Already initialized
        if (menuData != null) return

        val jsonString: String
        try {
            jsonString = context.applicationContext.assets.open("menu.json").bufferedReader().use { it.readText() }
        } catch (ioException: IOException) {
            ioException.printStackTrace()
            menuData = emptyMap()
            return
        }

        try {
            val gson = Gson()
            val listType = object : TypeToken<Map<String, List<Meal>>>() {}.type
            menuData = gson.fromJson(jsonString, listType)
        } catch (e: JsonSyntaxException) {
            e.printStackTrace()
            menuData = emptyMap()
        }
    }

    fun getMealsForDay(dayName: String): List<Meal> {
        return menuData?.get(dayName) ?: emptyList()
    }
}
