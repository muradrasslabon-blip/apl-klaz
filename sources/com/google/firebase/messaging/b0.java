package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends BroadcastReceiver {
    public c0 a;

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        c0 c0Var = this.a;
        if (c0Var == null) {
            return;
        }
        if (c0Var.c()) {
            Log.isLoggable("FirebaseMessaging", 3);
            c0 c0Var2 = this.a;
            c0Var2.d.f.schedule(c0Var2, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.a = null;
        }
    }
}
