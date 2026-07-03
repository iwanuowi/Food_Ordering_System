package com.example.food_ordering_system

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.food_ordering_system.adapter.CartAdapter
import androidx.appcompat.app.AlertDialog
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CartActivity : AppCompatActivity() {

    private lateinit var rvCart: RecyclerView
    private lateinit var tvTotal: TextView

    private lateinit var hi: LinearLayout
    private lateinit var adapter: CartAdapter
    private lateinit var emptyCartLayout: LinearLayout
    private lateinit var btnCheckout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.cart)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        rvCart = findViewById(R.id.rvCart)
        tvTotal = findViewById(R.id.tvTotal)
        emptyCartLayout = findViewById(R.id.layoutEmptyCart)
        btnCheckout = findViewById(R.id.btnCheckout)
        hi = findViewById(R.id.hi)

        rvCart.layoutManager = LinearLayoutManager(this)

        adapter = CartAdapter(
            CartManager.getItems().toMutableList()
        ) {
            updateTotal()
            updateEmptyState()
        }

        rvCart.adapter = adapter

        updateTotal()
        updateEmptyState()

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<Button>(R.id.btnCheckout).setOnClickListener {

            if (CartManager.getItems().isEmpty()) return@setOnClickListener

            AlertDialog.Builder(this)
                .setTitle("🚀 Order Yeeted!")
                .setMessage(
                    "Your order has been launched straight to the kitchen!\n\n" +
                            "🍽️ Table: ${TableManager.selectedTable}\n\n" +
                            "⏱️ ETA: 15-20 minutes\n\n" +
                            "Sit back, relax, and let the chefs do their magic."
                )
                .setCancelable(false)
                .setPositiveButton("Awesome!") { _, _ ->
                    CartManager.clear()
                    finish()
                }
                .show()
        }
    }

    private fun updateTotal() {

        val total = CartManager.getItems().sumOf {
            it.food.price * it.quantity
        }

        tvTotal.text = "Total: RM %.2f".format(total)
    }

    private fun updateEmptyState() {

        if (CartManager.getItems().isEmpty()) {

            rvCart.visibility = View.GONE
            emptyCartLayout.visibility = View.VISIBLE


            tvTotal.visibility = View.GONE
            btnCheckout.visibility = View.GONE
            hi.visibility = View.GONE

        } else {

            rvCart.visibility = View.VISIBLE
            emptyCartLayout.visibility = View.GONE

            tvTotal.visibility = View.VISIBLE
            btnCheckout.visibility = View.VISIBLE
        }
    }
}