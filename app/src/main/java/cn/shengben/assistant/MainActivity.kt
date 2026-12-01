package cn.shengben.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { AssistantApp() } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AssistantApp() {
    var tab by remember { mutableStateOf(0) }
    var question by remember { mutableStateOf("") }
    var solution by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    val mistakes = remember { mutableStateListOf<String>() }
    val tasks = remember { mutableStateListOf("复习函数与极限", "练习导数计算", "完成一道不定积分") }
    Scaffold(topBar = { TopAppBar(title = { Text("升本 AI 助手") }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            TabRow(selectedTabIndex = tab) {
                listOf("首页", "高数解题", "错题本", "复习计划").forEachIndexed { i, label ->
                    Tab(selected = tab == i, onClick = { tab = i }, text = { Text(label) })
                }
            }
            Spacer(Modifier.height(16.dp))
            when (tab) {
                0 -> {
                    Text("专升本学习助手", style = MaterialTheme.typography.headlineSmall)
                    Text("把每天的学习拆成可执行的小目标。")
                    Spacer(Modifier.height(12.dp))
                    Text("当前版本：0.1.0 · 开发预览")
                    Text("功能：高数题目记录、错题整理、复习任务。")
                }
                1 -> {
                    Text("输入一道高数题", style = MaterialTheme.typography.titleLarge)
                    OutlinedTextField(question, { question = it }, Modifier.fillMaxWidth(), label = { Text("题目内容") }, minLines = 3)
                    Button(onClick = { solution = if (question.isBlank()) "请先输入题目。" else "题目已记录。当前版本尚未接入 AI 数学求解服务，请先核对题目并保存。" }, Modifier.padding(top = 8.dp)) { Text("分析题目") }
                    if (solution.isNotBlank()) Text(solution, Modifier.padding(top = 12.dp))
                    Button(onClick = { if (question.isNotBlank()) mistakes.add(question); tab = 2 }, Modifier.padding(top = 8.dp)) { Text("加入错题本") }
                }
                2 -> {
                    Text("错题本", style = MaterialTheme.typography.titleLarge)
                    if (mistakes.isEmpty()) Text("还没有错题，遇到难题可以添加到这里。")
                    LazyColumn { items(mistakes) { item -> ListItem(headlineContent = { Text(item) }) } }
                }
                else -> {
                    Text("今日复习计划", style = MaterialTheme.typography.titleLarge)
                    tasks.forEachIndexed { index, task ->
                        var checked by remember { mutableStateOf(false) }
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Start) {
                            Checkbox(checked, { checked = it })
                            Text(task, Modifier.padding(top = 12.dp))
                        }
                    }
                    OutlinedTextField(note, { note = it }, Modifier.fillMaxWidth(), label = { Text("添加复习任务") })
                    Button(onClick = { if (note.isNotBlank()) { tasks.add(note); note = "" } }) { Text("添加任务") }
                }
            }
        }
    }
}
