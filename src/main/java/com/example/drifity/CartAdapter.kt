package com.example.drifity

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CartAdapter(private val items: List<CartItem>) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.itemImage)
        val name: TextView = view.findViewById(R.id.itemName)
        val size: TextView = view.findViewById(R.id.itemSize)
        val quantity: TextView = view.findViewById(R.id.itemQuantity)
        val plusButton: Button = view.findViewById(R.id.btnPlus)
        val minusButton: Button = view.findViewById(R.id.btnMinus)
        val removeButton: ImageButton = view.findViewById(R.id.btnRemove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_cart_adapter, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]
        holder.image.setImageResource(item.imageResId)
        holder.name.text = item.name
        holder.size.text = "Size: ${item.size}"
        holder.quantity.text = "1"

        holder.plusButton.setOnClickListener {
            // handle increment
        }

        holder.minusButton.setOnClickListener {
            // handle decrement
        }

        holder.removeButton.setOnClickListener {
            // handle remove
        }
    }

    override fun getItemCount() = items.size
}
