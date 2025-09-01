package com.kmitl.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kmitl.myapplication.ui.theme.MyApplicationTheme

class CreateCardActivity : ComponentActivity() {

    companion object {
        const val EXTRA_CARD = "extra_birthday_card"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                Surface(Modifier.fillMaxSize()) {
                    CreateCardScreen(
                        onCreate = { to, date, from ->
                            val card = BirthdayInfo(
                                toName = to.trim(),
                                date = date.trim(),
                                fromName = from.trim()
                            )
                            startActivity(
                                Intent(this, MainActivity::class.java).apply {
                                    putExtra(EXTRA_CARD, card) // ส่งแบบ Parcelable
                                }
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun CreateCardScreen(onCreate: (String, String, String) -> Unit) {
    var to by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var from by remember { mutableStateOf("") }

    val fieldShape = RoundedCornerShape(8.dp)
    val fieldColors = TextFieldDefaults.colors(
        focusedContainerColor = Color(0xFFF1F7E8),
        unfocusedContainerColor = Color(0xFFF1F7E8),
        focusedIndicatorColor = Color(0xFF9CCC65),
        unfocusedIndicatorColor = Color(0xFFBBD7A5),
        cursorColor = Color(0xFF4CAF50)
    )

    val labelPink = Color(0xFFD70277) // สีชมพูของ label

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEAFBD7)) // เขียวอ่อนพื้นหลัง
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth(0.92f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // หัวเรื่อง
            Text(
                text = "Create Birthday Card",
                fontSize = 36.sp,
                color = Color(0xFFFF1744),
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            // แถว 1: To
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Happy Birthday to:",
                    color = labelPink,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(end = 8.dp)
                )
                OutlinedTextField(
                    value = to,
                    onValueChange = { to = it },
                    singleLine = true,
                    placeholder = { Text("Enter Your Name") },
                    shape = fieldShape,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(12.dp))

            // แถว 2: Date
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Date:",
                    color = labelPink,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(end = 8.dp)
                )
                OutlinedTextField(
                    value = date,
                    onValueChange = { date = it },
                    singleLine = true,
                    placeholder = { Text("Enter date: Ex. 18-03-2568") },
                    shape = fieldShape,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(12.dp))

            // แถว 3: From
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "From:",
                    color = labelPink,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(end = 8.dp)
                )
                OutlinedTextField(
                    value = from,
                    onValueChange = { from = it },
                    singleLine = true,
                    placeholder = { Text("Enter Your Name") },
                    shape = fieldShape,
                    colors = fieldColors,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(24.dp))

            // ปุ่ม Create
            Button(
                onClick = { onCreate(to.trim(), date.trim(), from.trim()) },
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6C4DCE))
            ) {
                Text("Create")
            }
        }
    }
}
