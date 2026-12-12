/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.ayn.lights

import android.os.Bundle
import com.android.settingslib.widget.SettingsBasePreferenceFragment
import org.lineageos.settings.ayn.R
import org.lineageos.settings.ayn.utils.LightUtils

class RGBLightingSettingsFragment : SettingsBasePreferenceFragment() {

    private lateinit var controller: RGBLightingController

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.rgb_lighting_panel, rootKey)
        controller = RGBLightingController(preferenceScreen)
        if (LightUtils.isMono) {
            activity?.setTitle(R.string.gamepad_lights_lighting_title)
        }
    }
}
