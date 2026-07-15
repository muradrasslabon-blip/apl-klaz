package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q extends AtomicReference implements io.reactivex.rxjava3.disposables.b, Runnable {
    public final io.reactivex.rxjava3.core.g a;

    public q(io.reactivex.rxjava3.core.g gVar) {
        this.a = gVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        io.reactivex.rxjava3.internal.disposables.b.a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (get() == io.reactivex.rxjava3.internal.disposables.b.DISPOSED) {
            return;
        }
        io.reactivex.rxjava3.core.g gVar = this.a;
        gVar.onNext(0L);
        lazySet(io.reactivex.rxjava3.internal.disposables.c.INSTANCE);
        gVar.onComplete();
    }
}
