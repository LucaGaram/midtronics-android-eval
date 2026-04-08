package com.example.midtronicsandroideval.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.midtronicsandroideval.R

class CountryListItemAdapter(
    private val countries: List<String>,
    private val onItemClick: (String) -> Unit
) :
    RecyclerView.Adapter<CountryListItemAdapter.CountryListItemViewHolder>() {

    class CountryListItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val countryTextView: TextView = itemView.findViewById(R.id.country_list_item)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CountryListItemViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.country_list_item, parent, false)
        return CountryListItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: CountryListItemViewHolder, position: Int) {
        holder.countryTextView.text = countries[position]
        holder.countryTextView.setOnClickListener { onItemClick(countries[position]) }
    }

    override fun getItemCount(): Int = countries.size
}