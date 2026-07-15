package io.reactivex.rxjava3.internal.observers;

import io.reactivex.rxjava3.core.g;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements g, io.reactivex.rxjava3.operators.b {
    public final g a;
    public io.reactivex.rxjava3.disposables.b b;
    public io.reactivex.rxjava3.operators.b c;
    public boolean d;

    public a(g gVar) {
        this.a = gVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void c(io.reactivex.rxjava3.disposables.b bVar) {
        if (io.reactivex.rxjava3.internal.disposables.b.e(this.b, bVar)) {
            this.b = bVar;
            if (bVar instanceof io.reactivex.rxjava3.operators.b) {
                this.c = (io.reactivex.rxjava3.operators.b) bVar;
            }
            this.a.c(this);
        }
    }

    @Override // io.reactivex.rxjava3.operators.f
    public final void clear() {
        this.c.clear();
    }

    @Override // io.reactivex.rxjava3.operators.c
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

    @Override // io.reactivex.rxjava3.core.g
    public final void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onError(Throwable th) {
        if (this.d) {
            io.reactivex.rxjava3.plugins.a.g(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }
}
