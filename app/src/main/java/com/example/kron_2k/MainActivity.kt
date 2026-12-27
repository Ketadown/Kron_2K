package com.example.kron_2k

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kron_2k.data.Kron2kDataBase
import com.example.kron_2k.data.Professional
import com.example.kron_2k.ui.components.EventDialog
import com.example.kron_2k.ui.components.KronBottomBar
import com.example.kron_2k.ui.components.KronTab
import com.example.kron_2k.ui.components.KronTopBar
import com.example.kron_2k.ui.components.ProfessionalDialog
import com.example.kron_2k.ui.screens.PlanningScreen
import com.example.kron_2k.ui.screens.ProfessionalsScreen
import com.example.kron_2k.ui.theme.KronCream
import com.example.kron_2k.ui.theme.Kron_2KTheme
import com.example.kron_2k.viewmodel.KronViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val db = Kron2kDataBase.getDatabase(applicationContext)
        val viewModel = KronViewModel(db.appDao())
        setContent {
            Kron_2KTheme {
                KronApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun KronApp(viewModel: KronViewModel) {
    val allProfessionals by viewModel.getAllProfessionals().collectAsState(initial = emptyList())
    var selectedProToEdit by remember { mutableStateOf<Professional?>(null) }
    var currentTab by remember { mutableStateOf(KronTab.ACCUEIL) }
    var showAddEventDialog by remember { mutableStateOf(false) }
    var showAddProDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = KronCream,
        topBar = { KronTopBar() }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = innerPadding.calculateTopPadding())
        ) {
            val contentModifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .padding(bottom = 64.dp)

            when (currentTab) {
                KronTab.ACCUEIL -> PlanningScreen(
                    viewModel = viewModel,
                    modifier = contentModifier
                )
                KronTab.PROFESSIONNELS -> ProfessionalsScreen(
                    viewModel = viewModel,
                    onAddProClick = { showAddProDialog = true },
                    onEditProClick = { pro -> selectedProToEdit = pro },
                    modifier = contentModifier
                )
            }

            Box(modifier = Modifier.align(Alignment.BottomCenter)) {
                KronBottomBar(
                    currentTab = currentTab,
                    onAddEventClick = { showAddEventDialog = true },
                    onSelectTab = { currentTab = it }
                )
            }
        }
    }

    if (showAddEventDialog) {
        EventDialog(
            professionals = allProfessionals,
            onDismiss = { showAddEventDialog = false },
            onSave = { newAppointment ->
                viewModel.insertAppointment(newAppointment)
                showAddEventDialog = false
            }
        )
    }

    if (showAddProDialog) {
        ProfessionalDialog(
            onDismiss = { showAddProDialog = false },
            onSave = { pro ->
                viewModel.insertProfessional(pro)
                showAddProDialog = false
            }
        )
    }

    selectedProToEdit?.let { pro ->
        ProfessionalDialog(
            professionalToEdit = pro,
            onDismiss = { selectedProToEdit = null },
            onSave = { updatedPro ->
                viewModel.updateProfessional(updatedPro)
                selectedProToEdit = null
            },
            onDelete = {
                viewModel.deleteProfessional(pro)
                selectedProToEdit = null
            }
        )
    }
}
