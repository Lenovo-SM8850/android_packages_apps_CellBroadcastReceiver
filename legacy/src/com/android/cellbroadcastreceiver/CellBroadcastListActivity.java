// SPDX-License-Identifier: Apache-2.0

package com.android.cellbroadcastreceiver;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;

/** Opens alert history for clients that still target the pre-Mainline component. */
public final class CellBroadcastListActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            startActivity(new Intent(Intent.ACTION_MAIN).setClassName(
                    "com.android.cellbroadcastreceiver.module",
                    "com.android.cellbroadcastreceiver.CellBroadcastListActivity"));
        } catch (ActivityNotFoundException ignored) {
            // The module may be disabled for this user.
        } finally {
            finish();
        }
    }
}
