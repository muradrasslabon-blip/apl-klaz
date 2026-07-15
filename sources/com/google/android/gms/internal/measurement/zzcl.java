package com.google.android.gms.internal.measurement;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcl extends Handler {
    public zzcl() {
        Looper.getMainLooper();
    }

    public zzcl(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
