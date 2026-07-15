package com.google.common.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b1 extends l implements Runnable {
    public final Runnable a;

    public b1(Runnable runnable) {
        runnable.getClass();
        this.a = runnable;
    }

    @Override // com.google.common.util.concurrent.s
    public final String pendingToString() {
        return "task=[" + this.a + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.run();
        } catch (Throwable th) {
            setException(th);
            throw th;
        }
    }
}
