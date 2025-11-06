package com.example.learntogetherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learntogetherapp.ui.theme.LearnTogetherAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearnTogetherAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LearnTogether(
                        heading = stringResource(R.string.article_heading),
                        paraOne = stringResource(R.string.paragraph_one),
                        paraTwo = stringResource(R.string.paragraph_second),
                    )
                }
            }
        }
    }
}

@Composable
fun LearnTogether(heading: String, paraOne: String, paraTwo: String, modifier: Modifier = Modifier){
    Column(
        modifier = modifier
    ) {
        Image(
            painter = painterResource(R.drawable.bg_compose_background),
            contentScale = ContentScale.FillWidth,
            modifier = Modifier.padding(top = 36.dp),
            contentDescription = null
        )
        Article(
            heading = heading,
            paraOne = paraOne,
            paraTwo = paraTwo,
            modifier = Modifier
                .padding(16.dp)
        )
    }
}

@Composable
fun Article(heading: String, paraOne: String, paraTwo: String, modifier: Modifier = Modifier) {
    Column {
        Text(
            text = heading,
            fontSize = 24.sp,
            textAlign = TextAlign.Justify,
            modifier = modifier
        )
        Text(
            text = paraOne,
            textAlign = TextAlign.Justify,
            modifier = modifier
        )
        Text(
            text = paraTwo,
            textAlign = TextAlign.Justify,
            modifier = modifier
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LearnTogetherAppTheme {
        LearnTogether(
            heading = stringResource(R.string.article_heading),
            paraOne = stringResource(R.string.paragraph_one),
            paraTwo = stringResource(R.string.paragraph_second)
        )
    }
}