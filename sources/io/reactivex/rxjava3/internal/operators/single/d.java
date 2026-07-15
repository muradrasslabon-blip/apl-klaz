package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.core.k;
import io.reactivex.rxjava3.core.l;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends AtomicReference implements l, io.reactivex.rxjava3.disposables.b, Runnable {
    public final l a;
    public final io.reactivex.rxjava3.internal.disposables.a b = new io.reactivex.rxjava3.internal.disposables.a();
    public final k c;

    public d(l lVar, k kVar) {
        this.a = lVar;
        this.c = kVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        io.reactivex.rxjava3.internal.disposables.b.a(this);
        io.reactivex.rxjava3.internal.disposables.a aVar = this.b;
        aVar.getClass();
        io.reactivex.rxjava3.internal.disposables.b.a(aVar);
    }

    @Override // io.reactivex.rxjava3.core.l
    public final void c(io.reactivex.rxjava3.disposables.b bVar) {
        io.reactivex.rxjava3.internal.disposables.b.d(this, bVar);
    }

    @Override // io.reactivex.rxjava3.core.l
    public final void onError(Throwable th) {
        this.a.onError(th);
    }

    @Override // io.reactivex.rxjava3.core.l
    public final void onSuccess(Object obj) {
        this.a.onSuccess(obj);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this);
    }
}
