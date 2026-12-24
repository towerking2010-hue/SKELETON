package com.example.ui.components
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.IntelligenceMode
import com.example.data.model.LanguageSetting
import com.example.ui.theme.*
@Composable
fun TopHeaderBar(currentLanguage: LanguageSetting, adrenalMode: Boolean, selectedIntelligenceMode: IntelligenceMode = IntelligenceMode.CORE, onToggleIntelligenceMode: () -> Unit = {}, onToggleLanguage: () -> Unit, onToggleAdrenalMode: () -> Unit, onOpenDrawer: () -> Unit, modifier: Modifier = Modifier) {
 Row(modifier.fillMaxWidth().background(ObsidianBg).statusBarsPadding().height(62.dp).padding(horizontal=20.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.SpaceBetween) {
  Row(verticalAlignment=Alignment.CenterVertically) {
   Box(Modifier.size(34.dp).clip(CircleShape).background(ObsidianSurfaceElevated),contentAlignment=Alignment.Center){SkeletonBracketLogo(size=21.dp,accentColor=CyanNeon)}
   Spacer(Modifier.width(10.dp))
   Column(verticalArrangement=Arrangement.spacedBy(2.dp)){Text("SKELETON",color=SilverText,fontSize=14.sp,fontWeight=FontWeight.Bold,letterSpacing=1.5.sp);Text("A PERSONAL KNOWLEDGE SPACE",color=SilverMuted,fontSize=7.sp,letterSpacing=1.sp)}
  }
  Row(verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(6.dp)) {
   Box(Modifier.clip(RoundedCornerShape(18.dp)).background(ObsidianSurface).clickable(onClick=onToggleIntelligenceMode).padding(horizontal=10.dp,vertical=8.dp).testTag("intelligence_mode_toggle")){Text(if(selectedIntelligenceMode==IntelligenceMode.CORE)"CORE" else "DEEPDIVE",color=CyanNeon,fontSize=9.sp,fontWeight=FontWeight.SemiBold)}
   Box(Modifier.clip(RoundedCornerShape(18.dp)).background(ObsidianSurface).clickable(onClick=onToggleLanguage).padding(horizontal=9.dp,vertical=8.dp).testTag("language_toggle_pill")){Text(if(currentLanguage==LanguageSetting.SINHALA)"සිං" else "EN",color=if(currentLanguage==LanguageSetting.SINHALA)SinhalaPillGold else SilverText,fontSize=10.sp,fontWeight=FontWeight.SemiBold)}
   IconButton(onClick=onOpenDrawer,modifier=Modifier.size(38.dp).testTag("subsystem_drawer_button")){Icon(Icons.Filled.Menu,contentDescription="Open menu",tint=SilverText,modifier=Modifier.size(21.dp))}
  }
 }
}
