package com.example.examen.ui.main

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.examen.R
import com.example.examen.data.model.Item
import com.example.examen.data.network.ApiService
import com.example.examen.data.repository.ItemRepository
import com.example.examen.databinding.ActivityMainBinding
import com.example.examen.ui.detail.DetailActivity
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: ItemViewModel
    private lateinit var adapter: ItemAdapter

    // Lista completa cargada desde la API
    private var listaOriginal: List<Item> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inicializa el binding y carga el layout principal
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Recetas Rápidas: All"

        configurarRecyclerView()
        configurarViewModel()
        observarViewModel()
    }
    private fun configurarRecyclerView() {
        adapter = ItemAdapter(
            emptyList()
        ) { item ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("PERSONAJE_EXTRA", item)
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }
    private fun configurarViewModel() {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)
        val repository = ItemRepository(api)
        val factory = ItemViewModelFactory(repository)

        viewModel = ViewModelProvider(this, factory)[ItemViewModel::class.java]
    }

    private fun filtrarPorDificultad(dificultad: String) {
        val listaFiltrada = listaOriginal.filter {
            it.difficulty.equals(dificultad, ignoreCase = true)
        }

        adapter.actualizarLista(listaFiltrada)

        if (listaFiltrada.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.tvMensaje.visibility = View.VISIBLE
            binding.tvMensaje.text = "No hay recetas de nivel $dificultad"
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.tvMensaje.visibility = View.GONE
        }
    }

    private fun observarViewModel() {
        viewModel.personajes.observe(this) { lista ->

            listaOriginal = lista
            adapter.actualizarLista(lista)

        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(R.menu.menu_main, menu)

        menu?.findItem(R.id.action_todos)
        menu?.findItem(R.id.action_medium)
        menu?.findItem(R.id.action_easy)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Maneja los clics del menú superior
        return when (item.itemId) {
            R.id.action_easy -> {
                filtrarPorDificultad("Easy")
                setTitle("Recetas Rápidas: Easy")
                true
            }

            R.id.action_medium -> {
                filtrarPorDificultad("Medium")
                setTitle("Recetas Rápidas: Medium")
                true
            }

            R.id.action_todos -> {
                // Todas las recetas
                adapter.actualizarLista(listaOriginal)
                setTitle("Recetas Rápidas: All")
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}