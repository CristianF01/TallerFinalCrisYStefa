package com.example.tallerfinal.utils

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

data class EntradaJson(
    val titulo: String,
    val contenido: String,
    val fecha: String
)

fun leerJsonDesdeAssets(context: Context, fileName: String = "entradas.json"): List<EntradaJson> {
    val jsonString = context.assets.open(fileName).bufferedReader().use { it.readText() }
    val gson = Gson()
    val listType = object : TypeToken<List<EntradaJson>>() {}.type
    return gson.fromJson(jsonString, listType)
}
