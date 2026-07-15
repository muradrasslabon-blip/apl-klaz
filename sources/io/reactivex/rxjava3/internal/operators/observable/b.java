package io.reactivex.rxjava3.internal.operators.observable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends AtomicReference implements Runnable, io.reactivex.rxjava3.disposables.b {
    public final Object a;
    public final long b;
    public final c c;
    public final AtomicBoolean d = new AtomicBoolean();

    public b(Object obj, long j, c cVar) {
        this.a = obj;
        this.b = j;
        this.c = cVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        io.reactivex.rxjava3.internal.disposables.b.a(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d.compareAndSet(false, true)) {
            c cVar = this.c;
            long j = this.b;
            Object obj = this.a;
            if (j == cVar.e) {
                cVar.a.onNext(obj);
                io.reactivex.rxjava3.internal.disposables.b.a(this);
            }
        }
    }
}
