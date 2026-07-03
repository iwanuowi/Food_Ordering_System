package com.example.food_ordering_system.adapter

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.food_ordering_system.R
import com.example.food_ordering_system.model.CartItem


class CartAdapter(
    private val items: MutableList<CartItem>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<CartAdapter.CartVH>() {

    class CartVH(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.tvName)
        val qty: TextView = view.findViewById(R.id.tvQty)
        val price: TextView = view.findViewById(R.id.tvPrice)
        val img: ImageView = view.findViewById(R.id.imgFood)

        val btnPlus: ImageButton = view.findViewById(R.id.btnPlus)
        val btnMinus: ImageButton = view.findViewById(R.id.btnMinus)
        val btnDelete: ImageButton = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartVH(view)
    }

    override fun onBindViewHolder(holder: CartVH, position: Int) {

        val item = items[position]

        holder.name.text = item.food.name
        holder.qty.text = item.quantity.toString()

        val subtotal = item.food.price * item.quantity

        holder.price.text = "RM %.2f × %d = RM %.2f".format(
            item.food.price,
            item.quantity,
            subtotal
        )

        holder.img.setImageResource(item.food.image)

        // ADD
        holder.btnPlus.setOnClickListener {
            item.quantity++
            notifyDataSetChanged()
            onUpdate()
        }

        // MINUS
        holder.btnMinus.setOnClickListener {

            if (item.quantity > 1) {
                item.quantity--
            } else {
                CartManager.removeItem(item)
                items.removeAt(position)
            }

            notifyDataSetChanged()
            onUpdate()
        }

        // DELETE
        holder.btnDelete.setOnClickListener {

            AlertDialog.Builder(holder.itemView.context)
                .setTitle("Remove Item")
                .setMessage("Are you sure you want to remove ${item.food.name} from your cart?")
                .setPositiveButton("Yes") { _, _ ->

                    CartManager.removeItem(item)

                    items.removeAt(position)

                    notifyDataSetChanged()

                    onUpdate()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }

    override fun getItemCount() = items.size
}