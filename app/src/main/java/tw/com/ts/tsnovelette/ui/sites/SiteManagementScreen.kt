package tw.com.ts.tsnovelette.ui.sites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import tw.com.ts.tsnovelette.BuildConfig

@Composable
fun SiteManagementScreen(
    viewModel: SiteManagementViewModel = hiltViewModel()
) {
    val sites by viewModel.allSites.collectAsState()
    val showDebugInfo by viewModel.showDebugInfo.collectAsState()

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("系統設定", style = MaterialTheme.typography.headlineSmall)
        
        if (BuildConfig.DEBUG) {
            Card(
                modifier = Modifier.padding(vertical = 16.dp).fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp).fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("顯示測試資訊", style = MaterialTheme.typography.titleMedium)
                        Text("搜尋時顯示各站點連線詳細狀態 (僅 Debug 版可見)", style = MaterialTheme.typography.bodySmall)
                    }
                    Switch(
                        checked = showDebugInfo,
                        onCheckedChange = { viewModel.setShowDebugInfo(it) }
                    )
                }
            }
        }

        Text("書庫來源管理", style = MaterialTheme.typography.titleLarge)
        Text("勾選後將在搜尋時嘗試抓取該站點", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
        
        Spacer(Modifier.height(16.dp))

        LazyColumn(Modifier.fillMaxSize()) {
            items(sites) { site ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(site.name, style = MaterialTheme.typography.titleMedium)
                        Text(site.description, style = MaterialTheme.typography.bodySmall)
                    }
                    Switch(
                        checked = site.isEnabled,
                        onCheckedChange = { viewModel.toggleSite(site) }
                    )
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f))
            }
        }
    }
}
