package com.example.mye_commerceapp.Adapter

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.CenterInside
import com.bumptech.glide.request.RequestOptions
import com.example.mye_commerceapp.R
import com.example.mye_commerceapp.model.BrandModel
import com.example.mye_commerceapp.model.ItemModel
import com.example.mye_commerceapp.model.SliderModel


class SliderAdapter(
    private var sliderItems: MutableList<SliderModel>,
    private val viewPager2: ViewPager2,
    private val onItemClick: ((SliderModel) -> Unit)? = null
) : RecyclerView.Adapter<SliderAdapter.SliderViewHolder>() {

    private val handler = Handler(Looper.getMainLooper())
    private val autoSlideRunnable = Runnable {
        if (sliderItems.isNotEmpty()) {
            viewPager2.currentItem = (viewPager2.currentItem + 1) % sliderItems.size
        }
    }



    inner class SliderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.imageSlider)

        fun bind(sliderItem: SliderModel, context: Context) {
            val requestOptions = RequestOptions().transform(CenterInside())

            Glide.with(context)
                .load(sliderItem.url)
                .apply(requestOptions)
                .into(imageView)

            itemView.setOnClickListener {
                onItemClick?.invoke(sliderItem)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SliderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.slider_item_container, parent, false)
        return SliderViewHolder(view)
    }

    override fun getItemCount() = sliderItems.size

    override fun onBindViewHolder(holder: SliderViewHolder, position: Int) {
        holder.bind(sliderItems[position], holder.itemView.context)
        startAutoSlide() // يبدأ السلايدر تلقائياً
    }

    fun updateData(newData: List<SliderModel>) {
        val diffCallback = SliderDiffCallback(sliderItems, newData)
        val diffResult = DiffUtil.calculateDiff(diffCallback)
        sliderItems.clear()
        sliderItems.addAll(newData)
        diffResult.dispatchUpdatesTo(this)
    }

    fun startAutoSlide() {
        handler.removeCallbacks(autoSlideRunnable)
        handler.postDelayed(autoSlideRunnable, 3000) // كل 3 ثواني
    }

    fun stopAutoSlide() {
        handler.removeCallbacks(autoSlideRunnable)
    }

    private class SliderDiffCallback(
        private val oldList: List<SliderModel>,
        private val newList: List<SliderModel>
    ) : DiffUtil.Callback() {

        override fun getOldListSize() = oldList.size
        override fun getNewListSize() = newList.size

        override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int) =
            oldList[oldItemPosition].url == newList[newItemPosition].url

        override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int) =
            oldList[oldItemPosition] == newList[newItemPosition]
    }
}