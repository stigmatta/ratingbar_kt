package site.odintsov.rating_bar

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore("app_prefs")

val LAUNCH_COUNT = intPreferencesKey("launch_count")

suspend fun incrementLaunchCount(context: Context): Int {
    return context.dataStore.edit {
        it[LAUNCH_COUNT] = (it[LAUNCH_COUNT] ?: 0) + 1
    }[LAUNCH_COUNT]!!
}
