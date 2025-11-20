package com.nonthakorn.nonochanomapp.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nonthakorn.nonochanomapp.LocaleHelper
import com.nonthakorn.nonochanomapp.MenudetailActivity
import com.nonthakorn.nonochanomapp.R

class MenuFragment : Fragment() {

    private lateinit var recyclerViewProducts: RecyclerView
    private lateinit var productAdapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_menu, container, false)

        setupRecyclerView(view)
        loadProductData()

        return view
    }

    private fun setupRecyclerView(view: View) {
        recyclerViewProducts = view.findViewById(R.id.recyclerViewProducts)
        productAdapter = ProductAdapter(emptyList()) { product ->
            onProductClick(product)
        }

        recyclerViewProducts.apply {
            adapter = productAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }

    private fun loadProductData() {
        val sampleProducts = listOf(
            Product(
                id = "1",
                nameEn = "Coconut",
                nameTh = "มะพร้าว",
                price = 20.0,
                descriptionEn = "Fresh coconut water",
                descriptionTh = "น้ำมะพร้าวสด",
                imageResource = R.drawable.product01
            ),
            Product(
                id = "2",
                nameEn = "Yogurt",
                nameTh = "โยเกิร์ต",
                price = 20.0,
                descriptionEn = "Creamy yogurt drink",
                descriptionTh = "โยเกิร์ตเครื่องดื่ม",
                imageResource = R.drawable.product02
            ),
            Product(
                id = "3",
                nameEn = "Cola",
                nameTh = "โคล่า",
                price = 20.0,
                descriptionEn = "Cola drink",
                descriptionTh = "เครื่องดื่มโคล่า",
                imageResource = R.drawable.product03
            ),
            Product(
                id = "4",
                nameEn = "Strawberry",
                nameTh = "สตอเบอร์รี่",
                price = 20.0,
                descriptionEn = "Fresh strawberry drink",
                descriptionTh = "เครื่องดื่มสตอเบอร์รี่สด",
                imageResource = R.drawable.product04
            ),
            Product(
                id = "5",
                nameEn = "Cocoa",
                nameTh = "โกโก้",
                price = 20.0,
                descriptionEn = "Hot cocoa drink",
                descriptionTh = "เครื่องดื่มโกโก้ร้อน",
                imageResource = R.drawable.product05
            ),
            Product(
                id = "6",
                nameEn = "Fresh Milk",
                nameTh = "นมสด",
                price = 20.0,
                descriptionEn = "Pure fresh milk",
                descriptionTh = "นมสดบริสุทธิ์",
                imageResource = R.drawable.product06
            ),
            Product(
                id = "7",
                nameEn = "Green Tea",
                nameTh = "ชาเขียว",
                price = 20.0,
                descriptionEn = "Premium green tea",
                descriptionTh = "ชาเขียวพรีเมี่ยม",
                imageResource = R.drawable.product07
            ),
            Product(
                id = "8",
                nameEn = "Thai Tea",
                nameTh = "ชาไทย",
                price = 20.0,
                descriptionEn = "Traditional Thai tea",
                descriptionTh = "ชาไทยแท้",
                imageResource = R.drawable.product08
            ),
            Product(
                id = "9",
                nameEn = "Cantaloupe",
                nameTh = "แคนตาลูป",
                price = 20.0,
                descriptionEn = "Sweet cantaloupe juice",
                descriptionTh = "น้ำแคนตาลูปหวาน",
                imageResource = R.drawable.product09,
                isAvailable = false
            ),
            Product(
                id = "10",
                nameEn = "Taro",
                nameTh = "เผือก",
                price = 20.0,
                descriptionEn = "Taro milk tea",
                descriptionTh = "ชานมเผือก",
                imageResource = R.drawable.product10
            )
        )

        productAdapter.updateProducts(sampleProducts)
    }

    private fun onProductClick(product: Product) {
        if (!product.isAvailable) {
            val message = if (LocaleHelper.isEnglishLanguage(requireContext())) {
                "${product.getName(true)} is currently not available"
            } else {
                "${product.getName(false)} ขณะนี้ไม่พร้อมให้บริการ"
            }
            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
            return
        }

        // Navigate to product detail
        val intent = Intent(requireContext(), MenudetailActivity::class.java)
        intent.putExtra("product_id", product.id)
        intent.putExtra("product_name_en", product.nameEn)
        intent.putExtra("product_name_th", product.nameTh)
        intent.putExtra("product_price", product.price)
        startActivity(intent)

        val message = if (LocaleHelper.isEnglishLanguage(requireContext())) {
            "Selected ${product.getName(true)} - ${product.price.toInt()} Baht"
        } else {
            "เลือก ${product.getName(false)} - ${product.price.toInt()} บาท"
        }
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun onResume() {
        super.onResume()
        productAdapter.updateLanguage(requireContext())
    }

    // Data Class
    data class Product(
        val id: String,
        val nameEn: String,
        val nameTh: String,
        val price: Double,
        val descriptionEn: String,
        val descriptionTh: String,
        val imageResource: Int,
        val category: String = "drink",
        val isAvailable: Boolean = true
    ) {
        fun getName(isEnglish: Boolean): String {
            return if (isEnglish) nameEn else nameTh
        }

        fun getDescription(isEnglish: Boolean): String {
            return if (isEnglish) descriptionEn else descriptionTh
        }
    }

    // Product ViewHolder
    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageProduct: ImageView = itemView.findViewById(R.id.imageProduct)
        private val tvProductName: TextView = itemView.findViewById(R.id.tvProductName)
        private val tvProductPrice: TextView = itemView.findViewById(R.id.tvPrice)

        fun bind(product: Product, onItemClick: (Product) -> Unit, isEnglish: Boolean) {
            imageProduct.setImageResource(product.imageResource)
            tvProductName.text = product.getName(isEnglish)
            tvProductPrice.text = if (isEnglish) {
                "${product.price.toInt()} Baht"
            } else {
                "${product.price.toInt()} บาท"
            }

            itemView.setOnClickListener {
                onItemClick(product)
            }

            itemView.alpha = if (product.isAvailable) 1.0f else 0.6f
        }
    }

    // Product Adapter
    class ProductAdapter(
        private var products: List<Product>,
        private val onItemClick: (Product) -> Unit
    ) : RecyclerView.Adapter<ProductViewHolder>() {

        private var isEnglish = false

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_product, parent, false)
            isEnglish = LocaleHelper.isEnglishLanguage(parent.context)
            return ProductViewHolder(view)
        }

        override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
            holder.bind(products[position], onItemClick, isEnglish)
        }

        override fun getItemCount(): Int = products.size

        fun updateProducts(newProducts: List<Product>) {
            products = newProducts
            notifyDataSetChanged()
        }

        fun updateLanguage(context: android.content.Context) {
            isEnglish = LocaleHelper.isEnglishLanguage(context)
            notifyDataSetChanged()
        }
    }
}