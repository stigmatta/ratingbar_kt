package site.odintsov.rating_bar

import android.content.Context
import android.content.Intent
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.core.net.toUri

fun openPlayMarket(context: Context) {
    val intent = Intent(
        Intent.ACTION_VIEW,
        "https://play.google.com/store/apps/details?id=com.whatsapp".toUri()
    )
    context.startActivity(intent)
}


@Composable
fun GoToPlayMarketDialog(
    context: Context,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Enjoying the app?") },
        text = { Text("Please rate us on Play Market!") },
        confirmButton = {
            Button(onClick = {
                openPlayMarket(context)
                onDismiss()
            }) {
                Text("Go to Play Market")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Later")
            }
        }
    )
}
