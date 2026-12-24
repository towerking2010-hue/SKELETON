package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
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
import com.example.ui.theme.*

@Composable
fun DashboardScreen(cards:List<FeedCard>,savedCount:Int,dueReviewCount:Int,currentLanguage:LanguageSetting,onOpenFeed:()->Unit,onOpenCore:()->Unit,onOpenVault:()->Unit,onOpenDrawer:()->Unit,onContinueCard:(String)->Unit){
 val featured=cards.firstOrNull()
 val sinhala=currentLanguage==LanguageSetting.SINHALA
 Column(Modifier.fillMaxSize().background(ObsidianBg).verticalScroll(rememberScrollState()).padding(horizontal=20.dp,vertical=16.dp),verticalArrangement=Arrangement.spacedBy(25.dp)){
  Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
   Column(verticalArrangement=Arrangement.spacedBy(3.dp)){
    Text(if(sinhala)"ඔබේ දැනුම් අවකාශය" else "YOUR PERSONAL KNOWLEDGE SPACE",color=CyanNeon,fontSize=9.sp,fontWeight=FontWeight.SemiBold,letterSpacing=1.2.sp)
    Text(if(sinhala)"ආයුබෝවන්" else "Good to see you.",color=SilverText,fontSize=26.sp,fontWeight=FontWeight.Medium,fontFamily=FontFamily.Serif)
   }
   Box(Modifier.size(40.dp).clip(CircleShape).background(ObsidianSurface).border(1.dp,ObsidianBorder,CircleShape).clickable(onClick=onOpenDrawer),contentAlignment=Alignment.Center){Icon(Icons.Filled.MenuBook,contentDescription=if(sinhala)"මෙනුව" else "Open menu",tint=SilverText)}
  }
  Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).background(ObsidianSurface).border(1.dp,ObsidianBorder,RoundedCornerShape(12.dp)).padding(19.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
   Text(if(sinhala)"අද සොයාගැනීමක්" else "A THOUGHT FOR TODAY",color=CyanNeon,fontSize=9.sp,fontWeight=FontWeight.SemiBold,letterSpacing=1.4.sp)
   Text(if(sinhala)"අලුත් අදහසකට ඉඩක් දෙන්න." else "Make room for\nbetter thinking.",color=SilverText,fontSize=30.sp,lineHeight=35.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Medium)
   Text(if(sinhala)"කුඩා සොයාගැනීම් විශාල අදහස් ගොඩනඟයි." else "Small discoveries can change the way you see the world.",color=SilverMuted,fontSize=13.sp,lineHeight=19.sp)
   Row(Modifier.fillMaxWidth().clickable(onClick=onOpenFeed).padding(top=5.dp),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
    Text(if(sinhala)"සොයාගැනීම් වෙත යන්න" else "EXPLORE THE DISCOVER FEED",color=CyanNeon,fontSize=9.sp,fontWeight=FontWeight.Bold,letterSpacing=.9.sp)
    Box(Modifier.size(34.dp).clip(CircleShape).background(CyanNeon),contentAlignment=Alignment.Center){Icon(Icons.Filled.PlayArrow,contentDescription=null,tint=ObsidianBg)}
   }
  }
  Column(verticalArrangement=Arrangement.spacedBy(11.dp)){
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
    Column(verticalArrangement=Arrangement.spacedBy(4.dp)){Text(if(sinhala)"දිගටම ඉගෙන ගන්න" else "KEEP YOUR CURIOSITY GOING",color=SilverMuted,fontSize=9.sp,fontWeight=FontWeight.SemiBold,letterSpacing=1.sp);Text(if(sinhala)"නැවත ආරම්භ කරන්න" else "Pick up where you left off",color=SilverText,fontSize=19.sp,fontFamily=FontFamily.Serif)}
    Text("VIEW ALL  →",color=CyanNeon,fontSize=8.sp,fontWeight=FontWeight.Bold,modifier=Modifier.clickable(onClick=onOpenFeed))
   }
   if(featured!=null){
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp)).background(ObsidianSurface).border(1.dp,ObsidianBorder,RoundedCornerShape(9.dp)).clickable{onContinueCard(featured.id)}.padding(11.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(13.dp)){
     Box(Modifier.size(82.dp).clip(RoundedCornerShape(7.dp)).background(Color(0xFF737E68)),contentAlignment=Alignment.Center){
      Text(featured.branchDomain.take(2).uppercase(),color=Color(0xFFF2EDDF),fontSize=20.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Medium)
     }
     Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(6.dp)){
      Text(featured.branchDomain.uppercase(),color=CyanNeon,fontSize=8.sp,fontWeight=FontWeight.Bold,letterSpacing=1.sp)
      Text(featured.title,color=SilverText,fontSize=16.sp,lineHeight=20.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Medium,maxLines=2)
      Text(if(sinhala)"දිගටම කියවන්න  →" else "CONTINUE READING  →",color=SilverMuted,fontSize=8.sp,fontWeight=FontWeight.SemiBold,letterSpacing=.7.sp)
     }
    }
   }else Text(if(sinhala)"ඔබේ පළමු සොයාගැනීම් මෙහි පෙන්වනු ඇත." else "Your first discoveries will appear here.",color=SilverDim,fontSize=12.sp)
  }
  Column(verticalArrangement=Arrangement.spacedBy(10.dp)){
   Text(if(sinhala)"ඔබේ එකතුව" else "YOUR COLLECTION",color=SilverMuted,fontSize=9.sp,fontWeight=FontWeight.SemiBold,letterSpacing=1.2.sp)
   Row(horizontalArrangement=Arrangement.spacedBy(9.dp)){
    HomeMetric(if(sinhala)"සොයාගැනීම්" else "DISCOVERIES",cards.size.toString(),Icons.Filled.MenuBook,{onOpenFeed()},Modifier.weight(1f))
    HomeMetric(if(sinhala)"සුරැකි අදහස්" else "SAVED",savedCount.toString(),Icons.Filled.Bookmark,{onOpenVault()},Modifier.weight(1f))
   }
   HomeMetric(if(sinhala)"නැවත බලන්න" else "READY TO REVIEW",dueReviewCount.toString(),Icons.Filled.Replay,{onOpenCore()},Modifier.fillMaxWidth())
  }
  Spacer(Modifier.height(10.dp))
 }
}

@Composable
private fun HomeMetric(label:String,value:String,icon:androidx.compose.ui.graphics.vector.ImageVector,onClick:()->Unit,modifier:Modifier=Modifier){
 Row(modifier.clip(RoundedCornerShape(8.dp)).background(ObsidianSurface).border(1.dp,ObsidianBorder,RoundedCornerShape(8.dp)).clickable(onClick=onClick).padding(13.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.spacedBy(9.dp)){
  Icon(icon,contentDescription=null,tint=CyanNeon,modifier=Modifier.size(18.dp))
  Column(Modifier.weight(1f),verticalArrangement=Arrangement.spacedBy(3.dp)){Text(value,color=SilverText,fontSize=18.sp,fontWeight=FontWeight.SemiBold);Text(label,color=SilverMuted,fontSize=8.sp,fontWeight=FontWeight.SemiBold,letterSpacing=.4.sp)}
 }
}
