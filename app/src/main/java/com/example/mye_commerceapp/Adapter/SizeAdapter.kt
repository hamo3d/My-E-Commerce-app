package com.example.mye_commerceapp.Adapter

import android.content.Context
import android.graphics.PorterDuff
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.graphics.toColorInt
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mye_commerceapp.R
import com.example.mye_commerceapp.databinding.ViewholderColorBinding
import com.example.mye_commerceapp.databinding.ViewholderPicsBinding
import com.example.mye_commerceapp.databinding.ViewholderSizeBinding


class SizeAdapter(
    private val items: MutableList<String>,

    ) : RecyclerView.Adapter<SizeAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: ViewholderSizeBinding) :
        RecyclerView.ViewHolder(binding.root)

    private var selectedPosition = -1
    private var lastSelectedPosition = -1


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val binding =
            ViewholderSizeBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return ViewHolder(binding)
    }

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.sizeText.text = items[position]

        holder.binding.root.setOnClickListener {
            lastSelectedPosition = selectedPosition
            selectedPosition = position
            notifyItemChanged(lastSelectedPosition, "payload")
            notifyItemChanged(selectedPosition, "payload")

        }
        if (selectedPosition == position) {
            holder.binding.colorLayout.setBackgroundResource(R.drawable.blue_bg)
            holder.binding.sizeText.setTextColor(holder.itemView.context.resources.getColor(R.color.white))
        } else {
            holder.binding.colorLayout.setBackgroundResource(R.drawable.stroke_bg_blue)
            holder.binding.sizeText.setTextColor(holder.itemView.context.resources.getColor(R.color.black))
        }

    }


    }