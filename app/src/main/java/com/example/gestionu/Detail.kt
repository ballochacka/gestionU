package com.example.gestionu

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun EcranDetail(etudiant: Etudiant, onRetour: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(etudiant.prenom + " " + etudiant.nom, style = MaterialTheme.typography.headlineMedium)
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Ligne("Matricule", etudiant.matricule)
                Ligne("Filière", etudiant.filiere)
                Ligne("Niveau", etudiant.niveau)
                Ligne("Téléphone", etudiant.telephone)
            }
        }
        BoutonPrincipal("Retour", onRetour)
    }
}

@Composable
private fun Ligne(titre: String, valeur: String) {
    Text(titre, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
    Text(valeur, style = MaterialTheme.typography.bodyLarge)
    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
}