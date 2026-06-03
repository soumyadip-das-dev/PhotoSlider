package com.example.marvelslider

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MarvelAdapter(
    private val marvelList: ArrayList<MarvelModel>
) : RecyclerView.Adapter<MarvelAdapter.MarvelViewHolder>() {

    class MarvelViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val image =
            itemView.findViewById<ImageView>(R.id.marvelImage)

        val title =
            itemView.findViewById<TextView>(R.id.marvelTitle)

        val details =
            itemView.findViewById<TextView>(R.id.marvelDetails)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MarvelViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_marvel, parent, false)

        return MarvelViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: MarvelViewHolder,
        position: Int
    ) {

        val currentItem = marvelList[position]

        holder.image.setImageResource(currentItem.image)

        holder.title.text = currentItem.title

        holder.details.text = currentItem.details
    }

    override fun getItemCount(): Int {

        return marvelList.size
    }
}