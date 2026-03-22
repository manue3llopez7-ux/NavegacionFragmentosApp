package com.example.navegacionfragmentosapp

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaFragment : Fragment(R.layout.fragment_lista) { // Usamos el constructor para inflar el layout

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Datos de prueba (Aquí puedes poner lo que quieras mostrar)
        val listaDeItems = mutableListOf<MiDatos>()
        for (i in 1..10) {
            listaDeItems.add(MiDatos("Elemento $i", "Descripción del item $i", R.drawable.ic_launcher_foreground))
        }

        // 2. Configurar el RecyclerView
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewLista)
        recyclerView.layoutManager = LinearLayoutManager(context)

        // 3. Conectar el Adapter (Asegúrate de tener la clase CustomAdapter creada)
        val adapter = CustomAdapter(listaDeItems)
        recyclerView.adapter = adapter
    }
}