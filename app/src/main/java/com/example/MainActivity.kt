package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.CropPortrait
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Folder
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          FrostedGlassApp(modifier = Modifier.padding(innerPadding))
        }
      }
    }
  }
}

fun Modifier.glassCard(shape: Shape = RoundedCornerShape(24.dp)) = this
  .clip(shape)
  .background(GlassBg)
  .border(1.dp, GlassBorder, shape)

@Composable
fun FrostedGlassApp(modifier: Modifier = Modifier) {
  var currentTab by remember { mutableStateOf("STUDIO") }
  
  Box(modifier = modifier.fillMaxSize().background(BgDark)) {
    // Mesh Gradient Background
    Canvas(modifier = Modifier.fillMaxSize()) {
      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(MeshGradient1, Color.Transparent),
          center = Offset(0f, 0f),
          radius = size.minDimension
        ),
        center = Offset(0f, 0f),
        radius = size.minDimension,
        alpha = 0.4f
      )
      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(MeshGradient2, Color.Transparent),
          center = Offset(size.width, 0f),
          radius = size.minDimension
        ),
        center = Offset(size.width, 0f),
        radius = size.minDimension,
        alpha = 0.4f
      )
      drawCircle(
        brush = Brush.radialGradient(
          colors = listOf(MeshGradient3, Color.Transparent),
          center = Offset(size.width / 2, size.height),
          radius = size.minDimension
        ),
        center = Offset(size.width / 2, size.height),
        radius = size.minDimension,
        alpha = 0.4f
      )
    }

    Column(modifier = Modifier.fillMaxSize()) {
      Header()
      
      Column(modifier = Modifier.weight(1f).padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (currentTab == "STUDIO") {
          ActiveCreationCanvas(modifier = Modifier.weight(1f))
          InputConsole()
          QuickSettings()
        } else if (currentTab == "EDITOR") {
          EditorContent(modifier = Modifier.weight(1f))
        } else {
          Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
            Text("Coming Soon", color = Color.White.copy(alpha = 0.5f))
          }
        }
      }

      BottomNavigation(currentTab = currentTab, onTabSelected = { currentTab = it })
    }
  }
}

@Composable
fun EditorContent(modifier: Modifier = Modifier) {
  var isExporting by remember { mutableStateOf(false) }
  var exportProgress by remember { mutableStateOf(0f) }

  // Simulate export progress
  androidx.compose.runtime.LaunchedEffect(isExporting) {
    if (isExporting) {
      exportProgress = 0f
      while (exportProgress < 1f) {
        kotlinx.coroutines.delay(50)
        exportProgress += 0.02f
      }
      kotlinx.coroutines.delay(500)
      isExporting = false
    }
  }

  Box(modifier = modifier.fillMaxWidth()) {
    Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(16.dp)) {
      // Editor Preview
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .weight(1f)
          .glassCard(RoundedCornerShape(24.dp))
          .background(Color.Black.copy(alpha = 0.5f)),
        contentAlignment = Alignment.Center
      ) {
        Icon(Icons.Filled.CropPortrait, contentDescription = "Preview", tint = Color.White.copy(alpha = 0.2f), modifier = Modifier.size(64.dp))
        
        // Export Overlay
        if (isExporting) {
          Box(
            modifier = Modifier
              .fillMaxSize()
              .background(Color.Black.copy(alpha = 0.8f)),
            contentAlignment = Alignment.Center
          ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
              Text(
                text = "BUNDLING MP4...",
                color = Indigo400,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
              )
              Box(
                modifier = Modifier
                  .width(200.dp)
                  .height(8.dp)
                  .background(Color.White.copy(alpha = 0.2f), CircleShape)
              ) {
                Box(
                  modifier = Modifier
                    .fillMaxWidth(exportProgress)
                    .height(8.dp)
                    .background(Indigo500, CircleShape)
                )
              }
              Text("${(exportProgress * 100).toInt()}% • MediaMuxer active", color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)
            }
          }
        }
      }

      // Timeline Mock
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .glassCard(RoundedCornerShape(24.dp))
          .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
      ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
          Text("TIMELINE", color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
          Text("00:00:15 / 00:01:00", color = Color.White.copy(alpha = 0.8f), fontSize = 10.sp, fontFamily = FontFamily.Monospace)
        }
        
        // Video Track
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Filled.Code, contentDescription = "Video", tint = Blue400, modifier = Modifier.size(16.dp))
          Box(modifier = Modifier.weight(1f).height(32.dp).background(Blue500.copy(alpha = 0.2f), RoundedCornerShape(8.dp)).border(1.dp, Blue400.copy(alpha = 0.3f), RoundedCornerShape(8.dp))) {
            Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(0.8f).background(Blue500.copy(alpha = 0.4f), RoundedCornerShape(8.dp)))
          }
        }
        
        // Audio Track
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
          Icon(Icons.Filled.Audiotrack, contentDescription = "Audio", tint = Purple400, modifier = Modifier.size(16.dp))
          Box(modifier = Modifier.weight(1f).height(32.dp).background(Purple500.copy(alpha = 0.2f), RoundedCornerShape(8.dp)).border(1.dp, Purple400.copy(alpha = 0.3f), RoundedCornerShape(8.dp))) {
            Box(modifier = Modifier.fillMaxHeight().fillMaxWidth(1f).background(Purple500.copy(alpha = 0.4f), RoundedCornerShape(8.dp)))
          }
        }

        Spacer(modifier = Modifier.height(8.dp))
        
        Button(
          onClick = { isExporting = true },
          enabled = !isExporting,
          modifier = Modifier.fillMaxWidth(),
          colors = ButtonDefaults.buttonColors(containerColor = Indigo600, disabledContainerColor = Indigo600.copy(alpha = 0.5f)),
          shape = RoundedCornerShape(16.dp)
        ) {
          Text("Export to MP4", fontWeight = FontWeight.SemiBold, color = Color.White)
        }
      }
    }
  }
}

