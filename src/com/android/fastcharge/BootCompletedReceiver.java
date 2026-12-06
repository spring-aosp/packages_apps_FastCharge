/*
 * SPDX-FileCopyrightText: 2025 kenway214
 * SPDX-License-Identifier: Apache-2.0
 */

package com.android.fastcharge;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class BootCompletedReceiver extends BroadcastReceiver {
    private static final String TAG = "FastCharge";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (!Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) return;

        FastChargeConfig config = FastChargeConfig.getInstance(context);
        if (!config.isSupported()) return;

        if (!config.applyMode(config.getCurrentMode(context))) {
            Log.e(TAG, "Failed to restore charging mode");
        }
        context.startService(new Intent(context, FastChargeService.class));
    }
}
