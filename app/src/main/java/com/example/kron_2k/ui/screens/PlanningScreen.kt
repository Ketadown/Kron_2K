package com.example.kron_2k.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kron_2k.R
import com.example.kron_2k.ui.theme.KronCoral
import com.example.kron_2k.ui.theme.KronCream
import com.example.kron_2k.ui.theme.KronForest
import com.example.kron_2k.ui.theme.KronSageLabel
import com.example.kron_2k.ui.theme.KronTextDark
import com.example.kron_2k.viewmodel.KronViewModel
import java.util.Calendar
import java.util.Locale

private val MONTHS_FR = listOf(
    "Janvier", "Février", "Mars", "Avril", "Mai", "Juin",
    "Juillet", "Août", "Septembre", "Octobre", "Novembre", "Décembre"
)

@Composable
fun PlanningScreen(
    viewModel: KronViewModel,
    modifier: Modifier = Modifier
) {
    val today = remember { Calendar.getInstance() }
    var selectedYear by remember { mutableIntStateOf(today.get(Calendar.YEAR)) }
    var selectedMonth by remember { mutableIntStateOf(today.get(Calendar.MONTH)) }
    var selectedDay by remember { mutableIntStateOf(today.get(Calendar.DAY_OF_MONTH)) }

    val formattedDate = String.format(
        Locale.US,
        "%04d-%02d-%02d",
        selectedYear,
        selectedMonth + 1,
        selectedDay
    )

    val appointments by viewModel
        .getAppointmentWithProfessionalByDate(formattedDate)
        .collectAsState(initial = emptyList())

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 24.dp, end = 24.dp, top = 18.dp)
    ) {
        Text("CALENDRIER :", color = KronCoral, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))

        CalendarCard(
            year = selectedYear,
            month = selectedMonth,
            selectedDay = selectedDay,
            onYearChange = { selectedYear = it },
            onMonthChange = { selectedMonth = it },
            onDayChange = { selectedDay = it }
        )

        Spacer(Modifier.height(22.dp))

        Text("VOS RDV :", color = KronCoral, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))

        if (appointments.isEmpty()) {
            Box(Modifier.fillMaxWidth().padding(top = 24.dp), contentAlignment = Alignment.Center) {
                Text("Aucun rendez-vous prévu ce jour.", color = KronForest, fontSize = 14.sp)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 28.dp)
            ) {
                items(appointments, key = { it.appointment.idAppointment }) { item ->
                    RdvCard(
                        time = item.appointment.time,
                        professional = "${item.professional.firstName} ${item.professional.lastName} : ${item.professional.type.label}",
                        motif = item.appointment.title,
                        onDeleteClick = { viewModel.deleteAppointment(item.appointment) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CalendarCard(
    year: Int,
    month: Int,
    selectedDay: Int,
    onYearChange: (Int) -> Unit,
    onMonthChange: (Int) -> Unit,
    onDayChange: (Int) -> Unit
) {
    val years = (2025..2030).map { it.toString() }
    val cal = Calendar.getInstance().apply { set(year, month, 1) }
    val emptyBefore = cal.get(Calendar.DAY_OF_WEEK) - 1
    val totalDays = cal.getActualMaximum(Calendar.DAY_OF_MONTH)
    val weeks = (List(emptyBefore) { null } + (1..totalDays).toList()).chunked(7)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(KronForest)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            CalendarDropdown(MONTHS_FR[month], MONTHS_FR) { index -> onMonthChange(index) }
            Spacer(Modifier.width(10.dp))
            CalendarDropdown(year.toString(), years) { index -> onYearChange(2025 + index) }
        }

        Spacer(Modifier.height(12.dp))

        Row(Modifier.fillMaxWidth()) {
            listOf("Dim", "Lun", "Mar", "Mer", "Jeu", "Ven", "Sam").forEach { dayName ->
                Text(
                    text = dayName,
                    color = KronSageLabel.copy(alpha = 0.7f),
                    fontSize = 11.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        weeks.forEach { week ->
            Row(Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                for (i in 0 until 7) {
                    val day = week.getOrNull(i)
                    Box(Modifier.weight(1f).height(34.dp), contentAlignment = Alignment.Center) {
                        if (day != null) {
                            val isSelected = day == selectedDay
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(if (isSelected) KronCoral else Color.Transparent)
                                    .clickable { onDayChange(day) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = day.toString(),
                                    color = Color.White,
                                    fontSize = 13.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CalendarDropdown(
    label: String,
    options: List<String>,
    onSelectIndex: (Int) -> Unit
) {
    var open by remember { mutableStateOf(false) }

    Box {
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .clickable { open = true }
                .padding(horizontal = 6.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(" ⌄", color = KronCoral, fontSize = 16.sp)
        }
        DropdownMenu(expanded = open, onDismissRequest = { open = false }, containerColor = KronCream) {
            options.forEachIndexed { index, text ->
                DropdownMenuItem(
                    text = { Text(text, color = KronTextDark) },
                    onClick = {
                        onSelectIndex(index)
                        open = false
                    }
                )
            }
        }
    }
}

@Composable
fun RdvCard(
    time: String,
    professional: String,
    motif: String,
    onDeleteClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(KronForest)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(time, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(2.dp))
            Text(professional, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text(motif, color = KronSageLabel, fontSize = 12.sp)
        }
        Box(Modifier.width(2.dp).height(42.dp).background(KronCoral))
        Spacer(Modifier.width(8.dp))
        IconButton(onClick = onDeleteClick) {
            Icon(
                painter = painterResource(R.drawable.ic_lucide_calendar_x),
                contentDescription = "Supprimer le rendez-vous",
                tint = Color.White,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}
