package com.example.gestionu

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun EcranInscription(etudiants: List<Etudiant>, onAjouter: (Etudiant) -> Unit) {
    var matricule by rememberSaveable { mutableStateOf("") }
    var nom by rememberSaveable { mutableStateOf("") }
    var prenom by rememberSaveable { mutableStateOf("") }
    var filiere by rememberSaveable { mutableStateOf("") }
    var niveau by rememberSaveable { mutableStateOf("") }
    var telephone by rememberSaveable { mutableStateOf("") }
    var erreur by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Nouvel étudiant", style = MaterialTheme.typography.titleLarge)
        Champ(matricule, { matricule = it }, "Matricule")
        Champ(nom, { nom = it }, "Nom")
        Champ(prenom, { prenom = it }, "Prénom")
        Champ(filiere, { filiere = it }, "Filière")
        Champ(niveau, { niveau = it }, "Niveau (ex : Licence 1)")
        Champ(telephone, { telephone = it }, "Téléphone", KeyboardType.Phone)
        if (erreur.isNotEmpty()) {
            Text(erreur, color = MaterialTheme.colorScheme.error)
        }
        BoutonPrincipal("Inscrire") {
            val champs = listOf(matricule, nom, prenom, filiere, niveau, telephone)
            if (champs.any { it.isBlank() }) {
                erreur = "Veuillez remplir tous les champs"
            } else if (etudiants.any { it.matricule.equals(matricule.trim(), ignoreCase = true) }) {
                erreur = "Ce matricule existe déjà"
            } else {
                onAjouter(
                    Etudiant(
                        matricule.trim(), nom.trim(), prenom.trim(),
                        filiere.trim(), niveau.trim(), telephone.trim()
                    )
                )
            }
        }
    }
}