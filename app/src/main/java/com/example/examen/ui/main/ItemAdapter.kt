package com.example.examen.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.examen.data.model.Item
import com.example.examen.databinding.ItemPersonajeBinding
import com.squareup.picasso.Picasso
class ItemAdapter(
    // Lista actual que se está mostrando en el RecyclerView
    private var personajes: List<Item>,

    private val onClick: (Item) -> Unit,

    ) : RecyclerView.Adapter<ItemAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemPersonajeBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {

        val binding = ItemPersonajeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val personaje = personajes[position]

        holder.binding.tvNombre.text = personaje.name

        Picasso.get()
            .load(personaje.image)
            .placeholder(android.R.drawable.ic_menu_report_image)
            .error(android.R.drawable.stat_notify_error)
            .into(holder.binding.ivPersonaje)

        // Click normal
        holder.itemView.setOnClickListener {
            onClick(personaje)
        }

    }

    override fun getItemCount(): Int = personajes.size

    fun actualizarLista(nuevaLista: List<Item>) {
        personajes = nuevaLista

        notifyDataSetChanged()
    }
}