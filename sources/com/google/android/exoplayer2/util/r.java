package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r {
    public static final r a = new r();

    public final t a(Looper looper, Handler.Callback callback) {
        return new t(new Handler(looper, callback));
    }
}
