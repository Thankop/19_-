package com.vorragun.a19vorragun

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val productListView: ListView = findViewById(R.id.product_list_view)

        val products = listOf(
            Product("สินค้า 1", R.mipmap.ic_launcher),
            Product("สินค้า 2", R.mipmap.ic_launcher),
            Product("สินค้า 3", R.mipmap.ic_launcher),
            Product("สินค้า 4", R.mipmap.ic_launcher),
            Product("สินค้า 5", R.mipmap.ic_launcher)
        )

        val adapter = ProductAdapter(this, products)
        productListView.adapter = adapter
    }
}