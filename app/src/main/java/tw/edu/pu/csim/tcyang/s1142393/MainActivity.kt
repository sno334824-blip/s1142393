package tw.edu.pu.csim.tcyang.s1142393

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import tw.edu.pu.csim.tcyang.s1142393.ui.theme.S1142393Theme

data class AnimalItem(
    val zhName: String,
    val label: String,
    val drawableRes: Int
)

data class StrokePoint(
    val x: Float,
    val y: Float,
    val t: Long
)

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

    val animals = remember {
        listOf(
            AnimalItem("幸福魚", "fish", R.drawable.fish),
            AnimalItem("喜樂羊", "sheep", R.drawable.sheep),
            AnimalItem("平安鴿", "dove", R.drawable.dove)
        )
    }

    var selectedAnimal by remember { mutableStateOf(animals.first()) }
    var statusText by remember { mutableStateOf("請在畫布塗鴉，再按「辨識」") }
    var strokes by remember { mutableStateOf<List<List<StrokePoint>>>(emptyList()) }
    var currentStroke by remember { mutableStateOf<List<StrokePoint>>(emptyList()) }

    fun clearCanvas(message: String = "請在畫布塗鴉，再按「辨識」") {
        strokes = emptyList()
        currentStroke = emptyList()
        statusText = message
    }

    Row(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFDF8FF))
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 左側：標題 + 捲動提示 + 可上下滑動並點選的動物圓圖
        Column(
            modifier = Modifier
                .width(165.dp)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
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
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(animals) { animal ->
                    val isSelected = animal.label == selectedAnimal.label
                    Image(
                        painter = painterResource(id = animal.drawableRes),
                        contentDescription = animal.zhName,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(130.dp)
                            .clip(CircleShape)
                            .border(
                                width = if (isSelected) 3.dp else 1.dp,
                                color = if (isSelected) Color.Blue else Color.Transparent,
                                shape = CircleShape
                            )
                            .clickable {
                                selectedAnimal = animal
                                clearCanvas()
                            }
                    )
                }
            }
        }

        // 右側：按鈕與提示列 + 題目提示 + 可塗鴉藍框 Canvas
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        val hasStroke = strokes.isNotEmpty() || currentStroke.isNotEmpty()
                        statusText = if (!hasStroke) "請先塗鴉" else "已記錄筆畫，待第 5 題辨識"
                    },
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
                ) {
                    Text("辨識", color = Color.White, maxLines = 1, softWrap = false)
                }
                Button(
                    onClick = { clearCanvas("請在畫布塗鴉，再按「辨識」") },
                    shape = RoundedCornerShape(24.dp),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 6.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
                ) {
                    Text("清除", color = Color.White, maxLines = 1, softWrap = false)
                }
                Text(
                    text = statusText,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    modifier = Modifier.weight(1f)
                )
            }

            Text(
                text = "請畫出 ${selectedAnimal.zhName} (${selectedAnimal.label})",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(2.dp))

            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFFDF8FF))
                    .border(2.dp, Color.Blue)
                    .pointerInput(Unit) {
                        detectDragGestures(
                            onDragStart = { offset ->
                                currentStroke = listOf(
                                    StrokePoint(offset.x, offset.y, System.currentTimeMillis())
                                )
                            },
                            onDrag = { change, _ ->
                                change.consume()
                                currentStroke = currentStroke + StrokePoint(
                                    change.position.x,
                                    change.position.y,
                                    System.currentTimeMillis()
                                )
                            },
                            onDragEnd = {
                                if (currentStroke.isNotEmpty()) {
                                    strokes = strokes + listOf(currentStroke)
                                    currentStroke = emptyList()
                                }
                            },
                            onDragCancel = {
                                currentStroke = emptyList()
                            }
                        )
                    }
            ) {
                val drawStroke: (List<StrokePoint>) -> Unit = { pts ->
                    if (pts.size > 1) {
                        val path = Path().apply {
                            moveTo(pts.first().x, pts.first().y)
                            for (i in 1 until pts.size) {
                                lineTo(pts[i].x, pts[i].y)
                            }
                        }
                        drawPath(
                            path = path,
                            color = Color.Black,
                            style = Stroke(
                                width = 8f,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    } else if (pts.size == 1) {
                        drawCircle(
                            color = Color.Black,
                            radius = 4f,
                            center = Offset(pts.first().x, pts.first().y)
                        )
                    }
                }
                strokes.forEach(drawStroke)
                if (currentStroke.isNotEmpty()) {
                    drawStroke(currentStroke)
                }
            }
        }
    }
}