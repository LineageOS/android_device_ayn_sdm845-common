/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.ayn.utils

import android.content.Context
import org.lineageos.settings.ayn.R

object LightUtils {

    val supportsRGB: Boolean
        get() =
            NodeUtils.exists("/sys/class/leds/left:stick") ||
                NodeUtils.exists("/sys/class/leds/left:stick:0")

    val supportsStickPerLed: Boolean
        get() = NodeUtils.exists("/sys/class/leds/left:stick:0")

    val supportsStrip: Boolean
        get() = NodeUtils.exists("/sys/class/leds/left:strip")

    /** Lights that can only be switched on and off, like the GPIO LEDs of the Odin */
    val isMono: Boolean
        get() =
            supportsRGB &&
                !NodeUtils.exists("/sys/class/leds/left:stick/multi_intensity") &&
                !NodeUtils.exists("/sys/class/leds/left:stick:0/multi_intensity")

    /** Mono lights: left:strip, left:stick, right:strip and right:stick */
    val monoNodes: List<String>
        get() =
            listOf("left:strip", "left:stick", "right:strip", "right:stick").filter {
                NodeUtils.exists("/sys/class/leds/$it")
            }

    fun applyMono(node: String, on: Boolean) {
        val path = "/sys/class/leds/$node"
        val max = if (on) NodeUtils.read("$path/max_brightness") ?: "1" else "0"
        NodeUtils.write("$path/brightness", max)
    }

    fun applyToHardware(nodeString: String, kernelColorValue: String, brightness: Int) {
        nodeString
            .split(" ")
            .filter { it.isNotEmpty() }
            .forEach { node ->
                val path = "/sys/class/leds/${node.trim()}"
                if (NodeUtils.exists(path)) {
                    NodeUtils.write("$path/multi_intensity", kernelColorValue)
                    NodeUtils.write("$path/brightness", brightness.toString())
                }
            }
    }

    fun turnOffAll(context: Context) {
        val nodes = context.resources.getStringArray(R.array.rgb_preference_nodes)
        applyToHardware(nodes[0], "0 0 0", 0)
    }
}
