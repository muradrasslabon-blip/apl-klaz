package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements io.reactivex.rxjava3.core.g, io.reactivex.rxjava3.disposables.b {
    public final io.reactivex.rxjava3.observers.a a;
    public final io.reactivex.rxjava3.core.i b;
    public io.reactivex.rxjava3.disposables.b c;
    public b d;
    public volatile long e;
    public boolean f;

    public c(io.reactivex.rxjava3.observers.a aVar, io.reactivex.rxjava3.core.i iVar) {
        this.a = aVar;
        this.b = iVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        this.c.b();
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void c(io.reactivex.rxjava3.disposables.b bVar) {
        if (io.reactivex.rxjava3.internal.disposables.b.e(this.c, bVar)) {
            this.c = bVar;
            this.a.c(this);
        }
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onComplete() {
        if (this.f) {
            return;
        }
        this.f = true;
        b bVar = this.d;
        if (bVar != null) {
            io.reactivex.rxjava3.internal.disposables.b.a(bVar);
        }
        if (bVar != null) {
            bVar.run();
        }
        this.a.onComplete();
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onError(Throwable th) {
        if (this.f) {
            io.reactivex.rxjava3.plugins.a.g(th);
            return;
        }
        b bVar = this.d;
        if (bVar != null) {
            io.reactivex.rxjava3.internal.disposables.b.a(bVar);
        }
        this.f = true;
        this.a.onError(th);
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onNext(Object obj) {
        if (this.f) {
            return;
        }
        long j = this.e + 1;
        this.e = j;
        b bVar = this.d;
        if (bVar != null) {
            io.reactivex.rxjava3.internal.disposables.b.a(bVar);
        }
        b bVar2 = new b(obj, j, this);
        this.d = bVar2;
        io.reactivex.rxjava3.internal.disposables.b.c(bVar2, this.b.a(bVar2, 400L, TimeUnit.MILLISECONDS));
    }
}
