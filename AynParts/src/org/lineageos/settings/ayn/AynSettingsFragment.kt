/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.settings.ayn

import android.os.Bundle
import androidx.preference.Preference
import androidx.preference.PreferenceCategory
import com.android.settingslib.widget.SettingsBasePreferenceFragment
import org.lineageos.settings.ayn.utils.CalibrationUtils
import org.lineageos.settings.ayn.utils.LightUtils

class AynSettingsFragment :
    SettingsBasePreferenceFragment(), Preference.OnPreferenceChangeListener {

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.ayn_panel, rootKey)

        if (!CalibrationUtils.hasAnalogTriggers) {
            findPreference<Preference>(KEY_GAMEPAD_TRIGGER_CALIBRATION)?.let {
                it.parent?.removePreference(it)
            }
        }

        if (!LightUtils.supportsRGB) {
            findPreference<PreferenceCategory>(KEY_GAMEPAD_LIGHTS_CATEGORY)?.let {
                preferenceScreen.removePreference(it)
            }
        } else if (LightUtils.isMono) {
            findPreference<Preference>(KEY_GAMEPAD_RGB_LIGHTS)?.apply {
                setTitle(R.string.gamepad_lights_lighting_title)
                setSummary(R.string.gamepad_lights_lighting_summary)
            }
        }
    }

    override fun onPreferenceChange(preference: Preference, newValue: Any?): Boolean {
        return true
    }

    companion object {
        private const val KEY_GAMEPAD_LIGHTS_CATEGORY = "gamepad_lights_category"
        private const val KEY_GAMEPAD_RGB_LIGHTS = "gamepad_rgb_lights"
        private const val KEY_GAMEPAD_TRIGGER_CALIBRATION = "gamepad_trigger_calibration"
    }
}
