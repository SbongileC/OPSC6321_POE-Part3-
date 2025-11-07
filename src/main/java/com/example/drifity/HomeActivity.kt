package com.example.drifity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeActivity : AppCompatActivity() {

    private lateinit var apiResultsLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)

        val settingsButton = findViewById<Button>(R.id.btnSettings)
        settingsButton.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        // 🔗 New: Go to Recommendations page
        val recommendationsButton = findViewById<Button>(R.id.btnRecommendations)
        recommendationsButton.setOnClickListener {
            val intent = Intent(this, Recommendations::class.java)
            startActivity(intent)
        }

        val goToCartButton = findViewById<Button>(R.id.btnGoToCart)
        goToCartButton.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.mainHome)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val user = FirebaseAuth.getInstance().currentUser
        val welcomeText = findViewById<TextView>(R.id.tvTitle)
        welcomeText.text = "Welcome to Dripify!"

        val colorSpinner = findViewById<Spinner>(R.id.spinnerColor)
        val sizeSpinner = findViewById<Spinner>(R.id.spinnerSize)

        ArrayAdapter.createFromResource(
            this,
            R.array.color_options,
            android.R.layout.simple_spinner_dropdown_item
        ).also { adapter ->
            colorSpinner.adapter = adapter
        }

        ArrayAdapter.createFromResource(
            this,
            R.array.size_options,
            android.R.layout.simple_spinner_dropdown_item
        ).also { adapter ->
            sizeSpinner.adapter = adapter
        }

        apiResultsLayout = findViewById(R.id.apiResultsLayout)
        fetchProductsFromApi()
    }

    private fun fetchProductsFromApi() {
        RetrofitClient.instance.getProducts().enqueue(object : Callback<List<Product>> {
            override fun onResponse(call: Call<List<Product>>, response: Response<List<Product>>) {
                if (response.isSuccessful) {
                    val products = response.body()
                    apiResultsLayout.removeAllViews()

                    products?.forEach { product ->
                        val productCard = layoutInflater.inflate(R.layout.item_product_card, null)

                        val imageView = productCard.findViewById<ImageView>(R.id.productImage)
                        val titleView = productCard.findViewById<TextView>(R.id.productTitle)
                        val priceView = productCard.findViewById<TextView>(R.id.productPrice)

                        titleView.text = product.title
                        priceView.text = "R${product.price}"

                        Glide.with(this@HomeActivity)
                            .load(product.image)
                            .into(imageView)

                        apiResultsLayout.addView(productCard)
                    }
                } else {
                    Log.e("API", "Failed: ${response.code()}")
                }
            }

            override fun onFailure(call: Call<List<Product>>, t: Throwable) {
                Log.e("API", "Error: ${t.message}")
            }
        })
    }
}
