package com.example.food_ordering_system.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.food_ordering_system.R
import com.example.food_ordering_system.model.Food

class FoodAdapter(
    private val list: List<Food>,
    private val onAddClick: (Food) -> Unit
) : RecyclerView.Adapter<FoodAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val imgFood: ImageView =
            view.findViewById(R.id.imgFood)

        val txtFoodName: TextView =
            view.findViewById(R.id.txtFoodName)

        val txtPrice: TextView =
            view.findViewById(R.id.txtPrice)

        val btnAdd: Button =
            view.findViewById(R.id.btnAdd)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_food, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val food = list[position]

        holder.txtFoodName.text = food.name

        holder.txtPrice.text =
            "RM %.2f".format(food.price)

        holder.imgFood.setImageResource(food.image)

        holder.btnAdd.setOnClickListener {
            onAddClick(food)
        }
    }
}