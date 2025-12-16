package site.odintsov.rating_bar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import site.odintsov.rating_bar.ui.theme.Rating_barTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Rating_barTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}



@Composable
fun MainScreen(
    modifier: Modifier = Modifier
) {

    var showRateDialog by remember { mutableStateOf(false) }
    var showFeedbackChoice by remember { mutableStateOf(false) }
    var showFeedback by remember { mutableStateOf(false) }
    var showMarket by remember { mutableStateOf(false) }

    val context = LocalContext.current
    var launchCount by remember { mutableStateOf(0) }

    LaunchedEffect(Unit) {
        launchCount = incrementLaunchCount(context)
        if (launchCount > 5) showRateDialog = true
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "App launched: $launchCount times",
            fontSize = 20.sp
        )
    }

    if (showRateDialog) {
        RateAppDialog(
            onDismiss = { showRateDialog = false },
            onLowRating = {
                showRateDialog = false
                showFeedbackChoice = true
            },
            onHighRating = {
                showRateDialog = false
                showMarket = true
            }
        )
    }

    if (showFeedbackChoice) {
        FeedbackChoiceDialog(
            onLeaveFeedback = {
                showFeedbackChoice = false
                showFeedback = true
            },
            onDismiss = { showFeedbackChoice = false }
        )
    }

    if (showFeedback) {
        FeedbackDialog {
            showFeedback = false
        }
    }

    if (showMarket) {
        GoToPlayMarketDialog(
            context = context,
            onDismiss = { showMarket = false }
        )
    }
}