@Composable
fun Header() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 24.dp, vertical = 16.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
      Box(
        modifier = Modifier
          .size(40.dp)
          .clip(CircleShape)
          .background(Indigo500),
        contentAlignment = Alignment.Center
      ) {
        Text("V", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 20.sp)
      }
      Text(
        text = "Visionary AI",
        color = Color.White,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold
      )
    }
    Box(
      modifier = Modifier
        .size(40.dp)
        .glassCard(CircleShape)
        .clickable { },
      contentAlignment = Alignment.Center
    ) {
      Icon(Icons.Filled.Add, contentDescription = "Add", tint = Color.White.copy(alpha = 0.8f))
    }
  }
}

@Composable
fun ActiveCreationCanvas(modifier: Modifier = Modifier) {
  Box(
    modifier = modifier
      .fillMaxWidth()
      .glassCard(RoundedCornerShape(24.dp))
  ) {
    // Canvas background
    Box(modifier = Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.4f)))
    
    // Rendering sequence indicator
    Column(
      modifier = Modifier.align(Alignment.Center),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      val infiniteTransition = rememberInfiniteTransition(label = "pulse")
      val scale by infiniteTransition.animateFloat(
        initialValue = 0.8f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
          animation = tween(1000, easing = FastOutSlowInEasing),
          repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
      )
      
      Box(
        modifier = Modifier
          .size(48.dp)
          .border(1.dp, Color.White.copy(alpha = 0.3f), CircleShape)
          .background(Color.White.copy(alpha = 0.2f), CircleShape),
        contentAlignment = Alignment.Center
      ) {
        Box(
          modifier = Modifier
            .size(12.dp * scale)
            .background(Color.White, CircleShape)
        )
      }
      Text(
        text = "RENDERING SEQUENCE...",
        color = Color.White.copy(alpha = 0.8f),
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium,
        letterSpacing = 1.5.sp
      )
    }
    
    // Code Overlay
    Box(
      modifier = Modifier
        .align(Alignment.BottomStart)
        .padding(16.dp)
        .fillMaxWidth()
        .glassCard(RoundedCornerShape(16.dp))
        .padding(12.dp)
    ) {
      Column {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          Box(modifier = Modifier.size(8.dp).background(Green400, CircleShape))
          Text("renderer.js • active", color = Color.White.copy(alpha = 0.6f), fontSize = 10.sp, fontFamily = FontFamily.Monospace)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
          text = "export const setupPhysics = (world) => {\n  world.gravity.set(0, -9.81, 0);\n  return world;\n}",
          color = Indigo400,
          fontSize = 10.sp,
          fontFamily = FontFamily.Monospace
        )
      }
    }
  }
}

