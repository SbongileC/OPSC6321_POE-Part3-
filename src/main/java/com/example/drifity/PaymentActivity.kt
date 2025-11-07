package com.example.drifity

import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.drifity.R

class PaymentActivity : AppCompatActivity() {

    private lateinit var masterCardRadioButton: RadioButton
    private lateinit var applePayRadioButton: RadioButton
    private lateinit var visaRadioButton: RadioButton
    private lateinit var makePaymentButton: Button
    private var paymentMethod: String? = null  // safer than lateinit

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        // Initialize views
        masterCardRadioButton = findViewById(R.id.mastercard_radio_button)
        applePayRadioButton = findViewById(R.id.apple_pay_radio_button)
        visaRadioButton = findViewById(R.id.visa_radio_button)
        makePaymentButton = findViewById(R.id.make_payment_button)

        // Set up payment method selection
        val paymentMethodRadioGroup = findViewById<RadioGroup>(R.id.payment_method_radio_group)
        paymentMethodRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            paymentMethod = when (checkedId) {
                R.id.mastercard_radio_button -> "Mastercard"
                R.id.apple_pay_radio_button -> "Apple Pay"
                R.id.visa_radio_button -> "Visa"
                else -> null
            }
        }

        // Set up make payment button click listener
        makePaymentButton.setOnClickListener {
            if (paymentMethod == null) {
                Toast.makeText(this, "Please select a payment method first.", Toast.LENGTH_SHORT).show()
            } else {
                // Payment logic here
                Toast.makeText(this, "Payment successful using $paymentMethod!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
