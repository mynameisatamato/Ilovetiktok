package com.nonthakorn.nonochanomapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nonthakorn.nonochanomapp.adapters.ProductAdapter
import com.nonthakorn.nonochanomapp.models.Product

class MenuFragment : Fragment() {

    private lateinit var recyclerViewProducts: RecyclerView
    private lateinit var productAdapter: ProductAdapter
    private lateinit var iconFlag: ImageView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_menu, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Show bottom navigation
        (activity as? MainActivity)?.setBottomNavigationVisibility(true)

        initViews(view)
        setupRecyclerView()
        loadProductData()
        setupClickListeners()
    }

    private fun initViews(view: View) {
        recyclerViewProducts = view.findViewById(R.id.recyclerViewProducts)
        iconFlag = view.findViewById(R.id.icon_flag)
        updateFlagIcon()
    }

    private fun updateFlagIcon() {
        if (LocaleHelper.isEnglishLanguage(requireContext())) {
            iconFlag.setImageResource(R.drawable.ic_thailand)
        } else {
            iconFlag.setImageResource(R.drawable.ic_thailand)
        }
    }

    private fun setupRecyclerView() {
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

        // Navigate to detail fragment
        val detailFragment = MenuDetailFragment.newInstance(
            product.id,
            product.nameEn,
            product.nameTh,
            product.price
        )

        (activity as? MainActivity)?.navigateToFragment(detailFragment)
    }

    private fun setupClickListeners() {
        iconFlag.setOnClickListener {
            val languageFragment = LanguageSwitchFragment()
            (activity as? MainActivity)?.navigateToFragment(languageFragment)
        }
    }

    override fun onResume() {
        super.onResume()
        productAdapter.updateLanguage(requireContext())
        updateFlagIcon()
    }
}