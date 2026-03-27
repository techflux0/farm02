package farm.app

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import farm.app.ui.theme.FarmTheme
import androidx.annotation.RequiresApi
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import farm.app.components.FarmerProfile

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        WindowCompat.setDecorFitsSystemWindows(window, false)

        val controller = WindowInsetsControllerCompat(window, window.decorView)
        controller.hide(android.view.WindowInsets.Type.systemBars())
        controller.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE

        setContent {
            FarmTheme {
                FarmApp()
            }
        }
    }
}

@Composable
fun FarmApp() {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            BottomBar(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            when (selectedTab) {
                0 -> HomeScreen()
                1 -> SheepScreen()
                2 -> AnalyticsScreen()
                3 -> TasksScreen()
                4 -> FarmerProfile()
            }
        }
    }
}

@Composable
fun BottomBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    val items = listOf(
        Triple("Home", Icons.Filled.Home, Icons.Outlined.Home),
        Triple("Sheep", Icons.Filled.Pets, Icons.Outlined.Pets),
        Triple("Stats", Icons.Filled.BarChart, Icons.Outlined.BarChart),
        Triple("Tasks", Icons.Filled.CheckCircle, Icons.Outlined.CheckCircle),
        Triple("Profile", Icons.Filled.Person, Icons.Outlined.Person)
    )

    Surface(color = Color.White, tonalElevation = 0.dp, shadowElevation = 0.dp) {
        Column {
            Divider(color = Color(0xFFE5E5EA), thickness = 0.5.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(82.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                items.forEachIndexed { index, item ->
                    val selected = selectedTab == index
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onTabSelected(index) }
                    ) {
                        Icon(
                            imageVector = if (selected) item.second else item.third,
                            contentDescription = item.first,
                            tint = if (selected)
                                MaterialTheme.colorScheme.primary
                            else
                                Color(0xFF8E8E93),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.first,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected)
                                MaterialTheme.colorScheme.primary
                            else
                                Color(0xFF8E8E93)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ScreenContainer(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(24.dp))

        content()
    }
}

@Composable
fun HomeScreen() {
    ScreenContainer("Farm Overview") {
        InfoCard("Total Sheep", "124")
        Spacer(modifier = Modifier.height(12.dp))
        InfoCard("Pregnant Ewes", "28")
        Spacer(modifier = Modifier.height(12.dp))
        InfoCard("Newborn Lambs", "15")
    }
}

@Composable
fun SheepScreen() {
    ScreenContainer("My Sheep") {
        InfoCard("Healthy", "110")
        Spacer(modifier = Modifier.height(12.dp))
        InfoCard("Under Treatment", "3")
    }
}

@Composable
fun AnalyticsScreen() {
    ScreenContainer("Analytics") {
        InfoCard("Growth Rate", "12%")
        Spacer(modifier = Modifier.height(12.dp))
        InfoCard("Mortality Rate", "1.2%")
    }
}

@Composable
fun TasksScreen() {
    ScreenContainer("Tasks") {
        InfoCard("Morning Feeding", "7:00 AM")
        Spacer(modifier = Modifier.height(12.dp))
        InfoCard("Vet Visit", "Tomorrow")
    }
}

@Composable
fun InfoCard(title: String, value: String) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}