package com.example.food_ordering_system.mockData

import com.example.food_ordering_system.R
import com.example.food_ordering_system.model.Category
import com.example.food_ordering_system.model.Food
import com.example.food_ordering_system.model.Restaurant

object MockData {

    val restaurantList = listOf(

        Restaurant(
            1,
            "McDonald's",
            "Queensbay Mall",
            R.drawable.ic_food
        ),

        Restaurant(
            2,
            "KFC",
            "Bayan Lepas",
            R.drawable.ic_food
        ),

        Restaurant(
            3,
            "Nasi Kandar",
            "Penang Road",
            R.drawable.ic_food
        )

    )

    val foodList = listOf(
        Food("Nasi Goreng", 8.50, R.drawable.nasi, "Malaysian Food"),
        Food("Chicken Rice", 7.50, R.drawable.chickenrice, "Malaysian Food"),
        Food("Teh Tarik", 2.50, R.drawable.tehtarik, "Drinks"),
        Food("Milo Ice", 3.50, R.drawable.milo, "Drinks"),
        Food("French Fries", 5.00, R.drawable.french, "Snack"),
        Food("Nuggets", 6.00, R.drawable.nugget, "Snack"),
        Food("Ice Cream", 4.50, R.drawable.icecream, "Dessert"),
        Food("Cake", 6.50, R.drawable.cake, "Dessert"),
        Food("Chicken Chop", 15.00, R.drawable.chickenchop, "Western"),
        Food("Fish & Chips", 16.50, R.drawable.fishchips, "Western")
    )

    val categories = listOf(
        Category("All", R.drawable.ic_food),
        Category("Malaysian Food", R.drawable.ic_food),
        Category("Drinks", R.drawable.drinks),
        Category("Snack", R.drawable.snack),
        Category("Dessert", R.drawable.dessert),
        Category("Western", R.drawable.western)
    )
}