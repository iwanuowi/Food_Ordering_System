package com.example.food_ordering_system

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.food_ordering_system.adapter.CategoryAdapter
import com.example.food_ordering_system.adapter.FoodAdapter
import com.example.food_ordering_system.mockData.MockData
import com.example.food_ordering_system.model.Food

import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.view.View
import android.widget.TextView
import android.content.Intent
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.jvm.java


class MenuActivity : AppCompatActivity() {

    private lateinit var rvFood: RecyclerView
    private lateinit var rvCategory: RecyclerView
    private lateinit var foodAdapter: FoodAdapter
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var etSearch: EditText
    private lateinit var tvCartBadge: TextView
    private lateinit var fabCart: com.google.android.material.floatingactionbutton.FloatingActionButton


    private var currentList: List<Food> = MockData.foodList

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.menu)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        initViews()
        setupRecyclerViews()
        loadData()
        setupSearch()
        updateCartBadge()

        fabCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
    }

    private fun initViews() {
        rvFood = findViewById(R.id.rvFood)
        rvCategory = findViewById(R.id.rvCategory)
        etSearch = findViewById(R.id.etSearch)
        tvCartBadge = findViewById(R.id.tvCartBadge)
        fabCart = findViewById(R.id.fabCart)
    }



    private fun setupRecyclerViews() {

        // FOOD
        foodAdapter = FoodAdapter(currentList) { food ->
            onFoodClicked(food)
        }

        rvFood.layoutManager = GridLayoutManager(this, 2)
        rvFood.adapter = foodAdapter


        // CATEGORY
        categoryAdapter = CategoryAdapter(MockData.categories) { category ->
            filterFood(category.name)
        }

        rvCategory.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        rvCategory.adapter = categoryAdapter
    }

    private fun loadData() {
        updateFoodList(MockData.foodList)
    }

    private fun filterFood(category: String) {
        val filtered = if (category == "All") {
            MockData.foodList
        } else {
            MockData.foodList.filter { it.category == category }
        }

        updateFoodList(filtered)
    }

    private fun updateFoodList(list: List<Food>) {
        currentList = list
        foodAdapter = FoodAdapter(list) { food ->
            onFoodClicked(food)
        }
        rvFood.adapter = foodAdapter
    }

    private fun onFoodClicked(food: Food) {

        CartManager.addItem(food)

        updateCartBadge()

    }

    // Whenever the user types or deletes a letter in the search bar,
    // search the food list again using the current text.
    private fun setupSearch() {
        etSearch.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
                searchFood(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }
    private fun searchFood(query: String) {

        val filtered = MockData.foodList.filter {
            it.name.contains(query, ignoreCase = true)
        }

        updateFoodList(filtered)
    }
    // this is to update the cart button notif num when click add to cart on the item
    private fun updateCartBadge() {

        val count = CartManager.getCount()

        tvCartBadge.text = count.toString()

        println("COUNT = $count")

        if (count > 0) {
            tvCartBadge.visibility = View.VISIBLE
        } else {
            tvCartBadge.visibility = View.GONE
        }
    }
    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

}