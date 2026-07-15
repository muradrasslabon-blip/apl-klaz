package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i implements Runnable {
    public final s a;
    public final ListenableFuture b;

    public i(s sVar, ListenableFuture listenableFuture) {
        this.a = sVar;
        this.b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.a;
        if (sVar.value != this) {
            return;
        }
        if (s.ATOMIC_HELPER.b(sVar, this, s.f(this.b))) {
            s.c(sVar, false);
        }
    }
}
