package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final f b = new f(new androidx.concurrent.futures.b("Failure occurred while trying to finish a future.", 2));
    public final Throwable a;

    public f(Throwable th) {
        th.getClass();
        this.a = th;
    }
}
