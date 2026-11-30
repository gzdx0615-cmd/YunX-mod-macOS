package com.yunx.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.yunx.app.ui.BackHandler
import com.yunx.app.util.DesktopActions

/** Attribution and legal notices, without donation, group-chat or promotional content. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OpenSourceCreditsScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    Scaffold(topBar = {
        TopAppBar(title = { Text("开源致谢") }, navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "返回") }
        })
    }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("YunX-Z · 开源来源与许可", style = MaterialTheme.typography.headlineSmall)
            Text("感谢原作者与所有开源贡献者。YunX-Z 在原项目基础上独立维护，不代表原项目官方版本。",
                style = MaterialTheme.typography.bodyLarge)
            SourceCredit("CYQawa · YunX", "原始 Android 项目", "https://github.com/CYQawa/YunX")
            SourceCredit("tidain · YunX-Desktop", "Windows 桌面实现与功能来源", "https://github.com/tidain/YunX-Desktop")
            SourceCredit("QYss777 · YunX-macOS", "macOS 移植基础", "https://github.com/QYss777/YunX-macOS")
            SourceCredit("gzdx0615-cmd · YunX-Z", "桌面功能补齐与 macOS 深度适配，新增 X 解析，持续维护与版本发布", "https://github.com/gzdx0615-cmd/YunX-mod-macOS")
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("版权与 GNU AGPL-3.0", style = MaterialTheme.typography.titleMedium)
                    Text("原有代码的版权仍归各原作者所有；源码中的版权声明和许可证继续保留。\n" +
                        "Windows 来源版权声明：Copyright (C) 2026 tidain。其他来源以原仓库声明为准。\n" +
                        "本分支及其修改遵循 GNU AGPL-3.0，完整对应源码可通过上方仓库获取。")
                    Text("本软件按现状提供，不作任何担保。使用与分发权利、义务及免责范围以完整许可证为准。")
                    TextButton(onClick = { DesktopActions.openUrl("https://github.com/gzdx0615-cmd/YunX-mod-macOS/blob/main/LICENSE") }) {
                        Text("查看完整 AGPL-3.0 许可证")
                    }
                }
            }
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("第三方组件", style = MaterialTheme.typography.titleMedium)
                    Text("使用 Kotlin、Compose、JCEF、JavaFX、SQLite、OkHttp 等开源组件。各组件沿用其原有许可证；随包许可证和 FFmpeg 私有安装许可证继续保留。")
                }
            }
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SourceCredit(title: String, description: String, url: String) {
    Card(onClick = { DesktopActions.openUrl(url) }, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(description, style = MaterialTheme.typography.bodyMedium)
            Text(url.removePrefix("https://"), style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary)
        }
    }
}
