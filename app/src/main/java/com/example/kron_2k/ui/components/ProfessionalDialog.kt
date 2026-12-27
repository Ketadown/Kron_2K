package com.example.kron_2k.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.kron_2k.R
import com.example.kron_2k.data.Professional
import com.example.kron_2k.data.ProfessionalType
import com.example.kron_2k.ui.theme.KronCoral
import com.example.kron_2k.ui.theme.KronForest

@Composable
fun ProfessionalDialog(
    professionalToEdit: Professional? = null,
    onDismiss: () -> Unit,
    onSave: (Professional) -> Unit,
    onDelete: () -> Unit = {}
) {
    val isEditMode = professionalToEdit != null
    var firstName by remember { mutableStateOf(professionalToEdit?.firstName ?: "") }
    var lastName by remember { mutableStateOf(professionalToEdit?.lastName ?: "") }
    var selectedType by remember { mutableStateOf(professionalToEdit?.type ?: ProfessionalType.GENERAL_PRACTITIONER) }
    var phone by remember { mutableStateOf(professionalToEdit?.phone ?: "") }
    var email by remember { mutableStateOf(professionalToEdit?.email ?: "") }
    var address by remember { mutableStateOf(professionalToEdit?.address ?: "") }
    var city by remember { mutableStateOf(professionalToEdit?.city ?: "") }
    var postalCode by remember { mutableStateOf(professionalToEdit?.postalCode ?: "") }

    val roleLabels = ProfessionalType.entries.map { it.label }

    Dialog(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(KronForest)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            DialogHeader("PROFESSIONNEL :", onDismiss)
            Spacer(Modifier.height(16.dp))

            SectionTitle("IDENTITÉ :")
            FormLabel("Prénom")
            KronTextField(firstName, { firstName = it }, "Prénom")
            Spacer(Modifier.height(8.dp))

            FormLabel("Nom")
            KronTextField(lastName, { lastName = it }, "Nom")
            Spacer(Modifier.height(8.dp))

            FormLabel("Rôle")
            KronDropdown(selectedType.label, roleLabels) { chosenLabel ->
                selectedType = ProfessionalType.entries.first { it.label == chosenLabel }
            }

            Spacer(Modifier.height(16.dp))

            SectionTitle("CONTACT :")
            FormLabel("Téléphone")
            KronTextField(phone, { phone = it }, "0612345678")
            Spacer(Modifier.height(8.dp))

            FormLabel("E-mail")
            KronTextField(email, { email = it }, "user@gmail.com")

            Spacer(Modifier.height(16.dp))

            SectionTitle("LOCALISATION :")
            FormLabel("Adresse postale")
            KronTextField(address, { address = it }, "1 Rue de Jean Jaurès")
            Spacer(Modifier.height(8.dp))

            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(Modifier.weight(1f)) {
                    FormLabel("Ville")
                    KronTextField(city, { city = it }, "Toulouse")
                }
                Column(Modifier.weight(1f)) {
                    FormLabel("Code postal")
                    KronTextField(postalCode, { postalCode = it }, "31000")
                }
            }

            val handleSave = {
                if (
                    firstName.isNotBlank() &&
                    lastName.isNotBlank() &&
                    phone.isNotBlank() &&
                    email.isNotBlank() &&
                    address.isNotBlank() &&
                    city.isNotBlank() &&
                    postalCode.isNotBlank()
                ) {
                    val pro = Professional(
                        id = professionalToEdit?.id ?: 0,
                        firstName = firstName,
                        lastName = lastName,
                        phone = phone,
                        email = email,
                        address = address,
                        city = city,
                        postalCode = postalCode,
                        type = selectedType,
                    )
                    onSave(pro)
                }
            }



            Spacer(Modifier.height(20.dp))

            if (!isEditMode) {
                Button(
                    onClick = handleSave,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = KronCoral)
                ) {
                    Text("ENREGISTRER", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(Modifier.width(8.dp))
                    Icon(painterResource(R.drawable.ic_lucide_user_check), null, tint = Color.White, modifier = Modifier.size(20.dp))
                }
            } else {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = handleSave,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp),
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = KronCoral),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("ENREGISTRER", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(Modifier.width(4.dp))
                        Icon(painterResource(R.drawable.ic_lucide_user_check), null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }

                    OutlinedButton(
                        onClick = onDelete,
                        modifier = Modifier
                            .weight(1f)
                            .height(46.dp),
                        shape = RoundedCornerShape(24.dp),
                        border = BorderStroke(2.dp, KronCoral),
                        contentPadding = PaddingValues(horizontal = 8.dp)
                    ) {
                        Text("SUPPRIMER", color = KronCoral, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                        Spacer(Modifier.width(4.dp))
                        Icon(painterResource(R.drawable.ic_lucide_user_x), null, tint = KronCoral, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        color = Color.White,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}
