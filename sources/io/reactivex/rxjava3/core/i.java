package io.reactivex.rxjava3.core;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i implements io.reactivex.rxjava3.disposables.b {
    public abstract io.reactivex.rxjava3.disposables.b a(Runnable runnable, long j, TimeUnit timeUnit);

    public void c(Runnable runnable) {
        a(runnable, 0L, TimeUnit.NANOSECONDS);
    }
}
