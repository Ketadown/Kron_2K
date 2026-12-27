package com.example.kron_2k.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.kron_2k.data.Appointment
import com.example.kron_2k.data.Professional
import com.example.kron_2k.ui.theme.KronCoral
import com.example.kron_2k.ui.theme.KronCream
import com.example.kron_2k.ui.theme.KronFontFamily
import com.example.kron_2k.ui.theme.KronForest
import com.example.kron_2k.ui.theme.KronSageLabel
import com.example.kron_2k.ui.theme.KronTextDark
import com.example.kron_2k.ui.theme.KronTextMuted
import java.util.Calendar
import java.util.Locale

@Composable
fun EventDialog(
    professionals: List<Professional>,
    onDismiss: () -> Unit,
    onSave: (Appointment) -> Unit
) {
    val today = remember { Calendar.getInstance() }
    val todayIso = remember {
        String.format(
            Locale.US,
            "%04d-%02d-%02d",
            today.get(Calendar.YEAR),
            today.get(Calendar.MONTH) + 1,
            today.get(Calendar.DAY_OF_MONTH)
        )
    }

    var motif by remember { mutableStateOf("") }
    var selectedPro by remember(professionals) { mutableStateOf(professionals.firstOrNull()) }
    var date by remember { mutableStateOf(todayIso) }
    var time by remember { mutableStateOf("09:00") }

    val proLabels = professionals.map { "${it.firstName} ${it.lastName} — ${it.type.label}" }
    val selectedLabel = selectedPro?.let { "${it.firstName} ${it.lastName} — ${it.type.label}" }
        ?: "Aucun professionnel"

    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(KronForest)
                .padding(20.dp)
        ) {
            DialogHeader("ÉVÈNEMENT :", onDismiss)
            Spacer(Modifier.height(16.dp))

            FormLabel("Motif")
            KronTextField(motif, { motif = it }, "Présentation produit")
            Spacer(Modifier.height(12.dp))

            FormLabel("Professionnel")
            KronDropdown(selectedLabel, proLabels) { chosenLabel ->
                selectedPro = professionals.firstOrNull {
                    "${it.firstName} ${it.lastName} — ${it.type.label}" == chosenLabel
                }
            }
            Spacer(Modifier.height(12.dp))

            FormLabel("Date & heure")
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                KronTextField(date, { date = it }, "YYYY-MM-DD", Modifier.weight(0.6f))
                KronTextField(time, { time = it }, "HH:mm", Modifier.weight(0.4f))
            }

            val handleSave = {
                val pro = selectedPro
                if (pro != null && motif.isNotBlank() && date.isNotBlank() && time.isNotBlank()) {
                    val appointment = Appointment(
                        title = motif,
                        time = time,
                        date = date,
                        idPro = pro.id
                    )
                    onSave(appointment)
                }
            }

            Spacer(Modifier.height(22.dp))

            Button(
                onClick = handleSave,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = KronCoral)
            ) {
                Text("ENREGISTRER", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(20.dp))
            }
        }
    }
}

@Composable
fun DialogHeader(title: String, onDismiss: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, color = KronCoral, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(8.dp))
                .border(2.dp, Color.White, RoundedCornerShape(8.dp))
                .clickable { onDismiss() },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Close, "Fermer", tint = Color.White, modifier = Modifier.size(20.dp))
        }
    }
}

@Composable
fun FormLabel(text: String) {
    Text(
        text = text,
        color = KronSageLabel,
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        modifier = Modifier.padding(bottom = 5.dp)
    )
}

@Composable
fun KronTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(38.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(KronCream)
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        if (value.isEmpty()) {
            Text(placeholder, color = KronTextMuted, fontSize = 14.sp)
        }
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            textStyle = TextStyle(color = KronTextDark, fontSize = 14.sp, fontFamily = KronFontFamily),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun KronDropdown(
    selectedText: String,
    options: List<String>,
    onSelect: (String) -> Unit
) {
    var open by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(38.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(KronCream)
                .clickable { open = true }
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(selectedText, color = KronTextDark, fontSize = 14.sp)
            Icon(Icons.Default.KeyboardArrowDown, "Choisir", tint = KronCoral)
        }

        DropdownMenu(
            expanded = open,
            onDismissRequest = { open = false },
            containerColor = KronCream
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option, color = KronTextDark) },
                    onClick = {
                        onSelect(option)
                        open = false
                    }
                )
            }
        }
    }
}
