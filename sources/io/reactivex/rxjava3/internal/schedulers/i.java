package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends io.reactivex.rxjava3.core.j {
    public static final l b = new l("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())), false);
    public final ThreadFactory a = b;

    @Override // io.reactivex.rxjava3.core.j
    public final io.reactivex.rxjava3.core.i a() {
        return new j(this.a);
    }
}
