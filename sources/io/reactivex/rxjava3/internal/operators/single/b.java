package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.core.j;
import io.reactivex.rxjava3.core.l;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AtomicReference implements l, io.reactivex.rxjava3.disposables.b, Runnable {
    public final l a;
    public final j b;
    public Object c;
    public Throwable d;

    public b(l lVar, j jVar) {
        this.a = lVar;
        this.b = jVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        io.reactivex.rxjava3.internal.disposables.b.a(this);
    }

    @Override // io.reactivex.rxjava3.core.l
    public final void c(io.reactivex.rxjava3.disposables.b bVar) {
        if (io.reactivex.rxjava3.internal.disposables.b.d(this, bVar)) {
            this.a.c(this);
        }
    }

    @Override // io.reactivex.rxjava3.core.l
    public final void onError(Throwable th) {
        this.d = th;
        io.reactivex.rxjava3.internal.disposables.b.c(this, this.b.b(this));
    }

    @Override // io.reactivex.rxjava3.core.l
    public final void onSuccess(Object obj) {
        this.c = obj;
        io.reactivex.rxjava3.internal.disposables.b.c(this, this.b.b(this));
    }

    @Override // java.lang.Runnable
    public final void run() {
        Throwable th = this.d;
        l lVar = this.a;
        if (th != null) {
            lVar.onError(th);
        } else {
            lVar.onSuccess(this.c);
        }
    }
}
