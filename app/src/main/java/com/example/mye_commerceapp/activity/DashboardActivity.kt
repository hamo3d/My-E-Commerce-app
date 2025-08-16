package com.example.mye_commerceapp.activity

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import com.example.mye_commerceapp.Adapter.BrandsAdapter
import com.example.mye_commerceapp.Adapter.PopularAdapter
import com.example.mye_commerceapp.Adapter.SliderAdapter
import com.example.mye_commerceapp.R
import com.example.mye_commerceapp.databinding.ActivityDashboardBinding
import com.example.mye_commerceapp.model.SliderModel
import com.example.mye_commerceapp.viewModel.MainViewModel

class DashboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDashboardBinding

    private val viewModel: MainViewModel by lazy {
        ViewModelProvider(this)[MainViewModel::class.java]
    }

    private val brandsAdapter = BrandsAdapter(mutableListOf())
    private val popularAdapter = PopularAdapter(mutableListOf())

    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        initUI()


    }

    private fun initUI() {
        initBrands()
        initBanner()
        initRecommended()
        initBottomNav()
    }

    private fun initBottomNav() {
        binding.bottomNavigationView.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_home -> {
                    // العنصر الأول
                    true
                }

                R.id.nav_cart -> {
                    // العنصر الثاني → الانتقال إلى Activity ثاني
                    val intent = Intent(this, CartActivity::class.java)
                    startActivity(intent)
                    true
                }

                R.id.nav_profile -> {
                    // العنصر الثالث
                    true
                }

                else -> false
            }
        }
    }

    private fun initRecommended() {
        val popularAdapter = PopularAdapter(mutableListOf()) { clickedItem ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("object", clickedItem)
            startActivity(intent)
        }

        binding.rvRecommendation.layoutManager = GridLayoutManager(this, 2)
        binding.rvRecommendation.adapter = popularAdapter
        binding.progressBarRecommendation.visibility = View.VISIBLE
        viewModel.popular.observe(this) { data ->
            popularAdapter.updateData(data)
            binding.progressBarRecommendation.visibility = View.GONE
        }
        viewModel.loadPopular()
    }


    private fun initBrands() {
        binding.recyclerViewBrands.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewBrands.adapter = brandsAdapter
        binding.progressBarBrand.visibility = View.VISIBLE

        viewModel.brand.observe(this) { data ->
            brandsAdapter.updateData(newData = data)
            binding.progressBarBrand.visibility = View.GONE

        }
        viewModel.loadBrands()

    }

    private fun setupBanners(image: MutableList<SliderModel>) {
        binding.viewpagerSlider.apply {
            adapter = SliderAdapter(image, this)
            clipToPadding = false
            clipChildren = false
            offscreenPageLimit = 3
            (getChildAt(0) as? RecyclerView)?.overScrollMode =
                RecyclerView.OVER_SCROLL_NEVER
            setPageTransformer(CompositePageTransformer().apply {
                addTransformer(MarginPageTransformer(40))
            })
        }
        binding.foIndicator.apply {
            visibility = if (image.size > 1) View.VISIBLE else View.GONE
            if (image.size > 1) attachTo(binding.viewpagerSlider)
        }
    }

    private fun initBanner() {
        binding.progressBarBanner.visibility = View.VISIBLE
        viewModel.banner.observe(this) { items ->
            setupBanners(items)
            binding.progressBarBanner.visibility = View.GONE

        }
        viewModel.loadBanner()
    }
}