package com.vieensourires.tv.server

import java.net.Inet4Address
import java.net.NetworkInterface

/** Adresse IPv4 du réseau de la maison (Wi-Fi ou câble), ou null. */
fun localIpv4(): String? =
    NetworkInterface.getNetworkInterfaces().asSequence()
        .filter { it.isUp && !it.isLoopback }
        .sortedByDescending { it.name.startsWith("wlan") || it.name.startsWith("eth") }
        .flatMap { it.inetAddresses.asSequence() }
        .filterIsInstance<Inet4Address>()
        .firstOrNull { it.isSiteLocalAddress }
        ?.hostAddress
