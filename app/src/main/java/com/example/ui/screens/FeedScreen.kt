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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.FeedCard
import com.example.data.model.GhostChallenge
import com.example.data.model.LanguageSetting
import com.example.data.model.LearningSubject
import com.example.ui.theme.AmberAccent
import com.example.ui.theme.CyanNeon
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.ObsidianBorder
import com.example.ui.theme.ObsidianSurface
import com.example.ui.theme.ObsidianSurfaceElevated
import com.example.ui.theme.SilverDim
import com.example.ui.theme.SilverMuted
import com.example.ui.theme.SilverText

@Composable
fun FeedScreen(
  cards: List<FeedCard>,
  ghostChallenges: List<GhostChallenge>,
  currentLanguage: LanguageSetting,
  cringeFilterEnabled: Boolean,
  onAskDeepDive: (String) -> Unit,
  onToggleSave: (FeedCard) -> Unit,
  onTriggerGhostChallenge: () -> Unit,
  onAnswerGhostChallenge: (GhostChallenge, String) -> Unit,
  onOpenHome: () -> Unit = {},
  onOpenCore: () -> Unit = {},
  onOpenVault: () -> Unit = {},
  onOpenDrawer: () -> Unit = {},
  modifier: Modifier = Modifier
) {
  var selectedSubject by remember { mutableStateOf(LearningSubject.ALL) }
  var challengeAnswer by remember { mutableStateOf("") }
  val pending = ghostChallenges.firstOrNull { it.status == "PENDING" }
  val visible = cards.filter { selectedSubject.matches(it) }
  val pager = rememberPagerState(pageCount = { visible.size })
  LaunchedEffect(selectedSubject, visible.size) { if (visible.isNotEmpty()) pager.scrollToPage(0) }

  Box(modifier.fillMaxSize().background(ObsidianBg).testTag("discovery_fullscreen_pager")) {
    if (visible.isNotEmpty()) {
      VerticalPager(state = pager, modifier = Modifier.fillMaxSize(), pageSpacing = 0.dp) { index ->
        ReelsCard(
          card = visible[index],
          index = index,
          total = visible.size,
          language = currentLanguage,
          onSave = { onToggleSave(visible[index]) },
          onAsk = { onAskDeepDive(visible[index].id) }
        )
      }
    } else {
      Column(Modifier.fillMaxSize().padding(28.dp), verticalArrangement = Arrangement.Center) {
        Text(if (currentLanguage == LanguageSetting.SINHALA) "තවමත් අදහස් නොමැත" else "Your next idea is waiting.", color = SilverText, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.height(9.dp))
        Text(if (currentLanguage == LanguageSetting.SINHALA) "CORE සමඟ මාතෘකාවක් ගවේෂණය කරන්න." else "Explore a topic with CORE and it will appear in your feed.", color = SilverMuted, fontSize = 13.sp)
        Spacer(Modifier.height(15.dp))
        ElevatedButton(onClick = onOpenCore, colors = ButtonDefaults.elevatedButtonColors(containerColor = CyanNeon, contentColor = ObsidianBg)) { Text("OPEN CORE") }
      }
    }

    Column(Modifier.align(Alignment.TopStart).fillMaxWidth().padding(top = 8.dp)) {
      Row(Modifier.fillMaxWidth().padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Text("SKELETON", color = SilverText, fontSize = 12.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Black, letterSpacing = 1.5.sp)
          Spacer(Modifier.width(7.dp))
          Text("DISCOVER", color = CyanNeon, fontSize = 8.sp, fontFamily = FontFamily.Monospace, letterSpacing = 1.sp)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
          IconButton(onClick = onOpenHome, modifier = Modifier.size(38.dp).testTag("reels_home_button")) { Icon(Icons.Filled.Home, contentDescription = "Home dashboard", tint = SilverText) }
          IconButton(onClick = onOpenDrawer, modifier = Modifier.size(38.dp).testTag("reels_menu_button")) { Icon(Icons.Filled.Menu, contentDescription = "Open systems", tint = SilverText) }
        }
      }
      LazyRow(Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, top = 3.dp), horizontalArrangement = Arrangement.spacedBy(7.dp)) {
        items(LearningSubject.values().toList(), key = { it.name }) { subject ->
          val chosen = subject == selectedSubject
          Box(Modifier.clip(RoundedCornerShape(20.dp)).background(if (chosen) CyanNeon.copy(alpha = .18f) else Color(0x990A1118)).border(1.dp, if (chosen) CyanNeon else ObsidianBorder, RoundedCornerShape(20.dp)).clickable { selectedSubject = subject }.padding(horizontal = 11.dp, vertical = 7.dp)) {
            Text(subject.label, color = if (chosen) CyanNeon else SilverMuted, fontSize = 9.sp, fontWeight = if (chosen) FontWeight.Bold else FontWeight.Medium)
          }
        }
      }
    }

    Row(Modifier.align(Alignment.BottomCenter).fillMaxWidth().navigationBarsPadding().padding(horizontal = 12.dp, vertical = 9.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
      Text(if (currentLanguage == LanguageSetting.SINHALA) "සොයාගැනීම් " + (pager.currentPage + 1) + "/" + visible.size else "IDEA " + (if (visible.isEmpty()) 0 else pager.currentPage + 1) + " / " + visible.size, color = SilverMuted, fontSize = 8.sp, fontFamily = FontFamily.Monospace)
      Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = onOpenCore, modifier = Modifier.size(40.dp).clip(CircleShape).background(Color(0xCC101D25))) { Icon(Icons.Filled.Psychology, contentDescription = "Ask CORE", tint = CyanNeon) }
        IconButton(onClick = onOpenVault, modifier = Modifier.size(40.dp).clip(CircleShape).background(Color(0xCC101D25))) { Icon(Icons.Filled.Bookmark, contentDescription = "Vault", tint = SilverText) }
      }
    }

    if (pending != null) {
      Row(Modifier.align(Alignment.BottomCenter).padding(bottom = 65.dp).clip(RoundedCornerShape(7.dp)).background(Color(0xF0191222)).border(1.dp, AmberAccent, RoundedCornerShape(7.dp)).padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(pending.promptQuestion, color = SilverText, fontSize = 10.sp, maxLines = 2, overflow = TextOverflow.Ellipsis, modifier = Modifier.weight(1f))
        Spacer(Modifier.width(8.dp))
        BasicTextField(value = challengeAnswer, onValueChange = { challengeAnswer = it }, modifier = Modifier.width(90.dp).background(ObsidianSurfaceElevated).padding(7.dp).testTag("ghost_answer_input"), textStyle = TextStyle(color = SilverText, fontSize = 10.sp), cursorBrush = SolidColor(AmberAccent))
        Text("CHECK", color = AmberAccent, fontSize = 9.sp, fontFamily = FontFamily.Monospace, modifier = Modifier.clickable { if (challengeAnswer.isNotBlank()) { onAnswerGhostChallenge(pending, challengeAnswer.trim()); challengeAnswer = "" } }.padding(7.dp))
      }
    }
  }
}

