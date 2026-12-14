package com.example.gestionu

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

data class Etudiant(
    val matricule: String,
    val nom: String,
    val prenom: String,
    val filiere: String,
    val niveau: String,
    val telephone: String
)

object Depot {
    fun charger(context: Context): List<Etudiant> {
        val prefs = context.getSharedPreferences("gestionu", Context.MODE_PRIVATE)
        val tableau = JSONArray(prefs.getString("etudiants", "[]"))
        val liste = mutableListOf<Etudiant>()
        for (i in 0 until tableau.length()) {
            val o = tableau.getJSONObject(i)
            liste.add(
                Etudiant(
                    o.getString("matricule"),
                    o.getString("nom"),
                    o.getString("prenom"),
                    o.getString("filiere"),
                    o.getString("niveau"),
                    o.getString("telephone")
                )
            )
        }
        return liste
    }

    fun enregistrer(context: Context, liste: List<Etudiant>) {
        val tableau = JSONArray()
        for (e in liste) {
            val o = JSONObject()
            o.put("matricule", e.matricule)
            o.put("nom", e.nom)
            o.put("prenom", e.prenom)
            o.put("filiere", e.filiere)
            o.put("niveau", e.niveau)
            o.put("telephone", e.telephone)
            tableau.put(o)
        }
        context.getSharedPreferences("gestionu", Context.MODE_PRIVATE)
            .edit()
            .putString("etudiants", tableau.toString())
            .apply()
    }
}