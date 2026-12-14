package com.example.gestionu

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun EcranConnexion(onConnecte: () -> Unit) {
    var identifiant by rememberSaveable { mutableStateOf("") }
    var motDePasse by rememberSaveable { mutableStateOf("") }
    var erreur by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Degrade)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🎓", style = MaterialTheme.typography.headlineMedium)
        Text("GestionU", style = MaterialTheme.typography.headlineMedium, color = Color.White)
        Text("Votre université dans la poche", color = Color.White)
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("Connexion", style = MaterialTheme.typography.titleLarge)
                Champ(identifiant, { identifiant = it }, "Identifiant")
                Champ(motDePasse, { motDePasse = it }, "Mot de passe", KeyboardType.Password, true)
                if (erreur.isNotEmpty()) {
                    Text(erreur, color = MaterialTheme.colorScheme.error)
                }
                BoutonPrincipal("Se connecter") {
                    if (identifiant.trim() == "admin" && motDePasse == "1234") {
                        onConnecte()
                    } else {
                        erreur = "Identifiant ou mot de passe incorrect"
                    }
                }
            }
        }
    }
}