@Composable
private fun ReelsCard(card: FeedCard, index: Int, total: Int, language: LanguageSetting, onSave: () -> Unit, onAsk: () -> Unit) {
  Box(Modifier.fillMaxSize().background(ObsidianBg)) {
    Box(Modifier.fillMaxWidth().height(300.dp).background(Color(0xFF0D2929)).align(Alignment.TopCenter))
    Column(Modifier.fillMaxSize().padding(start = 22.dp, end = 70.dp, top = 132.dp, bottom = 94.dp), verticalArrangement = Arrangement.spacedBy(15.dp)) {
      Text(card.branchDomain.uppercase() + "  /  KNOWLEDGE SHORT", color = CyanNeon, fontSize = 9.sp, fontFamily = FontFamily.Monospace, letterSpacing = 1.4.sp)
      Text(card.title, color = SilverText, fontSize = 29.sp, lineHeight = 35.sp, fontWeight = FontWeight.SemiBold, maxLines = 3, overflow = TextOverflow.Ellipsis)
      Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(6.dp)).background(ObsidianSurfaceElevated.copy(alpha = .92f)).border(1.dp, ObsidianBorder, RoundedCornerShape(6.dp)).padding(13.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(if (language == LanguageSetting.SINHALA) "ප්‍රශ්නය" else "THE QUESTION", color = AmberAccent, fontSize = 9.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
        Text(card.itch, color = SilverText, fontSize = 15.sp, lineHeight = 23.sp, maxLines = 4, overflow = TextOverflow.Ellipsis)
      }
      Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Text(if (language == LanguageSetting.SINHALA) "මූලික අදහස" else "THE IDEA", color = CyanNeon, fontSize = 9.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
        Text(card.intuition, color = SilverMuted, fontSize = 14.sp, lineHeight = 21.sp, maxLines = 4, overflow = TextOverflow.Ellipsis)
      }
      Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Text(if (language == LanguageSetting.SINHALA) "එය ක්‍රියා කරන ආකාරය" else "WHY IT WORKS", color = SilverDim, fontSize = 9.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
        Text(card.skeleton, color = SilverText, fontSize = 12.sp, lineHeight = 18.sp, maxLines = 4, overflow = TextOverflow.Ellipsis)
      }
    }
    Column(Modifier.align(Alignment.CenterEnd).padding(end = 10.dp), verticalArrangement = Arrangement.spacedBy(15.dp), horizontalAlignment = Alignment.CenterHorizontally) {
      IconButton(onClick = onSave, modifier = Modifier.size(43.dp).clip(CircleShape).background(Color(0xCC101D25)).testTag("save_card_button_" + card.id)) {
        Icon(if (card.isSaved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder, contentDescription = if (card.isSaved) "Remove from vault" else "Save to vault", tint = if (card.isSaved) AmberAccent else SilverText)
      }
      IconButton(onClick = onAsk, modifier = Modifier.size(43.dp).clip(CircleShape).background(Color(0xCC101D25)).testTag("open_deep_dive_" + card.id)) {
        Icon(Icons.Filled.Psychology, contentDescription = "Explore with CORE", tint = CyanNeon)
      }
      Text((index + 1).toString() + "/" + total, color = SilverMuted, fontSize = 8.sp, fontFamily = FontFamily.Monospace)
    }
    Text(if (language == LanguageSetting.SINHALA) "ස්වයිප් කර ඊළඟ අදහසට යන්න ↓" else "SWIPE UP FOR THE NEXT IDEA ↓", color = SilverDim, fontSize = 8.sp, fontFamily = FontFamily.Monospace, modifier = Modifier.align(Alignment.BottomStart).padding(start = 22.dp, bottom = 42.dp))
  }
}
