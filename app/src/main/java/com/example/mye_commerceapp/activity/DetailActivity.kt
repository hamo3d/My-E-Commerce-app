package com.example.mye_commerceapp.activity

import android.annotation.SuppressLint
import android.graphics.Paint
import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.example.mye_commerceapp.Adapter.ColorAdapter
import com.example.mye_commerceapp.Adapter.PicsAdapter
import com.example.mye_commerceapp.Adapter.SizeAdapter
import com.example.mye_commerceapp.databinding.ActivityDetailBinding
import com.example.mye_commerceapp.model.ItemModel
import com.example.project1762.Helper.ManagmentCart

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var item: ItemModel
    private lateinit var managementCart: ManagmentCart
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        managementCart = ManagmentCart(this)
        item = intent.getSerializableExtra("object")!! as ItemModel

        setupViews()
        setupPicsList()
        setupColorList()
        setupSizeList()

    }

    private fun setupSizeList() {
        val sizeList = item.size?.map { it }.orEmpty()
        binding.sizeList.apply {
            adapter = SizeAdapter(sizeList as MutableList<String>)
            layoutManager = LinearLayoutManager(context,LinearLayoutManager.HORIZONTAL,false)


        }
    }

    private fun setupColorList() {
        binding.colorList.adapter = ColorAdapter(item.color)
        binding.colorList.layoutManager =
            LinearLayoutManager(this@DetailActivity, LinearLayoutManager.HORIZONTAL, false)

    }


    private fun setupPicsList() {
        val picList = item.picUrl?.toList().orEmpty()
        if (picList.isNotEmpty()) {
            binding.picList.adapter = PicsAdapter(picList.toMutableList()) { imageUrl ->
                Glide.with(this)
                    .load(imageUrl)
                    .into(binding.picMain)
            }
            binding.picList.layoutManager =
                LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        }
    }


    @SuppressLint("SetTextI18n")
    private fun setupViews() = with(binding) {
        titleText.text = item.title
        descriptionText.text = item.description
        priceText.text = "$${item.price}"
        oldPrice.text = "$${item.oldPrice}"
        oldPrice.paintFlags = priceText.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        rating.text = "${item.rating} Rating"
        numberItemText.text = item.numberInCart.toString()
        updateTotalPrice()
        Glide.with(this@DetailActivity).load(item.picUrl.firstOrNull()).into(picMain)
        backBtn.setOnClickListener { finish() }
        plusBtn.setOnClickListener {
            item.numberInCart++
            numberItemText.text = item.numberInCart.toString()
            updateTotalPrice()
        }
        minusBtn.setOnClickListener {
            if (item.numberInCart > 1) {
                item.numberInCart--
                numberItemText.text = item.numberInCart.toString()
                updateTotalPrice()
            }

        }

        addToCartBtn.setOnClickListener {
            managementCart.insertFood(item)
        }


    }

    private fun updateTotalPrice() = with(binding) {
        totalPriceText.text = "$${item.price * item.numberInCart}"
    }
}