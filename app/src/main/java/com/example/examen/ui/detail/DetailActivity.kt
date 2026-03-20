package com.example.examen.ui.detail

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.examen.data.model.Item
import com.example.examen.databinding.ActivityDetailBinding
import com.squareup.picasso.Picasso

class DetailActivity : AppCompatActivity() {
       private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Se recupera objeto Parcelable desde la MainActivity
        val personaje = intent.getParcelableExtra<Item>("PERSONAJE_EXTRA")

        personaje?.let {
            title = it.name

            Picasso.get().load(it.image).into(binding.ivRecetaImagen)

            binding.tvNombreDetalle.text = it.name
            binding.tvDificultad.text = "Dificultad: ${it.difficulty}"
            binding.tvCuisine.text = "Cocina: ${it.cuisine}"
            binding.tvPrepTime.text = "Preparation Time: ${it.prepTimeMinutes} min"
            binding.tvCookTime.text = "Cooking Time: ${it.cookTimeMinutes} min"

            binding.tvIngredientes.text =
                "Ingredientes:\n" + it.ingredients.joinToString("\n") { "- $it" }

            binding.tvInstrucciones.text =
                "Instrucciones:\n" + it.instructions.joinToString("\n") { "- $it" }
        }
    }
}