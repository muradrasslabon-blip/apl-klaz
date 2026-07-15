package io.reactivex.rxjava3.internal.operators.flowable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements io.reactivex.rxjava3.core.g, org.reactivestreams.a {
    public final io.reactivex.rxjava3.core.c a;
    public io.reactivex.rxjava3.disposables.b b;

    public f(io.reactivex.rxjava3.core.c cVar) {
        this.a = cVar;
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void c(io.reactivex.rxjava3.disposables.b bVar) {
        this.b = bVar;
        this.a.a(this);
    }

    @Override // org.reactivestreams.a
    public final void cancel() {
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onComplete() {
        this.a.onComplete();
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onNext(Object obj) {
        this.a.onNext(obj);
    }

    @Override // org.reactivestreams.a
    public final void request(long j) {
    }
}
