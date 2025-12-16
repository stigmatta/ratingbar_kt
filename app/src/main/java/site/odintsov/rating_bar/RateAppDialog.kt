package site.odintsov.rating_bar

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RateAppDialog(
    onDismiss: () -> Unit,
    onLowRating: () -> Unit,
    onHighRating: () -> Unit
) {
    var rating by remember { mutableIntStateOf(0) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tell us what you think") },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("How do you like the app?")
                Spacer(Modifier.height(12.dp))
                RatingBar(rating = rating) {
                    rating = it
                }
            }
        },
        confirmButton = {
            Button(
                enabled = rating > 0,
                onClick = {
                    if (rating <= 3) onLowRating()
                    else onHighRating()
                }
            ) {
                Text("Continue")
            }
        }
    )
}
