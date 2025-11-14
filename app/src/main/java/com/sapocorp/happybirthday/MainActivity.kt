package com.sapocorp.happybirthday

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PresentationCard()
            // ComposeChallenge()
            // TaskCompleted(modifier = Modifier.fillMaxSize())
            // ComposeArticle(modifier = Modifier.fillMaxSize())
//            HappyBirthdayTheme {
//                Surface(
//                    modifier = Modifier.fillMaxSize(),
//                    color = MaterialTheme.colorScheme.background
//                ) {
//                    GreetingImage(
//                        message = stringResource(R.string.happy_birthday_text),
//                        from = "from Emma",
//                        modifier = Modifier.padding(8.dp)
//                    )
//                }
//            }
        }
    }
}

@Composable
fun PresentationCard(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier
            .fillMaxSize(),
        color = Color(0xFFd7f1d6)
    ) {
        PresentationCardContent()
        //PresentationCardFooter()
    }
}

@Composable
fun PresentationCardContent(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(16.dp)
    ) {
        AndroidLogo()
        Text(
            text = "Anthony Avila",
            fontSize = 32.sp,
            modifier = modifier.padding(top = 16.dp, bottom = 8.dp)
        )
        Text(
            text = "Android Developer Extraordinaire",
            fontSize = 16.sp,
            color = Color(0xFF366c33),
            fontWeight = FontWeight.ExtraBold,
        )
    }
    Column(
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        PresentationCardFooter(
            text = "+34 123 456 789",
            icon = Icons.Filled.Call,
            modifier = modifier.padding(top = 16.dp)
        )

        PresentationCardFooter(
            text = "@AndroidDev",
            icon = Icons.Filled.Share,
            modifier = modifier.padding(top = 8.dp)
        )

        PresentationCardFooter(
            text = "anthony.avila101@alu.ulpgc.es",
            icon = Icons.Filled.Email,
            modifier = modifier.padding(top = 8.dp)
        )

    }
}

@Composable
fun PresentationCardFooter(text: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            icon,
            "telephone icon",
            tint = Color(0xFF366c33),
            modifier = modifier.padding(end = 8.dp)
                .align(Alignment.CenterVertically)
        )
        Text(
            text = text,
            fontSize = 14.sp,
            color = Color(0xFF366c33),
            modifier = modifier.align(Alignment.CenterVertically)
        )
    }
}


@Composable
fun AndroidLogo(modifier: Modifier = Modifier) {
    val icon = painterResource(R.drawable.android_icon)
    Surface(
        color = Color(0xFF173057)
    ) {
        Column (
            modifier = modifier.padding(16.dp)
        ) {
            Icon(
                painter = icon,
                contentDescription = "android logo",
                tint = Color(0xFF67e689),
                modifier = modifier
                    .width(64.dp)
                    .height(64.dp)
                    .align(Alignment.CenterHorizontally)
            )
            Text(
                text = "android",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = modifier
                    .align(Alignment.CenterHorizontally)
            )
        }
    }
}


@Composable
fun ComposeChallenge(modifier: Modifier = Modifier) {
    val padding = 8.dp
    Column(
        modifier = modifier
            .fillMaxWidth()
    ) {
        Row (modifier = Modifier.weight(1f)) {
            ComposeCard(
                title = stringResource(R.string.title_composable_top_left),
                content = stringResource(R.string.content_composable_top_left),
                bgColor = Color(0xFFEADDFF),
                padding = padding,
                modifier = Modifier.weight(1f)
            )
            ComposeCard(
                title = stringResource(R.string.title_composable_top_right),
                content = stringResource(R.string.content_composable_top_right),
                bgColor = Color(0xFFD0BCFF),
                padding = padding,
                modifier = Modifier.weight(1f)
            )
        }
        Row (modifier = Modifier.weight(1f)) {
            ComposeCard(
                title = stringResource(R.string.title_composable_bottom_left),
                content = stringResource(R.string.content_composable_bottom_left),
                bgColor = Color(0xFFB69DF8),
                padding = padding,
                modifier = Modifier.weight(1f)
            )
            ComposeCard(
                title = stringResource(R.string.title_composable_bottom_right),
                content = stringResource(R.string.content_composable_bottom_right),
                bgColor = Color(0xFFF6EDFF),
                padding = padding,
                modifier = Modifier.weight(1f)
            )
        }
   }
}

@Composable
fun ComposeCard(title: String, content: String, bgColor: Color, padding: Dp, modifier: Modifier = Modifier) {
    Surface(
        color = bgColor,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            verticalArrangement = Arrangement.Center,
            modifier = modifier.padding(16.dp),
        ) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(bottom = padding)
                    .align(Alignment.CenterHorizontally)
            )
            Text(
                text = content,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}

@Composable
fun TaskCompleted(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.ic_task_completed)
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
    ) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Text(
            text = stringResource(R.string.all_tasks_completed_message),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(top = 24.dp, bottom = 8.dp)
                .align(Alignment.CenterHorizontally)
        )
        Text(
            text = stringResource(R.string.nice_work_message),
            fontSize = 16.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun ComposeArticle(modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.bg_compose_background)
    Column(modifier = modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Fit,
        )
        TextArticle(
            modifier = Modifier
                .fillMaxSize()
        )
    }
}

@Composable
fun TextArticle(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.jetpack_compose_tutorial_title),
            fontSize = 24.sp,
            lineHeight = 40.sp,
            textAlign = TextAlign.Start,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = stringResource(R.string.jetpack_compose_tutorial_p1),
            fontSize = 16.sp,
            lineHeight = 24.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
        )
        Text(
            text = stringResource(R.string.jetpack_compose_tutorial_p2),
            fontSize = 16.sp,
            lineHeight = 24.sp,
            textAlign = TextAlign.Justify,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier,
    ) {
        Text(
            text = message,
            fontSize = 100.sp,
            lineHeight = 116.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = from,
            fontSize = 36.sp,
            modifier = Modifier
                .padding(end = 16.dp)
                .align(alignment = Alignment.CenterHorizontally)
        )
    }
}

@Composable
fun GreetingImage(message: String, from: String, modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.androidparty)
    Box(modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            alpha = 0.5f
        )
        GreetingText(message = message, from = from, modifier = Modifier
            .fillMaxSize()
            .padding(8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun BirthdayCardPreview() {
    PresentationCard()
// ComposeChallenge()
// TaskCompleted(modifier = Modifier.fillMaxSize())
// ComposeArticle(modifier = Modifier.fillMaxSize())
//    HappyBirthdayTheme {
//        GreetingImage(
//            message = stringResource(R.string.happy_birthday_text),
//            from = stringResource(R.string.signature_text)
//        )
//    }
}