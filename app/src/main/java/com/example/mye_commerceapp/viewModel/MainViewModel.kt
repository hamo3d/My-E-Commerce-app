package com.example.mye_commerceapp.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.example.mye_commerceapp.model.BrandModel
import com.example.mye_commerceapp.model.ItemModel
import com.example.mye_commerceapp.model.SliderModel
import com.example.mye_commerceapp.repository.MainRepository

class MainViewModel : ViewModel() {

    private val repository = MainRepository()
    val popular: LiveData<MutableList<ItemModel>> = repository.popular
    val brand: LiveData<MutableList<BrandModel>> = repository.brand
    val banner: LiveData<MutableList<SliderModel>> = repository.banner

    fun loadBrands() = repository.loadBrands()
    fun loadBanner() = repository.loadBanners()
    fun loadPopular() = repository.loadPopular()
}