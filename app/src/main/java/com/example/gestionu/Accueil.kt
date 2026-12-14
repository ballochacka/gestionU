package com.example.gestionu

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EcranAccueil(etudiants: List<Etudiant>, onDetail: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text("Bienvenue sur GestionU", style = MaterialTheme.typography.titleLarge)
                    Text("Étudiants inscrits : " + etudiants.size)
                }
            }
        }
        item {
            Text("Liste des étudiants", style = MaterialTheme.typography.titleMedium)
        }
        if (etudiants.isEmpty()) {
            item { Text("Aucun étudiant pour le moment.") }
        }
        items(etudiants) { e ->
            CarteEtudiant(e) { onDetail(e.matricule) }
        }
    }
}