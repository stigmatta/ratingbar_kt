package site.odintsov.rating_bar

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable

@Composable
fun FeedbackChoiceDialog(
    onLeaveFeedback: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Help us improve") },
        text = { Text("Would you like to leave feedback?") },
        confirmButton = {
            TextButton(onClick = onLeaveFeedback) {
                Text("Leave feedback")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("No thanks")
            }
        }
    )
}
