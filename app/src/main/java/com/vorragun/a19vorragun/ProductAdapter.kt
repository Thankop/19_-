package com.vorragun.a19vorragun

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class ProductAdapter(context: Context, products: List<Product>) :
    ArrayAdapter<Product>(context, 0, products) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        var listItemView = convertView
        if (listItemView == null) {
            listItemView = LayoutInflater.from(context).inflate(R.layout.list_item_product, parent, false)
        }

        val currentProduct = getItem(position)

        val productName = listItemView!!.findViewById<TextView>(R.id.product_name)
        val productImage = listItemView.findViewById<ImageView>(R.id.product_image)

        productName.text = currentProduct?.name
        productImage.setImageResource(currentProduct!!.imageResId)

        return listItemView
    }
}