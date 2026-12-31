package app.slipnet.presentation.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties

private val SlipPurple = Color(0xFF762BFF)
private val SlipNavy = Color(0xFF10172B)
private val SlipPanel = Color(0xFF19233B)

@Composable
internal fun ConnectingDialog(onCancel: () -> Unit) {
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 26.dp),
            shape = RoundedCornerShape(28.dp),
            color = SlipNavy,
            tonalElevation = 12.dp
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Box(
                    modifier = Modifier.size(124.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(116.dp),
                        color = SlipPurple,
                        trackColor = SlipPurple.copy(alpha = 0.16f),
                        strokeWidth = 5.dp
                    )
                    Box(
                        modifier = Modifier.size(86.dp).background(SlipPurple.copy(alpha = 0.16f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Shield, contentDescription = null, tint = Color.White, modifier = Modifier.size(62.dp))
                        Icon(Icons.Default.Lock, contentDescription = null, tint = Color.White, modifier = Modifier.size(25.dp))
                    }
                }

                Text(
                    "กำลังเชื่อมต่อ VPN...",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )

                Column(
                    modifier = Modifier.fillMaxWidth().background(SlipPanel, RoundedCornerShape(18.dp)).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    ConnectingStep("เตรียมการเชื่อมต่อ Proxy")
                    ConnectingStep("กำลังเชื่อมต่อ SSH / OpenVPN")
                    ConnectingStep("กำลังตั้งค่าเส้นทางเครือข่าย", active = true)
                }

                Button(
                    onClick = onCancel,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SlipPurple, contentColor = Color.White)
                ) {
                    Text("ยกเลิก")
                }
            }
        }
    }
}

@Composable
private fun ConnectingStep(label: String, active: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        if (active) {
            CircularProgressIndicator(modifier = Modifier.size(20.dp), color = SlipPurple, strokeWidth = 2.dp)
        } else {
            Icon(Icons.Default.Check, contentDescription = null, tint = SlipPurple, modifier = Modifier.size(20.dp))
        }
        Text(label, color = Color.White, style = MaterialTheme.typography.bodyMedium)
    }
}
