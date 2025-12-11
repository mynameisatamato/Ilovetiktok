package com.nonthakorn.nonochanomapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nonthakorn.nonochanomapp.adapters.OrderAdapter
import com.nonthakorn.nonochanomapp.models.Order
import java.util.Locale
import java.text.SimpleDateFormat

class HistoryFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var orderAdapter: OrderAdapter
    private lateinit var iconFlag: ImageView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_history, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (activity as? MainActivity)?.setBottomNavigationVisibility(true)

        initViews(view)
        setupRecyclerView()
        loadOrderData()
        setupClickListeners()
    }

    private fun initViews(view: View) {
        recyclerView = view.findViewById(R.id.recyclerViewOrders)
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
        orderAdapter = OrderAdapter(emptyList())

        recyclerView.apply {
            adapter = orderAdapter
            layoutManager = LinearLayoutManager(requireContext())
            val dividerItemDecoration = DividerItemDecoration(
                requireContext(),
                DividerItemDecoration.VERTICAL
            )
            addItemDecoration(dividerItemDecoration)
        }
    }

    private fun loadOrderData() {
        orderAdapter.updateOrders(OrderRepository.orders)
    }

    private fun setupClickListeners() {
        iconFlag.setOnClickListener {
            val languageFragment = LanguageSwitchFragment()
            (activity as? MainActivity)?.navigateToFragment(languageFragment)
        }
    }

    override fun onResume() {
        super.onResume()
        orderAdapter.updateLanguage(requireContext())
        updateFlagIcon()
        loadOrderData()
    }

    // Static Order Repository
    companion object OrderRepository {

        // ใช้ List.kt extension
        fun List<Order>.getLocalizedOrders(context: Context): List<Order> {
            val isEnglish = LocaleHelper.isEnglishLanguage(context)
            val currentLocale = if (isEnglish) Locale.ENGLISH else Locale("th", "TH")
            val dateFormatEn = SimpleDateFormat("MMM d, yyyy h:mm a", Locale.ENGLISH)
            val dateFormatTh = SimpleDateFormat("d มี.ค. yyyy HH:mm", Locale("th", "TH"))

            return this.map { order ->
                if (order.dateTime.contains("Just Now") || order.dateTime.contains("เมื่อสักครู่")) {
                    // หากเป็น order ที่เพิ่งสร้างมา ไม่ต้องเปลี่ยน
                    order
                } else {
                    // แปลงวันที่สำหรับ orders ตัวอย่าง
                    try {
                        // พยายาม parse จาก format ไทย หรือ อังกฤษ ขึ้นอยู่กับภาษาปัจจุบัน
                        val parsedDate = if (LocaleHelper.isThaiLanguage(context)) {
                            dateFormatTh.parse(order.dateTime)
                        } else {
                            dateFormatEn.parse(order.dateTime)
                        }

                        // สร้าง Order ใหม่พร้อม DateTime ที่ localized
                        order.copy(
                            dateTime = if (isEnglish) dateFormatEn.format(parsedDate!!) else dateFormatTh.format(parsedDate!!),
                            statusColor = order.statusColor
                        )
                    } catch (e: Exception) {
                        order // ถ้า parse ไม่ได้ใช้ค่าเดิม
                    }
                }
            }
        }

        val orders: MutableList<Order> by lazy {
            mutableListOf()
        }

        fun initializeOrders(context: Context) {
            if (orders.isEmpty()) {
                val isEnglish = LocaleHelper.isEnglishLanguage(context)
                val sampleOrders = listOf(
                    Order(
                        id = "001",
                        dateTime = if (isEnglish)
                            "Mar 15, 2024 2:30 PM" else "15 มี.ค. 2567 14:30",
                        statusEn = "Completed",
                        statusTh = "เสร็จสิ้น",
                        statusColor = ContextCompat.getColor(context, android.R.color.holo_green_dark),
                        menuEn = "Taro",
                        menuTh = "เผือก",
                        menuSizeEn = "Small",
                        menuSizeTh = "เล็ก",
                        toppingsEn = "Toppings: Bubble",
                        toppingsTh = "ท็อปปิ้ง: ไข่มุก",
                        imageResource = R.drawable.product10,
                        price = 25.0
                    ),
                    Order(
                        id = "002",
                        dateTime = if (isEnglish)
                            "Mar 15, 2024 1:45 PM" else "15 มี.ค. 2567 13:45",
                        statusEn = "Preparing",
                        statusTh = "กำลังทำ",
                        statusColor = ContextCompat.getColor(context, android.R.color.holo_orange_dark),
                        menuEn = "Yogurt",
                        menuTh = "โยเกิร์ต",
                        menuSizeEn = "Medium",
                        menuSizeTh = "กลาง",
                        toppingsEn = "Toppings: Jelly",
                        toppingsTh = "ท็อปปิ้ง: เยลลี่",
                        imageResource = R.drawable.product02,
                        price = 20.0
                    ),
                    Order(
                        id = "003",
                        dateTime = if (isEnglish)
                            "Mar 15, 2024 12:20 PM" else "15 มี.ค. 2567 12:20",
                        statusEn = "Cancelled",
                        statusTh = "ยกเลิก",
                        statusColor = ContextCompat.getColor(context, android.R.color.holo_red_dark),
                        menuEn = "Fresh Milk",
                        menuTh = "นมสด",
                        menuSizeEn = "Large",
                        menuSizeTh = "ใหญ่",
                        toppingsEn = "Toppings: None",
                        toppingsTh = "ท็อปปิ้ง: ไม่มี",
                        imageResource = R.drawable.product06,
                        price = 50.0
                    ),
                    Order(
                        id = "004",
                        dateTime = if (isEnglish)
                            "Mar 14, 2024 4:15 PM" else "14 มี.ค. 2567 16:15",
                        statusEn = "Completed",
                        statusTh = "เสร็จสิ้น",
                        statusColor = ContextCompat.getColor(context, android.R.color.holo_green_dark),
                        menuEn = "Strawberry",
                        menuTh = "สตอเบอร์รี่",
                        menuSizeEn = "Small",
                        menuSizeTh = "เล็ก",
                        toppingsEn = "Toppings: Jelly",
                        toppingsTh = "ท็อปปิ้ง: เยลลี่",
                        imageResource = R.drawable.product04,
                        price = 10.0
                    ),
                    Order(
                        id = "005",
                        dateTime = if (isEnglish)
                            "Mar 14, 2024 11:30 AM" else "14 มี.ค. 2567 11:30",
                        statusEn = "Cancelled",
                        statusTh = "ยกเลิก",
                        statusColor = ContextCompat.getColor(context, android.R.color.holo_red_dark),
                        menuEn = "Cocoa",
                        menuTh = "โกโก้",
                        menuSizeEn = "Medium",
                        menuSizeTh = "กลาง",
                        toppingsEn = "Toppings: Bubble",
                        toppingsTh = "ท็อปปิ้ง: ไข่มุก",
                        imageResource = R.drawable.product05,
                        price = 20.0
                    ),
                    Order(
                        id = "006",
                        dateTime = if (isEnglish)
                            "Mar 13, 2024 9:00 AM" else "13 มี.ค. 2567 09:00",
                        statusEn = "Completed",
                        statusTh = "เสร็จสิ้น",
                        statusColor = ContextCompat.getColor(context, android.R.color.holo_green_dark),
                        menuEn = "Thai Tea",
                        menuTh = "ชาไทย",
                        menuSizeEn = "Large",
                        menuSizeTh = "ใหญ่",
                        toppingsEn = "Toppings: None",
                        toppingsTh = "ท็อปปิ้ง: ไม่มี",
                        imageResource = R.drawable.product08,
                        price = 35.0
                    )
                )
                orders.addAll(sampleOrders)
            }
        }
    }
}