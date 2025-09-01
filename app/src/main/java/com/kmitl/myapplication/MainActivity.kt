package com.kmitl.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kmitl.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ รับเป็น Parcelable เดียว
        val card: BirthdayInfo? = intent.getParcelableExtra(CreateCardActivity.EXTRA_CARD)

        val toName   = card?.toName   ?: "Emma"
        val dateText = card?.date     ?: "12-3-68"
        val fromName = card?.fromName ?: "Emma"

        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GreetingImage(
                        message = "Happy\nBirthday\n$toName!",
                        dateText = dateText,
                        from = "From $fromName"
                    )
                }
            }
        }
    }
}

@Composable
fun GreetingText(
    message: String,
    dateText: String,
    from: String,
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(16.dp)
    ) {
        Text(
            text = message,
            fontSize = 90.sp,
            lineHeight = 100.sp,
            color = Color(0xFFD70277),
            textAlign = TextAlign.Center
        )

        Text(
            text = dateText,
            fontSize = 40.sp,
            fontStyle = FontStyle.Italic,
            color = Color.Black,
            modifier = Modifier
                .padding(top = 16.dp)
                .align(Alignment.CenterHorizontally)
        )

        Text(
            text = from,
            fontSize = 40.sp,
            color = Color(0xFF2962FF),
            fontStyle = FontStyle.Italic,
            modifier = Modifier
                .padding(top = 8.dp, end = 8.dp)
                .align(Alignment.End)
        )
    }
}

@Composable
fun GreetingImage(
    message: String,
    dateText: String,
    from: String,
    modifier: Modifier = Modifier
) {
    Box(modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.androidparty),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        GreetingText(
            message = message,
            dateText = dateText,
            from = from,
            modifier = Modifier.fillMaxSize()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun BirthdayCardPreview() {
    MyApplicationTheme {
        GreetingImage(
            message = stringResource(R.string.happy_birthday_text),
            dateText = stringResource(R.string.date_text, "12-3-68"),
            from = stringResource(R.string.signature_text)
        )
    }
}
