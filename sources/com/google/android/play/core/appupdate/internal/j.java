package com.google.android.play.core.appupdate.internal;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import androidx.appcompat.app.h0;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class j {
    public final k a;
    public final IntentFilter b;
    public final Context c;
    public final HashSet d = new HashSet();
    public h0 e = null;

    public j(k kVar, IntentFilter intentFilter, Context context) {
        this.a = kVar;
        this.b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext != null ? applicationContext : context;
    }

    public final void a() {
        h0 h0Var;
        HashSet hashSet = this.d;
        boolean zIsEmpty = hashSet.isEmpty();
        Context context = this.c;
        if (!zIsEmpty && this.e == null) {
            h0 h0Var2 = new h0(this, 3);
            this.e = h0Var2;
            int i = Build.VERSION.SDK_INT;
            IntentFilter intentFilter = this.b;
            if (i >= 33) {
                context.registerReceiver(h0Var2, intentFilter, 2);
            } else {
                context.registerReceiver(h0Var2, intentFilter);
            }
        }
        if (!hashSet.isEmpty() || (h0Var = this.e) == null) {
            return;
        }
        context.unregisterReceiver(h0Var);
        this.e = null;
    }
}
