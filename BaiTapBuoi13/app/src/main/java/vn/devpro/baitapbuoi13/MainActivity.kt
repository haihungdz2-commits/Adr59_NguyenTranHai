package vn.devpro.baitapbuoi13 // Thay bằng tên package của bạn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable // Thêm import cho sự kiện click
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue // Thêm import cho State
import androidx.compose.runtime.setValue // Thêm import cho State
import androidx.compose.runtime.mutableIntStateOf // Thêm import cho State
import androidx.compose.runtime.remember // Thêm import cho State
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PinterestScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PinterestScreen() {
    Scaffold(
        topBar = { TopNavigationBar() },
        bottomBar = { BottomNavigationBar() }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            CategoryTabs()
            PinterestGrid()
        }
    }
}

@Composable
fun TopNavigationBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AccountCircle, contentDescription = "Logo", tint = Color.Red)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Pinterest", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.Red)
        }
        Row {
            Icon(Icons.Default.Add, contentDescription = "Add")
            Spacer(modifier = Modifier.width(16.dp))
            Icon(Icons.Default.Search, contentDescription = "Search")
        }
    }
}

@Composable
fun CategoryTabs() {
    val categories = listOf("For You", "Popular", "Design", "Tech")

    // Khai báo State để nhớ xem tab nào đang được click (Mặc định số 0 là For You)
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        categories.forEachIndexed { index, title ->
            // Biến kiểm tra xem tab hiện tại có trùng với tab đang được chọn không
            val isSelected = index == selectedTabIndex

            Text(
                text = title,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) Color.White else Color.Black,
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(if (isSelected) Color.Red else Color.Transparent)
                    .clickable {
                        // Khi người dùng bấm vào, cập nhật lại số thứ tự tab
                        selectedTabIndex = index
                    }
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
fun PinterestGrid() {
    val imageUrls = (1..20).map {
        val randomHeight = Random.nextInt(200, 400)
        "https://picsum.photos/400/$randomHeight?random=$it"
    }

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalItemSpacing = 16.dp
    ) {
        items(imageUrls) { url ->
            AsyncImage(
                model = url,
                contentDescription = "Pinterest Image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
            )
        }
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(containerColor = Color.White) {
        NavigationBarItem(icon = { Icon(Icons.Default.Home, "") }, selected = true, onClick = {})
        NavigationBarItem(icon = { Icon(Icons.Default.Search, "") }, selected = false, onClick = {})
        NavigationBarItem(icon = { Icon(Icons.Default.Notifications, "") }, selected = false, onClick = {})
        NavigationBarItem(icon = { Icon(Icons.Default.Person, "") }, selected = false, onClick = {})
    }
}