@Composable
fun InputConsole() {
  var text by remember { mutableStateOf("") }
  
  Column(
    modifier = Modifier
      .fillMaxWidth()
      .glassCard(RoundedCornerShape(24.dp))
      .padding(16.dp),
    verticalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    BasicTextField(
      value = text,
      onValueChange = { text = it },
      textStyle = TextStyle(color = Color.White, fontSize = 14.sp),
      decorationBox = { innerTextField ->
        if (text.isEmpty()) {
          Text("Describe your cinematic vision... e.g. 'A futuristic neon city in rainfall'", color = Color.White.copy(alpha = 0.3f), fontSize = 14.sp)
        }
        innerTextField()
      },
      modifier = Modifier.height(80.dp).fillMaxWidth()
    )
    
    Row(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically
    ) {
      Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Surface(
          color = Indigo500.copy(alpha = 0.2f),
          shape = RoundedCornerShape(12.dp),
          border = border(1.dp, Indigo400.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
          ) {
            Box(modifier = Modifier.size(6.dp).background(Indigo400, CircleShape))
            Text("Python-V3", color = Indigo400, fontSize = 12.sp)
          }
        }
        
        Surface(
          color = Purple500.copy(alpha = 0.2f),
          shape = RoundedCornerShape(12.dp),
          border = border(1.dp, Purple400.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
        ) {
          Text("Audio Mix", color = Purple400, fontSize = 12.sp, modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp))
        }
      }
      
      Button(
        onClick = { },
        colors = ButtonDefaults.buttonColors(containerColor = Indigo600),
        shape = RoundedCornerShape(16.dp)
      ) {
        Text("Generate", fontWeight = FontWeight.SemiBold)
      }
    }
  }
}

fun border(width: androidx.compose.ui.unit.Dp, color: Color, shape: Shape) = androidx.compose.foundation.BorderStroke(width, color)

@Composable
fun QuickSettings() {
  Row(
    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
    horizontalArrangement = Arrangement.spacedBy(12.dp)
  ) {
    Row(
      modifier = Modifier
        .weight(1f)
        .glassCard(RoundedCornerShape(16.dp))
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Box(
        modifier = Modifier.size(40.dp).background(Pink500.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
      ) {
        Icon(Icons.Filled.Audiotrack, contentDescription = "Audio", tint = Pink400)
      }
      Column {
        Text("Ambient", color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)
        Text("Lofi Beats", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
      }
    }
    
    Row(
      modifier = Modifier
        .weight(1f)
        .glassCard(RoundedCornerShape(16.dp))
        .padding(12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
      Box(
        modifier = Modifier.size(40.dp).background(Blue500.copy(alpha = 0.2f), RoundedCornerShape(12.dp)),
        contentAlignment = Alignment.Center
      ) {
        Icon(Icons.Filled.CropPortrait, contentDescription = "Format", tint = Blue400)
      }
      Column {
        Text("Format", color = Color.White.copy(alpha = 0.5f), fontSize = 10.sp)
        Text("9:16 Vertical", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
      }
    }
  }
}

@Composable
fun BottomNavigation(currentTab: String, onTabSelected: (String) -> Unit) {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .height(80.dp)
      .glassCard(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
      .padding(horizontal = 32.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically
  ) {
    NavItem(icon = { Box(modifier = Modifier.width(24.dp).height(4.dp).background(if(currentTab == "STUDIO") Indigo400 else Color.White.copy(alpha=0.4f), CircleShape)) }, label = "STUDIO", active = currentTab == "STUDIO", onClick = { onTabSelected("STUDIO") })
    NavItem(icon = { Icon(Icons.Filled.Folder, contentDescription = "Assets") }, label = "ASSETS", active = currentTab == "ASSETS", onClick = { onTabSelected("ASSETS") })
    NavItem(icon = { Icon(Icons.Filled.Code, contentDescription = "Editor") }, label = "EDITOR", active = currentTab == "EDITOR", onClick = { onTabSelected("EDITOR") })
    NavItem(icon = { Icon(Icons.Filled.Settings, contentDescription = "System") }, label = "SYSTEM", active = currentTab == "SYSTEM", onClick = { onTabSelected("SYSTEM") })
  }
}

@Composable
fun NavItem(icon: @Composable () -> Unit, label: String, active: Boolean = false, onClick: () -> Unit = {}) {
  Column(
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(4.dp),
    modifier = Modifier.clickable { onClick() }
  ) {
    val color = if (active) Indigo400 else Color.White.copy(alpha = 0.4f)
    androidx.compose.runtime.CompositionLocalProvider(androidx.compose.material3.LocalContentColor provides color) {
      icon()
      Text(
        text = label.uppercase(),
        color = color,
        fontSize = 10.sp,
        fontWeight = if (active) FontWeight.Bold else FontWeight.Medium,
        letterSpacing = 1.sp
      )
    }
  }
}
