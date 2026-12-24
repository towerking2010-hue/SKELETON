package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Storage
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.FeedCard
import com.example.data.model.LanguageSetting
import com.example.ui.theme.CyanNeon
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceElevated
import com.example.ui.theme.SilverDim
import com.example.ui.theme.SilverMuted
import com.example.ui.theme.SilverText

@Composable
fun DashboardScreen(
  cards: List<FeedCard>,
  savedCount: Int,
  dueReviewCount: Int,
  currentLanguage: LanguageSetting,
  onOpenFeed: () -> Unit,
  onOpenCore: () -> Unit,
  onOpenVault: () -> Unit,
  onOpenDrawer: () -> Unit,
  onContinueCard: (String) -> Unit
) {
  val featured = cards.firstOrNull()
  val sinhala = currentLanguage == LanguageSetting.SINHALA
  Column(
    Modifier.fillMaxSize().background(ObsidianBg).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 18.dp),
    verticalArrangement = Arrangement.spacedBy(22.dp)
  ) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
      Column {
        Text("YOUR KNOWLEDGE SYSTEM", color = CyanNeon, fontFamily = FontFamily.Monospace, fontSize = 9.sp, letterSpacing = 1.6.sp)
        Text(if (sinhala) "ආයුබෝවන්" else "Good to see you.", color = SilverText, fontSize = 25.sp, fontWeight = FontWeight.SemiBold)
      }
      Box(Modifier.size(40.dp).clip(RoundedCornerShape(7.dp)).background(ObsidianSurfaceElevated).border(1.dp, ObsidianBorder, RoundedCornerShape(7.dp)).clickable(onClick = onOpenDrawer), contentAlignment = Alignment.Center) {
        Icon(Icons.Filled.MenuBook, contentDescription = "Open systems", tint = CyanNeon)
      }
    }
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(Color(0xFF0D1B21)).border(1.dp, Color(0xFF25443F), RoundedCornerShape(8.dp)).padding(18.dp)) {
      Text("SYSTEM ONLINE  ·  LOCAL MODE", color = CyanNeon, fontSize = 8.sp, fontFamily = FontFamily.Monospace, letterSpacing = 1.3.sp)
      Spacer(Modifier.height(15.dp))
      Text(if (sinhala) "අලුත් අදහසකට ඉඩක් දෙන්න." else "Make room for\nbetter thinking.", color = SilverText, fontSize = 29.sp, lineHeight = 34.sp, fontWeight = FontWeight.SemiBold)
      Spacer(Modifier.height(8.dp))
      Text(if (sinhala) "කුඩා දැනුම් කොටසකින් අද ආරම්භ කරන්න." else "Discover one useful idea. Follow the curiosity wherever it leads.", color = SilverMuted, fontSize = 12.sp, lineHeight = 18.sp)
      Spacer(Modifier.height(17.dp))
      Row(Modifier.fillMaxWidth().clickable(onClick = onOpenFeed), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(if (sinhala) "දැනුම සොයන්න" else "ENTER THE KNOWLEDGE FEED", color = CyanNeon, fontSize = 9.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
        Box(Modifier.size(35.dp).clip(RoundedCornerShape(50)).background(CyanNeon), contentAlignment = Alignment.Center) {
          Icon(Icons.Filled.PlayArrow, contentDescription = "Open feed", tint = ObsidianBg)
        }
      }
    }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Text(if (sinhala) "නැවත ආරම්භ කරන්න" else "PICK UP WHERE YOU LEFT OFF", color = SilverMuted, fontSize = 9.sp, fontFamily = FontFamily.Monospace, letterSpacing = 1.2.sp)
      if (featured != null) {
        Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(ObsidianSurface).border(1.dp, ObsidianBorder, RoundedCornerShape(6.dp)).clickable { onContinueCard(featured.id) }.padding(13.dp), verticalAlignment = Alignment.CenterVertically) {
          Box(Modifier.size(66.dp).clip(RoundedCornerShape(4.dp)).background(Color(0xFF12302D)), contentAlignment = Alignment.Center) { Text("◎", color = CyanNeon, fontSize = 38.sp) }
          Column(Modifier.weight(1f).padding(start = 12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(featured.branchDomain.uppercase(), color = CyanNeon, fontSize = 8.sp, fontFamily = FontFamily.Monospace)
            Text(featured.title, color = SilverText, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, maxLines = 2)
            Text(if (sinhala) "දිගටම ඉගෙන ගන්න" else "CONTINUE EXPLORING  →", color = SilverMuted, fontSize = 8.sp, fontFamily = FontFamily.Monospace)
          }
        }
      } else {
        Text(if (sinhala) "ඔබේ දැනුම් පුස්තකාලය සූදානම් වෙමින් පවතී." else "Your first discoveries will appear here.", color = SilverDim, fontSize = 12.sp)
      }
    }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
      Text(if (sinhala) "ඔබේ පද්ධති" else "YOUR SYSTEMS", color = SilverMuted, fontSize = 9.sp, fontFamily = FontFamily.Monospace, letterSpacing = 1.2.sp)
      HomeMetric("DISCOVERIES", cards.size.toString(), Icons.Filled.School, onOpenFeed)
      HomeMetric("SAVED KNOWLEDGE", savedCount.toString(), Icons.Filled.Bookmark, onOpenVault)
      HomeMetric("READY TO REVIEW", dueReviewCount.toString(), Icons.Filled.Storage, onOpenCore)
    }
  }
}

@Composable
private fun HomeMetric(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
  Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(5.dp)).background(ObsidianSurface).border(1.dp, ObsidianBorder, RoundedCornerShape(5.dp)).clickable(onClick = onClick).padding(horizontal = 13.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
    Icon(icon, contentDescription = null, tint = CyanNeon, modifier = Modifier.size(19.dp))
    Text(label, color = SilverMuted, fontSize = 9.sp, fontFamily = FontFamily.Monospace, modifier = Modifier.weight(1f).padding(start = 11.dp))
    Text(value, color = SilverText, fontSize = 16.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
  }
}
