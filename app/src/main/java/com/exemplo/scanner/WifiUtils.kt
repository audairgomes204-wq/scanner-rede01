package com.exemplo.scanner

import android.content.Context
import android.net.wifi.WifiManager
import kotlin.math.pow

fun distanciaEstimadaMetros(rssi: Int, rssiA1m: Int = -45, expoente: Double = 2.5): Double =
    10.0.pow((rssiA1m - rssi) / (10 * expoente))

@Suppress("DEPRECATION")
fun rssiDoWifiAtual(context: Context): Int {
    val wifi = context.applicationContext
        .getSystemService(Context.WIFI_SERVICE) as WifiManager
    return wifi.connectionInfo.rssi
}
