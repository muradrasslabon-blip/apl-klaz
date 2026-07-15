package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p extends AtomicLong implements io.reactivex.rxjava3.core.c, org.reactivestreams.a {
    public final io.reactivex.rxjava3.core.c a;
    public org.reactivestreams.a b;
    public boolean c;

    public p(io.reactivex.rxjava3.core.c cVar) {
        this.a = cVar;
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void a(org.reactivestreams.a aVar) {
        if (io.reactivex.rxjava3.internal.subscriptions.c.d(this.b, aVar)) {
            this.b = aVar;
            this.a.a(this);
            aVar.request(Long.MAX_VALUE);
        }
    }

    @Override // org.reactivestreams.a
    public final void cancel() {
        this.b.cancel();
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.onComplete();
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onError(Throwable th) {
        if (this.c) {
            io.reactivex.rxjava3.plugins.a.g(th);
        } else {
            this.c = true;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onNext(Object obj) {
        if (this.c) {
            return;
        }
        if (get() != 0) {
            this.a.onNext(obj);
            io.reactivex.rxjava3.internal.util.b.g(this, 1L);
        } else {
            this.b.cancel();
            onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
        }
    }

    @Override // org.reactivestreams.a
    public final void request(long j) {
        if (io.reactivex.rxjava3.internal.subscriptions.c.c(j)) {
            io.reactivex.rxjava3.internal.util.b.a(this, j);
        }
    }
}
