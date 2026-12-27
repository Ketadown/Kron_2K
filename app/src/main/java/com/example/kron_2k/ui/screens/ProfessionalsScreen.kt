package com.example.kron_2k.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kron_2k.R
import com.example.kron_2k.data.Professional
import com.example.kron_2k.ui.theme.KronCoral
import com.example.kron_2k.ui.theme.KronCreamLight
import com.example.kron_2k.ui.theme.KronFontFamily
import com.example.kron_2k.ui.theme.KronForest
import com.example.kron_2k.ui.theme.KronSageLabel
import com.example.kron_2k.ui.theme.KronTextDark
import com.example.kron_2k.ui.theme.KronTextMuted
import com.example.kron_2k.viewmodel.KronViewModel

@Composable
fun ProfessionalsScreen(
    viewModel: KronViewModel,
    onAddProClick: () -> Unit,
    onEditProClick: (Professional) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }

    val pros by viewModel
        .getProfessionalByCityOrPostalCode(searchQuery)
        .collectAsState(initial = emptyList())

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(start = 24.dp, end = 24.dp, top = 18.dp)
    ) {
        Text("RECHERCHER :", color = KronCoral, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(KronCreamLight)
                .border(1.5.dp, KronForest.copy(alpha = 0.25f), RoundedCornerShape(14.dp))
                .padding(start = 16.dp, end = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                if (searchQuery.isEmpty()) {
                    Text("Ville ou code postal...", color = KronTextMuted, fontSize = 14.sp)
                }
                BasicTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    singleLine = true,
                    textStyle = TextStyle(color = KronTextDark, fontSize = 14.sp, fontFamily = KronFontFamily),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Box(Modifier.width(2.dp).height(22.dp).background(KronCoral))

            IconButton(onClick = {}) {
                Icon(painterResource(R.drawable.ic_lucide_user_search), "Rechercher", tint = KronForest, modifier = Modifier.size(22.dp))
            }
            IconButton(onClick = onAddProClick) {
                Icon(painterResource(R.drawable.ic_lucide_user_plus), "Ajouter", tint = KronForest, modifier = Modifier.size(22.dp))
            }
        }

        Spacer(Modifier.height(24.dp))

        Text("RÉSULTATS :", color = KronCoral, fontSize = 19.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))

        if (pros.isEmpty()) {
            Box(Modifier.fillMaxWidth().padding(top = 24.dp), contentAlignment = Alignment.Center) {
                Text("Aucun professionnel trouvé.", color = KronForest, fontSize = 14.sp)
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 28.dp)
            ) {
                items(pros, key = { it.id }) { pro ->
                    ProCard(
                        title = "${pro.firstName} ${pro.lastName} : ${pro.type.label}",
                        location = "${pro.postalCode} - ${pro.city}",
                        onEditClick = { onEditProClick(pro) }
                    )
                }
            }
        }
    }
}

@Composable
fun ProCard(
    title: String,
    location: String,
    onEditClick: () -> Unit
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
            Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(2.dp))
            Text(location, color = KronSageLabel, fontSize = 12.sp)
        }
        Box(Modifier.width(2.dp).height(36.dp).background(KronCoral))
        Spacer(Modifier.width(8.dp))
        IconButton(onClick = onEditClick) {
            Icon(
                painter = painterResource(R.drawable.ic_lucide_user_pen),
                contentDescription = "Modifier",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
