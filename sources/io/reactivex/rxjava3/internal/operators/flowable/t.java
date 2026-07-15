package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements Runnable {
    public final org.reactivestreams.a a;
    public final long b;

    public t(long j, org.reactivestreams.a aVar) {
        this.a = aVar;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.request(this.b);
    }
}
