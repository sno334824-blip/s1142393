package tw.edu.pu.csim.tcyang.s1142393

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import tw.edu.pu.csim.tcyang.s1142393.ui.theme.S1142393Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            S1142393Theme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    ExamScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ExamScreen(modifier: Modifier = Modifier) {
    val authorName = "陳宥亦"
    val buttonColor = Color(0xFF5C527F)
    val animalDrawables = listOf(
        R.drawable.fish,
        R.drawable.sheep,
        R.drawable.dove
    )

    Row(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFDF8FF))
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 左側：標題 + 捲動提示 + 動物圓圖
        Column(
            modifier = Modifier
                .width(165.dp)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "動物塗鴉（$authorName）",
                style = MaterialTheme.typography.titleMedium,
                maxLines = 1,
                softWrap = false
            )
            Text(
                text = "上下捲動，點選動物",
                style = MaterialTheme.typography.bodyMedium
            )
            animalDrawables.forEach { resId ->
                Image(
                    painter = painterResource(id = resId),
                    contentDescription = "animal",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(130.dp)
                        .clip(CircleShape)
                )
            }
        }

        // 右側：按鈕與提示列 + 藍框 Canvas
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = {},
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
                ) {
                    Text("辨識", color = Color.White, maxLines = 1, softWrap = false)
                }
                Button(
                    onClick = {},
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
                ) {
                    Text("清除", color = Color.White, maxLines = 1, softWrap = false)
                }
                Text(
                    text = "請在畫布塗鴉，再按「辨識」",
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    modifier = Modifier.weight(1f)
                )
            }

            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFFDF8FF))
                    .border(2.dp, Color.Blue)
            ) {}
        }
    }
}