package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends l implements Runnable {
    public ListenableFuture a;

    @Override // com.google.common.util.concurrent.s
    public final void afterDone() {
        this.a = null;
    }

    @Override // com.google.common.util.concurrent.s
    public final String pendingToString() {
        ListenableFuture listenableFuture = this.a;
        if (listenableFuture == null) {
            return null;
        }
        return "delegate=[" + listenableFuture + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.a;
        if (listenableFuture != null) {
            setFuture(listenableFuture);
        }
    }
}
