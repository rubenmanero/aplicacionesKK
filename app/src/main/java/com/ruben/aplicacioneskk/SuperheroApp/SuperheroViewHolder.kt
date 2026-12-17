package com.ruben.aplicacioneskk.SuperheroApp

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import coil3.load
import com.ruben.aplicacioneskk.databinding.ItemSuperheroBinding

class SuperheroViewHolder(view: View): RecyclerView.ViewHolder(view) {

    private val binding = ItemSuperheroBinding.bind(view)

    fun bind(superhero: SuperheroItemResponse) {
        binding.tvSuperheroName.text = superhero.superheroName
        binding.ivSuperhero.load(superhero.superheroImage.url)
    }
}