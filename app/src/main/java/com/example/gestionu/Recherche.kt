package com.example.gestionu

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EcranRecherche(etudiants: List<Etudiant>, onDetail: (String) -> Unit) {
    var texte by rememberSaveable { mutableStateOf("") }
    val resultats = etudiants.filter { e ->
        val tout = e.matricule + " " + e.prenom + " " + e.nom + " " + e.filiere
        tout.contains(texte.trim(), ignoreCase = true)
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Champ(texte, { texte = it }, "Nom, matricule ou filière")
        if (resultats.isEmpty()) {
            Text("Aucun résultat.")
        }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(resultats) { e ->
                CarteEtudiant(e) { onDetail(e.matricule) }
            }
        }
    }
}