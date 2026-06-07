package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Scaffold(
          modifier = Modifier.fillMaxSize(),
          containerColor = MaterialTheme.colorScheme.background,
          topBar = { TopBar() },
          bottomBar = { BottomIndicators() }
        ) { innerPadding ->
          Column(
            modifier = Modifier
              .fillMaxSize()
              .padding(innerPadding)
              .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
          ) {
            MarketOverview()
            SignalDashboard()
            OptionChainHeader()
            OptionChainTable(modifier = Modifier.weight(1f))
          }
        }
      }
    }
  }
}

@Composable
fun TopBar() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .background(MaterialTheme.colorScheme.background)
      .padding(horizontal = 16.dp, vertical = 24.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    Text(
      text = "System Core",
      color = MaterialTheme.colorScheme.onBackground,
      fontWeight = FontWeight.Normal,
      fontSize = 28.sp,
      letterSpacing = (-1).sp
    )
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      Badge(containerColor = MaterialTheme.colorScheme.secondaryContainer, contentColor = MaterialTheme.colorScheme.onSecondaryContainer) { Text("LIVE", modifier = Modifier.padding(4.dp)) }
      Button(
        onClick = { },
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
        modifier = Modifier.height(40.dp)
      ) {
        Text("NIFTY 50", color = MaterialTheme.colorScheme.onPrimary, fontSize = 12.sp)
      }
    }
  }
}

@Composable
fun MarketOverview() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 8.dp)
      .clip(RoundedCornerShape(24.dp))
      .background(MaterialTheme.colorScheme.surface)
      .padding(16.dp),
    horizontalArrangement = Arrangement.SpaceBetween
  ) {
    StatItem("Spot", "22,504.50", "+0.45%", isPositive = true)
    StatItem("PCR", "1.15", "Bullish", isPositive = true)
    StatItem("Max Pain", "22,500", "Neutral", isPositive = null)
  }
}

@Composable
fun StatItem(label: String, value: String, sub: String, isPositive: Boolean?) {
  Column {
    Text(text = label, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    Text(text = value, color = MaterialTheme.colorScheme.onSurface, fontSize = 20.sp, fontWeight = FontWeight.Medium)
    val subColor = when(isPositive) {
      true -> Bull
      false -> Bear
      null -> Neutral
    }
    Text(text = sub, color = subColor, fontSize = 10.sp, fontWeight = FontWeight.Medium)
  }
}

@Composable
fun SignalDashboard() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 8.dp)
      .clip(RoundedCornerShape(24.dp))
      .background(MaterialTheme.colorScheme.secondaryContainer)
      .padding(16.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(16.dp)
  ) {
    Box(
      modifier = Modifier
        .clip(RoundedCornerShape(16.dp))
        .background(MaterialTheme.colorScheme.background)
        .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
      Text("BULLISH", color = MaterialTheme.colorScheme.onSecondaryContainer, fontWeight = FontWeight.Medium, fontSize = 13.sp)
    }
    
    Column(modifier = Modifier.weight(1f)) {
      Text("Confidence", color = MaterialTheme.colorScheme.onSecondaryContainer, fontSize = 10.sp)
      LinearProgressIndicator(
        progress = { 0.75f },
        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
        color = MaterialTheme.colorScheme.primary,
        trackColor = MaterialTheme.colorScheme.background
      )
    }
    
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      SignalMetric("Support", "22400")
      SignalMetric("Resist", "22700")
    }
  }
}

@Composable
fun SignalMetric(label: String, value: String) {
  Row(
    modifier = Modifier
      .clip(RoundedCornerShape(12.dp))
      .background(MaterialTheme.colorScheme.background)
      .padding(horizontal = 8.dp, vertical = 6.dp),
    horizontalArrangement = Arrangement.spacedBy(4.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Text(label, color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha=0.7f), fontSize = 10.sp)
    Text(value, color = MaterialTheme.colorScheme.onSecondaryContainer, fontSize = 11.sp, fontWeight = FontWeight.Medium)
  }
}

