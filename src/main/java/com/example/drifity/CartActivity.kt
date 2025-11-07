package com.example.drifity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class CartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val cartRecyclerView = findViewById<RecyclerView>(R.id.cartRecyclerView)
        val subtotalText = findViewById<TextView>(R.id.subtotalText)
        val shippingText = findViewById<TextView>(R.id.shippingText)
        val totalText = findViewById<TextView>(R.id.totalText)
        val checkoutButton = findViewById<Button>(R.id.checkoutButton)

        // Example data
        val cartItems = listOf(
            CartItem("Avoine Hooded Quilted Jacket", "Medium", R.drawable.jacket_main),
            CartItem("Hooded Metallic Shell Jacket", "Medium", R.drawable.jacket_thumb2)
        )

        cartRecyclerView.layoutManager = LinearLayoutManager(this)
        cartRecyclerView.adapter = CartAdapter(cartItems)

        // Example totals
        subtotalText.text = "R 1800"
        shippingText.text = "R 50"
        totalText.text = "R 1850"

        checkoutButton.setOnClickListener {
            val intent = Intent(this, PaymentActivity::class.java)
            startActivity(intent)
        }
    }
}

data class CartItem(val name: String, val size: String, val imageResId: Int)
