package com.example.orientationtest

import android.os.Build
import androidx.annotation.RequiresApi
import android.location.LocationRequest as AndroidLocationRequest

data class LocationRequest(
  val interval: Long,
  val minUpdateIntervalMillis: Long,
  val maxUpdateDelayMillis: Long,
  val minUpdateDistanceMeters: Float,
  val priority: Int
) {
  /**
   * Transforms this LocationRequest into an android.location.LocationRequest using the builder.
   */
  @RequiresApi(Build.VERSION_CODES.S)
  fun toAndroidLocationRequest(): AndroidLocationRequest {
    return AndroidLocationRequest.Builder(interval)
      .setMinUpdateIntervalMillis(minUpdateIntervalMillis)
      .setMaxUpdateDelayMillis(maxUpdateDelayMillis)
      .setMinUpdateDistanceMeters(minUpdateDistanceMeters)
      .setQuality(mapPriorityToQuality(priority))
      .build()
  }

    private fun mapPriorityToQuality(priority: Int): Int {
        return when (priority) {
            1, 2, 3 -> 102 // BALANCED
            4, 5, 6 -> 100 // HIGH_ACCURACY
            else -> 102 // BALANCED
        }
    }
}
