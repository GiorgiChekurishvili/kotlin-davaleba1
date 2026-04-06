package com.example.davaleba1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment

class ShopFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_shop, container, false)

        val bmwItem = view.findViewById<View>(R.id.cvItemBmw)
        val mercedesItem = view.findViewById<View>(R.id.cvItemMercedes)
        val porscheItem = view.findViewById<View>(R.id.cvItemPorsche)
        val ferrariItem = view.findViewById<View>(R.id.item_ferrari)

        bmwItem.setOnClickListener {
            navigateToPayment("BMW M3 (F80 generation)", 38000.0, R.drawable.bmw)
        }

        mercedesItem.setOnClickListener {
            navigateToPayment("Mercedes-Benz CLA-Class", 46400.0, R.drawable.mercedes)
        }

        porscheItem.setOnClickListener {
            navigateToPayment("Porsche 911 GT3 RS", 189000.0, R.drawable.porshe)
        }

        ferrariItem.setOnClickListener {
            navigateToPayment("Ferrari 488 Spider", 260000.0, R.drawable.ferrari)
        }

        return view
    }

    private fun navigateToPayment(itemName: String, itemPrice: Double, imageResId: Int) {
        val bundle = Bundle().apply {
            putString("ITEM_NAME", itemName)
            putDouble("ITEM_PRICE", itemPrice)
            putInt("ITEM_IMAGE", imageResId)
        }

        val paymentFragment = PaymentFragment()
        paymentFragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, paymentFragment)
            .addToBackStack(null)
            .commit()
    }
}