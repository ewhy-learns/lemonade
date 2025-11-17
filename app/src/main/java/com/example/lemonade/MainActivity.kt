package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.lemonade.ui.theme.LemonadeTheme

enum class Steps {
    TREE,
    SQUEEZE,
    DRINK,
    EMPTY
}
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                LemonadeApp()
            }
        }
    }
}

@Composable
fun LemonadeSteps(modifier: Modifier = Modifier) {
    var step by remember { mutableStateOf(Steps.TREE) }
    var squeezes by remember { mutableStateOf(0)}


    val imageResource = when (step) {
        Steps.TREE -> R.drawable.lemon_tree
        Steps.SQUEEZE -> R.drawable.lemon_squeeze
        Steps.DRINK -> R.drawable.lemon_drink
        else -> R.drawable.lemon_restart
    }

    val textResource = when (step) {
        Steps.TREE -> R.string.lemon_tree_text
        Steps.SQUEEZE -> R.string.lemon_squeeze_text
        Steps.DRINK -> R.string.lemon_drink_text
        else -> R.string.lemon_restart_text
    }

    val contentDescriptionResource = when (step) {
        Steps.TREE -> R.string.lemon_tree_name
        Steps.SQUEEZE -> R.string.lemon_content_name
        Steps.DRINK -> R.string.lemon_drink_name
        else -> R.string.lemon_restart_name
    }

    Column (
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = {
                step = when (step) {
                    Steps.TREE -> Steps.SQUEEZE
                    Steps.SQUEEZE -> {
                        squeezes++
                        if (squeezes > (2..4).random()) {
                            squeezes = 0
                            Steps.DRINK
                        }
                        else {
                            Steps.SQUEEZE
                        }
                    }
                    Steps.DRINK -> Steps.EMPTY
                    else -> Steps.TREE
                }
            },
            shape = RoundedCornerShape(dimensionResource(R.dimen.button_corner_radius)),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
        ) {

            Image(
                painter = painterResource(imageResource),
                contentDescription = stringResource(contentDescriptionResource)
            )
        }
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.padding_vertical)))
        Text(stringResource(textResource) )
    }
}

@Preview(showBackground = true)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeApp() {
    LemonadeTheme {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(
                            text = "Lemonade",
                            fontWeight = FontWeight.Bold
                        )
                    },
                    colors = TopAppBarDefaults.largeTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                )
            }
        ) { }
        LemonadeSteps(
            modifier = Modifier
                .fillMaxSize()
                .wrapContentSize(Alignment.Center))
    }
}