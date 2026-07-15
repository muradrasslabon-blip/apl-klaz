package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends AtomicReference implements io.reactivex.rxjava3.core.c, org.reactivestreams.a, Runnable {
    public final io.reactivex.rxjava3.core.c a;
    public final io.reactivex.rxjava3.core.i b;
    public final AtomicReference c = new AtomicReference();
    public final AtomicLong d = new AtomicLong();
    public final boolean e;
    public io.reactivex.rxjava3.core.b f;

    public u(io.reactivex.rxjava3.core.c cVar, io.reactivex.rxjava3.core.i iVar, io.reactivex.rxjava3.core.b bVar, boolean z) {
        this.a = cVar;
        this.b = iVar;
        this.f = bVar;
        this.e = !z;
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void a(org.reactivestreams.a aVar) {
        if (io.reactivex.rxjava3.internal.subscriptions.c.b(this.c, aVar)) {
            long andSet = this.d.getAndSet(0L);
            if (andSet != 0) {
                b(andSet, aVar);
            }
        }
    }

    public final void b(long j, org.reactivestreams.a aVar) {
        if (this.e || Thread.currentThread() == get()) {
            aVar.request(j);
        } else {
            this.b.c(new t(j, aVar));
        }
    }

    @Override // org.reactivestreams.a
    public final void cancel() {
        io.reactivex.rxjava3.internal.subscriptions.c.a(this.c);
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onComplete() {
        this.a.onComplete();
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onError(Throwable th) {
        this.a.onError(th);
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onNext(Object obj) {
        this.a.onNext(obj);
    }

    @Override // org.reactivestreams.a
    public final void request(long j) {
        if (io.reactivex.rxjava3.internal.subscriptions.c.c(j)) {
            AtomicReference atomicReference = this.c;
            org.reactivestreams.a aVar = (org.reactivestreams.a) atomicReference.get();
            if (aVar != null) {
                b(j, aVar);
                return;
            }
            AtomicLong atomicLong = this.d;
            io.reactivex.rxjava3.internal.util.b.a(atomicLong, j);
            org.reactivestreams.a aVar2 = (org.reactivestreams.a) atomicReference.get();
            if (aVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    b(andSet, aVar2);
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        lazySet(Thread.currentThread());
        io.reactivex.rxjava3.core.b bVar = this.f;
        this.f = null;
        bVar.b(this);
    }
}
