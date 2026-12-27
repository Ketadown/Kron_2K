package com.example.kron_2k.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kron_2k.R
import com.example.kron_2k.ui.theme.KronCoral
import com.example.kron_2k.ui.theme.KronForest

enum class KronTab {
    ACCUEIL,
    PROFESSIONNELS
}

@Composable
fun KronTopBar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(KronForest)
            .statusBarsPadding()
            .height(68.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.logo_kron2k),
            contentDescription = "Logo Kron 2K",
            contentScale = ContentScale.Fit,
            modifier = Modifier.width(124.dp).height(48.dp)
        )
    }
}

@Composable
fun KronBottomBar(
    currentTab: KronTab,
    onAddEventClick: () -> Unit,
    onSelectTab: (KronTab) -> Unit
) {
    Box(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .background(KronForest)
                .navigationBarsPadding()
                .height(64.dp)
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 12.dp)
                .padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            NavbarItem("PLANNING", R.drawable.ic_lucide_plus, false, onAddEventClick, Modifier.weight(1f))
            NavbarItem("ACCUEIL", R.drawable.ic_lucide_house, currentTab == KronTab.ACCUEIL, { onSelectTab(KronTab.ACCUEIL) }, Modifier.weight(1f))
            NavbarItem("PROFESSIONNELS", R.drawable.ic_lucide_user_stethoscope, currentTab == KronTab.PROFESSIONNELS, { onSelectTab(KronTab.PROFESSIONNELS) }, Modifier.weight(1f))
        }
    }
}

@Composable
private fun NavbarItem(
    label: String,
    @DrawableRes iconRes: Int,
    isActive: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .offset(y = (-8).dp)
                .size(48.dp)
                .clip(CircleShape)
                .background(if (isActive) KronForest else Color.Transparent)
                .padding(4.dp)
                .clip(CircleShape)
                .background(KronCoral),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(22.dp)
            )
        }
        Spacer(Modifier.height(2.dp))
        Text(label, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold, maxLines = 1)
    }
}
