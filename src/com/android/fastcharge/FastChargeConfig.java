/*
 * SPDX-FileCopyrightText: 2025 kenway214
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.fastcharge;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.UserHandle;
import androidx.preference.PreferenceManager;
import com.android.fastcharge.utils.FileUtils;

public class FastChargeConfig {

    private static FastChargeConfig instance = null;

    public static FastChargeConfig getInstance(Context context) {

        if (instance == null) {
            instance = new FastChargeConfig(context.getApplicationContext());
        }

        return instance;
    }

    public static final String FASTCHARGE_KEY = "wired_charging_mode";

    private static final String RESTRICT_CHARGING = "/sys/class/qcom-battery/restrict_chg";
    private static final String RESTRICTED_CURRENT = "/sys/class/qcom-battery/restrict_cur";

    public static final String MODE_SLOW = "12";
    public static final String MODE_FAST = "9";
    public static final String MODE_SUPER_FAST = "0";

    public static final String ACTION_FAST_CHARGE_SERVICE_CHANGED = "com.android.fastcharge.FAST_CHARGE_SERVICE_CHANGED";
    public static final String EXTRA_FAST_CHARGE_MODE = "fastchargingmode";

    private FastChargeConfig(Context context) {
    }

    public boolean isSupported() {
        return UserHandle.myUserId() == UserHandle.USER_SYSTEM
                && FileUtils.isFileReadable(RESTRICT_CHARGING)
                && FileUtils.isFileWritable(RESTRICT_CHARGING)
                && FileUtils.isFileReadable(RESTRICTED_CURRENT)
                && FileUtils.isFileWritable(RESTRICTED_CURRENT);
    }

    public boolean isModeApplied(String mode) {
        String enabled = FileUtils.readOneLine(RESTRICT_CHARGING);
        if (MODE_SUPER_FAST.equals(mode)) {
            return "0".equals(enabled);
        }
        String current = currentForMode(mode);
        return current != null && "1".equals(enabled)
                && current.equals(FileUtils.readOneLine(RESTRICTED_CURRENT));
    }

    public boolean applyMode(String mode) {
        if (!isSupported()) return false;
        if (isModeApplied(mode)) return true;

        if (MODE_SUPER_FAST.equals(mode)) {
            return FileUtils.writeLine(RESTRICT_CHARGING, "0") && isModeApplied(mode);
        }

        String current = currentForMode(mode);
        return current != null && FileUtils.writeLine(RESTRICTED_CURRENT, current)
                && FileUtils.writeLine(RESTRICT_CHARGING, "1") && isModeApplied(mode);
    }

    private String currentForMode(String mode) {
        if (MODE_SLOW.equals(mode)) return "1000000";
        if (MODE_FAST.equals(mode)) return "2500000";
        return null;
    }

    public String getCurrentMode(Context context) {
        SharedPreferences sharedPrefs = PreferenceManager.getDefaultSharedPreferences(context);
        String savedMode = sharedPrefs.getString(FASTCHARGE_KEY, MODE_SUPER_FAST);
        if (MODE_SLOW.equals(savedMode) || "slow".equals(savedMode)) {
            return MODE_SLOW;
        }
        if (MODE_FAST.equals(savedMode) || "fast".equals(savedMode)) {
            return MODE_FAST;
        }
        return MODE_SUPER_FAST;
    }
}
