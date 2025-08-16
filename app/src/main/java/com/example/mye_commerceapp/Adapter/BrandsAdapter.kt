package com.example.mye_commerceapp.Adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.widget.ImageViewCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.bumptech.glide.Glide
import com.example.mye_commerceapp.R
import com.example.mye_commerceapp.databinding.ViewholderBrandBinding
import com.example.mye_commerceapp.model.BrandModel
import com.google.firebase.database.core.view.View

class BrandsAdapter(private val items: MutableList<BrandModel>) :
    RecyclerView.Adapter<BrandsAdapter.ViewHolder>() {

    private var selectPosition = -1
    private var lastSelectPosition = -1

    fun updateData(newData: List<BrandModel>) {
        val diffCallback = BrandDiffCallback(items, newData)
        val diffResult = DiffUtil.calculateDiff(diffCallback)
        items.clear()
        items.addAll(newData)
        diffResult.dispatchUpdatesTo(this)
    }


    inner class ViewHolder(val binding: ViewholderBrandBinding) :
        RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BrandsAdapter.ViewHolder {
        val binding =
            ViewholderBrandBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BrandsAdapter.ViewHolder, position: Int) {
        val item = items[position]
        Glide.with(holder.itemView.context)
            .load(item.picUrl)
            .into(holder.binding.pic)

        holder.binding.root.setOnClickListener {
            if (selectPosition != position) {
                lastSelectPosition = selectPosition
                selectPosition = position
                if (lastSelectPosition != -1) notifyItemChanged(lastSelectPosition)
                notifyItemChanged(selectPosition)
            }
        }
        val isSelect = selectPosition == position

        holder.binding.pic.setBackgroundResource(
            if (isSelect) 0 else R.drawable.grey_full_corner
        )
        ImageViewCompat.setImageTintList(
            holder.binding.pic,
            ColorStateList.valueOf(
                holder.itemView.context.getColor(
                    if (isSelect) R.color.white else R.color.black
                )
            )
        )

    }

    override fun getItemCount() = items.size


    private inner class BrandDiffCallback(
        private val oldList: List<BrandModel>,
        private val newList: List<BrandModel>
    ) : DiffUtil.Callback() {

        override fun getOldListSize(): Int = oldList.size

        override fun getNewListSize(): Int = newList.size

        override fun areItemsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition].id == newList[newItemPosition].id
        }

        override fun areContentsTheSame(oldItemPosition: Int, newItemPosition: Int): Boolean {
            return oldList[oldItemPosition] == newList[newItemPosition]
        }
    }
}