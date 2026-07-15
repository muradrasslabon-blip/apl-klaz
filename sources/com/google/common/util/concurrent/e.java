package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final e c;
    public static final e d;
    public final boolean a;
    public final Throwable b;

    static {
        if (s.GENERATE_CANCELLATION_CAUSES) {
            d = null;
            c = null;
        } else {
            d = new e(false, null);
            c = new e(true, null);
        }
    }

    public e(boolean z, Throwable th) {
        this.a = z;
        this.b = th;
    }
}