@Composable
fun OptionChainHeader() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .padding(horizontal = 8.dp)
      .clip(RoundedCornerShape(16.dp))
      .background(MaterialTheme.colorScheme.surface)
      .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
      .padding(12.dp)
  ) {
    Text("CALLS", modifier = Modifier.weight(1f), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    Text("STRIKE", modifier = Modifier.width(70.dp), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 11.sp, fontWeight = FontWeight.Medium)
    Text("PUTS", modifier = Modifier.weight(1f), textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface, fontSize = 11.sp, fontWeight = FontWeight.Medium)
  }
}

data class OptionRowData(val strike: String, val callLtp: String, val callOi: String, val putLtp: String, val putOi: String, val isAtm: Boolean = false)

@Composable
fun OptionChainTable(modifier: Modifier = Modifier) {
  val rows = listOf(
    OptionRowData("22300", "285.5", "12.4L", "45.2", "45.1L"),
    OptionRowData("22350", "240.1", "15.2L", "50.1", "30.4L"),
    OptionRowData("22400", "195.4", "22.1L", "65.5", "65.8L"),
    OptionRowData("22450", "150.2", "18.5L", "90.2", "35.2L"),
    OptionRowData("22500", "115.8", "45.6L", "118.5", "42.1L", isAtm = true),
    OptionRowData("22550", "80.4", "30.2L", "155.4", "18.5L"),
    OptionRowData("22600", "55.2", "60.4L", "198.2", "22.3L"),
    OptionRowData("22650", "35.1", "25.1L", "240.5", "10.1L"),
    OptionRowData("22700", "21.5", "85.2L", "288.1", "15.4L")
  )
  
  LazyColumn(modifier = modifier.padding(horizontal = 8.dp)) {
    items(rows) { row ->
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(vertical = 2.dp)
          .clip(RoundedCornerShape(8.dp))
          .background(if (row.isAtm) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.background)
          .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Calls
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.SpaceEvenly) {
          Text(row.callOi, color = Bull, fontSize = 12.sp)
          Text(row.callLtp, color = MaterialTheme.colorScheme.onBackground, fontSize = 12.sp)
        }
        
        // Strike
        Box(
          modifier = Modifier
            .width(70.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (row.isAtm) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface)
            .padding(vertical = 6.dp),
          contentAlignment = Alignment.Center
        ) {
          Text(row.strike, color = if (row.isAtm) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface, fontWeight = FontWeight.Medium, fontSize = 13.sp)
        }
        
        // Puts
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.SpaceEvenly) {
          Text(row.putLtp, color = MaterialTheme.colorScheme.onBackground, fontSize = 12.sp)
          Text(row.putOi, color = Bear, fontSize = 12.sp)
        }
      }
    }
  }
}

@Composable
fun BottomIndicators() {
  Row(
    modifier = Modifier
      .fillMaxWidth()
      .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
      .background(MaterialTheme.colorScheme.surface)
      .padding(horizontal = 16.dp, vertical = 16.dp),
    horizontalArrangement = Arrangement.SpaceAround
  ) {
    IndicatorPill("RSI", "55.2", Bull)
    IndicatorPill("MACD", "+12.5", Bull)
    IndicatorPill("Stoch", "82", Bear)
    IndicatorPill("IV", "18.5%", null)
  }
}

@Composable
fun IndicatorPill(label: String, value: String, valueColor: Color?) {
  Row(
    modifier = Modifier
      .clip(RoundedCornerShape(20.dp))
      .background(MaterialTheme.colorScheme.secondaryContainer)
      .padding(horizontal = 12.dp, vertical = 6.dp),
    horizontalArrangement = Arrangement.spacedBy(6.dp),
    verticalAlignment = Alignment.CenterVertically
  ) {
    Text(label, color = MaterialTheme.colorScheme.onSecondaryContainer, fontSize = 10.sp)
    Text(value, color = valueColor ?: MaterialTheme.colorScheme.onSecondaryContainer, fontSize = 12.sp, fontWeight = FontWeight.Medium)
  }
}

