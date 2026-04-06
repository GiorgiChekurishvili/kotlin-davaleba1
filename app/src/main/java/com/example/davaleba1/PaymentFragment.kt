package com.example.davaleba1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioGroup
import android.widget.TextView
import androidx.fragment.app.Fragment

class PaymentFragment : Fragment() {

    private var basePrice: Double = 0.0
    private var shippingCost: Double = 1700.0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_payment, container, false)

        val tvItemDesc = view.findViewById<TextView>(R.id.tvItemDesc)
        val tvOriginalPrice = view.findViewById<TextView>(R.id.tvOriginalPrice)
        val tvTotalPrice = view.findViewById<TextView>(R.id.tvTotalPrice)
        val radioGroupShipping = view.findViewById<RadioGroup>(R.id.radioGroupShipping)
        val btnPay = view.findViewById<Button>(R.id.btnPay)

        val ivItemPic = view.findViewById<ImageView>(R.id.ivItemPic)

        val itemName = arguments?.getString("ITEM_NAME") ?: "Car"
        basePrice = arguments?.getDouble("ITEM_PRICE") ?: 0.0

        val imageResId = arguments?.getInt("ITEM_IMAGE") ?: R.drawable.ferrari

        tvItemDesc.text = "$itemName\nLorem ipsum dolor sit amet consectetur."
        tvOriginalPrice.text = String.format("$%,.0f", basePrice)

        ivItemPic.setImageResource(imageResId)

        updateTotal(tvTotalPrice)

        radioGroupShipping.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.radioExpress) {
                shippingCost = 1700.0
            } else if (checkedId == R.id.radioStandard) {
                shippingCost = 0.0
            }
            updateTotal(tvTotalPrice)
        }

        btnPay.setOnClickListener {
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, SuccessFragment())
                .addToBackStack(null)
                .commit()
        }

        return view
    }

    private fun updateTotal(totalTextView: TextView) {
        val discountAmount = basePrice * 0.05
        val discountedPrice = basePrice - discountAmount
        val finalPrice = discountedPrice + shippingCost

        totalTextView.text = String.format("$%,.0f", finalPrice)
    }
}