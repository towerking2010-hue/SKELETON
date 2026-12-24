package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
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
import com.example.ui.theme.*

@Composable
fun FeedScreen(cards:List<FeedCard>,ghostChallenges:List<GhostChallenge>,currentLanguage:LanguageSetting,cringeFilterEnabled:Boolean,onAskDeepDive:(String)->Unit,onToggleSave:(FeedCard)->Unit,onTriggerGhostChallenge:()->Unit,onAnswerGhostChallenge:(GhostChallenge,String)->Unit,onOpenHome:()->Unit={},onOpenCore:()->Unit={},onOpenVault:()->Unit={},onOpenDrawer:()->Unit={},modifier:Modifier=Modifier){
 var selectedSubject by remember{mutableStateOf(LearningSubject.ALL)}
 var challengeAnswer by remember{mutableStateOf("")}
 val pending=ghostChallenges.firstOrNull{it.status=="PENDING"}
 val visible=cards.filter{selectedSubject.matches(it)}
 val pager=rememberPagerState(pageCount={visible.size})
 LaunchedEffect(selectedSubject,visible.size){if(visible.isNotEmpty())pager.scrollToPage(0)}
 Box(modifier.fillMaxSize().background(ObsidianBg).testTag("discovery_fullscreen_pager")){
  if(visible.isNotEmpty()){
   VerticalPager(state=pager,modifier=Modifier.fillMaxSize(),pageSpacing=0.dp){page->
    EditorialReelCard(visible[page],page,visible.size,currentLanguage,onSave={onToggleSave(visible[page])},onAsk={onAskDeepDive(visible[page].id)})
   }
  }else{
   Column(Modifier.fillMaxSize().padding(28.dp),verticalArrangement=Arrangement.Center){
    Text(if(currentLanguage==LanguageSetting.SINHALA)"තවමත් අදහස් නොමැත" else "Your next idea is waiting.",color=SilverText,fontSize=27.sp,fontFamily=FontFamily.Serif)
    Spacer(Modifier.height(9.dp));Text(if(currentLanguage==LanguageSetting.SINHALA)"CORE සමඟ මාතෘකාවක් ගවේෂණය කරන්න." else "Explore a topic with CORE and it will appear here.",color=SilverMuted,fontSize=13.sp)
    Spacer(Modifier.height(15.dp));Text(if(currentLanguage==LanguageSetting.SINHALA)"CORE විවෘත කරන්න →" else "OPEN CORE  →",color=CyanNeon,fontSize=10.sp,fontWeight=FontWeight.Bold,modifier=Modifier.clickable(onClick=onOpenCore).padding(vertical=10.dp))
   }
  }
  Column(Modifier.align(Alignment.TopStart).fillMaxWidth().background(ObsidianBg.copy(alpha=.94f)).padding(top=5.dp,bottom=8.dp)){
   Row(Modifier.fillMaxWidth().padding(horizontal=18.dp),verticalAlignment=Alignment.CenterVertically,horizontalArrangement=Arrangement.SpaceBetween){
    Column(verticalArrangement=Arrangement.spacedBy(2.dp)){Text("SKELETON",color=SilverText,fontSize=12.sp,fontWeight=FontWeight.Bold,letterSpacing=1.4.sp);Text(if(currentLanguage==LanguageSetting.SINHALA)"දැනුමට ඉඩක්" else "THE KNOWLEDGE EDIT",color=SilverMuted,fontSize=8.sp,letterSpacing=1.sp)}
    Row(verticalAlignment=Alignment.CenterVertically){IconButton(onClick=onOpenHome,modifier=Modifier.size(38.dp).testTag("reels_home_button")){Icon(Icons.Filled.Home,contentDescription="Home",tint=SilverMuted)};IconButton(onClick=onOpenDrawer,modifier=Modifier.size(38.dp).testTag("reels_menu_button")){Icon(Icons.Filled.Menu,contentDescription="Menu",tint=SilverMuted)}}
   }
   LazyRow(Modifier.fillMaxWidth().padding(start=14.dp,end=14.dp,top=6.dp),horizontalArrangement=Arrangement.spacedBy(7.dp)){
    items(LearningSubject.values().toList(),key={it.name}){subject->
     val chosen=subject==selectedSubject
     Box(Modifier.clip(RoundedCornerShape(18.dp)).background(if(chosen)CyanNeon else ObsidianSurface).border(1.dp,if(chosen)CyanNeon else ObsidianBorder,RoundedCornerShape(18.dp)).clickable{selectedSubject=subject}.padding(horizontal=12.dp,vertical=8.dp)){
      Text(subject.label,color=if(chosen)ObsidianBg else SilverMuted,fontSize=9.sp,fontWeight=if(chosen)FontWeight.Bold else FontWeight.Medium)
     }
    }
   }
  }
  Row(Modifier.align(Alignment.BottomCenter).fillMaxWidth().background(ObsidianBg.copy(alpha=.96f)).navigationBarsPadding().padding(horizontal=14.dp,vertical=6.dp),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){
   Text(if(currentLanguage==LanguageSetting.SINHALA)"සොයාගැනීම් "+(if(visible.isEmpty())0 else pager.currentPage+1)+"/"+visible.size else "IDEA "+(if(visible.isEmpty())0 else pager.currentPage+1)+" / "+visible.size,color=SilverMuted,fontSize=9.sp)
   Row(verticalAlignment=Alignment.CenterVertically){
    IconButton(onClick=onOpenCore,modifier=Modifier.size(42.dp).clip(CircleShape).background(ObsidianSurface)){Icon(Icons.Filled.Psychology,contentDescription="Ask CORE",tint=CyanNeon)}
    IconButton(onClick=onOpenVault,modifier=Modifier.size(42.dp).clip(CircleShape).background(ObsidianSurface)){Icon(Icons.Filled.Bookmark,contentDescription="Library",tint=SilverText)}
   }
  }
  if(pending!=null){
   Row(Modifier.align(Alignment.BottomCenter).padding(bottom=67.dp).clip(RoundedCornerShape(9.dp)).background(ObsidianSurfaceElevated).border(1.dp,AmberAccent,RoundedCornerShape(9.dp)).padding(9.dp),verticalAlignment=Alignment.CenterVertically){
    Text(pending.promptQuestion,color=SilverText,fontSize=10.sp,maxLines=2,overflow=TextOverflow.Ellipsis,modifier=Modifier.weight(1f))
    Spacer(Modifier.width(7.dp))
    BasicTextField(value=challengeAnswer,onValueChange={challengeAnswer=it},modifier=Modifier.width(88.dp).background(ObsidianBg).padding(8.dp).testTag("ghost_answer_input"),textStyle=TextStyle(color=SilverText,fontSize=11.sp),cursorBrush=SolidColor(CyanNeon))
    Text("CHECK",color=AmberAccent,fontSize=9.sp,fontWeight=FontWeight.Bold,modifier=Modifier.clickable{if(challengeAnswer.isNotBlank()){onAnswerGhostChallenge(pending,challengeAnswer.trim());challengeAnswer=""}}.padding(8.dp))
   }
  }
 }
}

