package com.example.gestionu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.gestionu.ui.theme.GestionUTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestionUTheme {
                Application()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Application() {
    val context = LocalContext.current
    var connecte by rememberSaveable { mutableStateOf(false) }
    var ecran by rememberSaveable { mutableStateOf("accueil") }
    var choisi by rememberSaveable { mutableStateOf("") }
    var etudiants by remember { mutableStateOf(Depot.charger(context)) }

    if (!connecte) {
        Scaffold { marge ->
            Box(modifier = Modifier.padding(marge)) {
                EcranConnexion { connecte = true }
            }
        }
        return
    }

    BackHandler(enabled = ecran != "accueil") { ecran = "accueil" }

    val ouvrirDetail: (String) -> Unit = { matricule ->
        choisi = matricule
        ecran = "detail"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("GestionU") },
                actions = {
                    TextButton(onClick = {
                        connecte = false
                        ecran = "accueil"
                    }) {
                        Text("Déconnexion", color = MaterialTheme.colorScheme.onPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = ecran == "accueil",
                    onClick = { ecran = "accueil" },
                    icon = { Text("🏠") },
                    label = { Text("Accueil") }
                )
                NavigationBarItem(
                    selected = ecran == "inscription",
                    onClick = { ecran = "inscription" },
                    icon = { Text("📝") },
                    label = { Text("Inscriptions") }
                )
                NavigationBarItem(
                    selected = ecran == "recherche",
                    onClick = { ecran = "recherche" },
                    icon = { Text("🔍") },
                    label = { Text("Recherche") }
                )
            }
        }
    ) { marge ->
        Box(modifier = Modifier.padding(marge)) {
            val etudiant = etudiants.find { it.matricule == choisi }
            if (ecran == "inscription") {
                EcranInscription(etudiants) { nouveau ->
                    etudiants = etudiants + nouveau
                    Depot.enregistrer(context, etudiants)
                    ouvrirDetail(nouveau.matricule)
                }
            } else if (ecran == "recherche") {
                EcranRecherche(etudiants, ouvrirDetail)
            } else if (ecran == "detail" && etudiant != null) {
                EcranDetail(etudiant) { ecran = "accueil" }
            } else {
                EcranAccueil(etudiants, ouvrirDetail)
            }
        }
    }
}