package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends l {
    public static final s0 a;

    static {
        a = s.GENERATE_CANCELLATION_CAUSES ? null : new s0();
    }

    public s0() {
        cancel(false);
    }
}
