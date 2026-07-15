package io.reactivex.rxjava3.internal.subscribers;

import io.reactivex.rxjava3.core.c;
import io.reactivex.rxjava3.operators.d;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements c, d {
    public final c a;
    public org.reactivestreams.a b;
    public d c;
    public boolean d;

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void a(org.reactivestreams.a aVar) {
        if (io.reactivex.rxjava3.internal.subscriptions.c.d(this.b, aVar)) {
            this.b = aVar;
            if (aVar instanceof d) {
                this.c = (d) aVar;
            }
            this.a.a(this);
        }
    }

    @Override // org.reactivestreams.a
    public final void cancel() {
        this.b.cancel();
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final void clear() {
        this.c.clear();
    }

    public int d() {
        return 0;
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // io.reactivex.rxjava3.core.c
    public final void onError(Throwable th) {
        if (this.d) {
            io.reactivex.rxjava3.plugins.a.g(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // org.reactivestreams.a
    public final void request(long j) {
        this.b.request(j);
    }
}
