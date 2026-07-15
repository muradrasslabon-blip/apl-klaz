package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class r {
    public static final r c = new r();
    public volatile Thread a;
    public volatile r b;

    public r() {
        s.ATOMIC_HELPER.g(this, Thread.currentThread());
    }
}
