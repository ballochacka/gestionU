package com.example.gestionu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun EcranAccueil(etudiants: List<Etudiant>, onDetail: (String) -> Unit) {
    val filieres = etudiants.map { it.filiere.lowercase() }.distinct().size

    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Degrade, MaterialTheme.shapes.large)
                    .padding(24.dp)
            ) {
                Text("Bonjour 👋", color = Color.White)
                Text(
                    "Tableau de bord",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(18.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(32.dp)) {
                    Statistique(etudiants.size, "Étudiants")
                    Statistique(filieres, "Filières")
                }
            }
        }
        item {
            Text("Mes étudiants", style = MaterialTheme.typography.titleLarge)
        }
        if (etudiants.isEmpty()) {
            item { Text("Aucun étudiant. Touchez Inscriptions pour commencer.") }
        }
        items(etudiants) { e ->
            CarteEtudiant(e) { onDetail(e.matricule) }
        }
    }
}

@Composable
private fun Statistique(nombre: Int, titre: String) {
    Column {
        Text(nombre.toString(), style = MaterialTheme.typography.headlineMedium, color = Color.White)
        Text(titre, color = Color.White)
    }
}