@Composable
private fun EditorialReelCard(card:FeedCard,index:Int,total:Int,language:LanguageSetting,onSave:()->Unit,onAsk:()->Unit){
 Box(Modifier.fillMaxSize().background(ObsidianBg)){
  Column(Modifier.fillMaxWidth().height(260.dp).background(ObsidianSurface).align(Alignment.TopCenter),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
   Box(Modifier.size(158.dp).clip(CircleShape).background(Color(0xFF6E7C62)),contentAlignment=Alignment.Center){
    Text(card.branchDomain.take(2).uppercase(),color=Color(0xFFF2EEDF),fontSize=36.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Medium)
   }
  }
  Column(Modifier.fillMaxSize().padding(start=22.dp,end=70.dp,top=286.dp,bottom=100.dp),verticalArrangement=Arrangement.spacedBy(13.dp)){
   Text(card.branchDomain.uppercase()+"  ·  "+(if(language==LanguageSetting.SINHALA)"දැනුම් සටහන" else "A SHORT READ"),color=CyanNeon,fontSize=9.sp,fontWeight=FontWeight.Bold,letterSpacing=1.1.sp)
   Text(card.title,color=SilverText,fontSize=29.sp,lineHeight=34.sp,fontFamily=FontFamily.Serif,fontWeight=FontWeight.Medium,maxLines=3,overflow=TextOverflow.Ellipsis)
   Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(9.dp)).background(ObsidianSurface).padding(14.dp),verticalArrangement=Arrangement.spacedBy(7.dp)){
    Text(if(language==LanguageSetting.SINHALA)"ප්‍රශ්නය" else "START WITH A QUESTION",color=AmberAccent,fontSize=9.sp,fontWeight=FontWeight.Bold,letterSpacing=.8.sp)
    Text(card.itch,color=SilverText,fontSize=14.sp,lineHeight=21.sp,maxLines=4,overflow=TextOverflow.Ellipsis)
   }
   Column(verticalArrangement=Arrangement.spacedBy(6.dp)){
    Text(if(language==LanguageSetting.SINHALA)"මූලික අදහස" else "THE IDEA",color=CyanNeon,fontSize=9.sp,fontWeight=FontWeight.Bold,letterSpacing=.8.sp)
    Text(card.intuition,color=SilverMuted,fontSize=14.sp,lineHeight=21.sp,maxLines=4,overflow=TextOverflow.Ellipsis)
   }
   Column(verticalArrangement=Arrangement.spacedBy(6.dp)){
    Text(if(language==LanguageSetting.SINHALA)"තව දුරටත්" else "A LITTLE DEEPER",color=SilverDim,fontSize=9.sp,fontWeight=FontWeight.Bold,letterSpacing=.8.sp)
    Text(card.skeleton,color=SilverText,fontSize=12.sp,lineHeight=18.sp,maxLines=4,overflow=TextOverflow.Ellipsis)
   }
  }
  Column(Modifier.align(Alignment.CenterEnd).padding(end=10.dp),verticalArrangement=Arrangement.spacedBy(14.dp),horizontalAlignment=Alignment.CenterHorizontally){
   IconButton(onClick=onSave,modifier=Modifier.size(42.dp).clip(CircleShape).background(ObsidianSurface).testTag("save_card_button_"+card.id)){Icon(if(card.isSaved)Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,contentDescription=if(card.isSaved)"Remove from library" else "Save to library",tint=if(card.isSaved)AmberAccent else SilverText)}
   IconButton(onClick=onAsk,modifier=Modifier.size(42.dp).clip(CircleShape).background(ObsidianSurface).testTag("open_deep_dive_"+card.id)){Icon(Icons.Filled.Psychology,contentDescription="Explore with CORE",tint=CyanNeon)}
   Text((index+1).toString()+"/"+total,color=SilverMuted,fontSize=9.sp)
  }
  Text(if(language==LanguageSetting.SINHALA)"ඊළඟ අදහස සඳහා ඉහළට ස්වයිප් කරන්න" else "SWIPE UP FOR THE NEXT IDEA",color=SilverDim,fontSize=8.sp,letterSpacing=.5.sp,modifier=Modifier.align(Alignment.BottomStart).padding(start=22.dp,bottom=45.dp))
 }
}
