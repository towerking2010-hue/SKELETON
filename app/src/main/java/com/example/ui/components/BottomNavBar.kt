package com.example.ui.components
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DynamicFeed
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.DynamicFeed
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.LanguageSetting
import com.example.ui.MainTab
import com.example.ui.theme.*
@Composable
fun BottomNavBar(currentTab:MainTab,currentLanguage:LanguageSetting,onSelectTab:(MainTab)->Unit,modifier:Modifier=Modifier){
 Row(modifier.fillMaxWidth().background(ObsidianBg).navigationBarsPadding().padding(horizontal=12.dp,vertical=5.dp).height(58.dp),horizontalArrangement=Arrangement.SpaceAround,verticalAlignment=Alignment.CenterVertically){
  BottomNavItem(if(currentLanguage==LanguageSetting.SINHALA)"මුල් පිටුව" else "HOME",currentTab==MainTab.HOME,Icons.Filled.Home,Icons.Outlined.Home,"bottom_nav_home"){onSelectTab(MainTab.HOME)}
  BottomNavItem(if(currentLanguage==LanguageSetting.SINHALA)"සොයන්න" else "DISCOVER",currentTab==MainTab.FEED,Icons.Filled.DynamicFeed,Icons.Outlined.DynamicFeed,"bottom_nav_feed"){onSelectTab(MainTab.FEED)}
  BottomNavItem("CORE",currentTab==MainTab.CORE,Icons.Filled.Psychology,Icons.Outlined.Psychology,"bottom_nav_core"){onSelectTab(MainTab.CORE)}
  BottomNavItem(if(currentLanguage==LanguageSetting.SINHALA)"සුරැකුම්" else "LIBRARY",currentTab==MainTab.SAVED,Icons.Filled.Bookmark,Icons.Outlined.BookmarkBorder,"bottom_nav_saved"){onSelectTab(MainTab.SAVED)}
 }
}
@Composable
private fun BottomNavItem(label:String,selected:Boolean,selectedIcon:ImageVector,unselectedIcon:ImageVector,testTag:String,onClick:()->Unit){
 val tint by animateColorAsState(if(selected)CyanNeon else SilverDim,label="navTint")
 Column(Modifier.clip(CircleShape).clickable(onClick=onClick).padding(horizontal=14.dp,vertical=6.dp).testTag(testTag),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
  Icon(if(selected)selectedIcon else unselectedIcon,contentDescription=label,tint=tint,modifier=Modifier.size(20.dp))
  Spacer(Modifier.height(3.dp))
  Text(label,color=tint,fontSize=9.sp,fontWeight=if(selected)FontWeight.SemiBold else FontWeight.Medium,letterSpacing=.35.sp)
 }
}
