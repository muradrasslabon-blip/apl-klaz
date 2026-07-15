package io.reactivex.rxjava3.internal.operators.single;

import androidx.room.coroutines.f;
import io.reactivex.rxjava3.core.l;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends AtomicReference implements io.reactivex.rxjava3.disposables.b {
    public final l a;

    public a(l lVar) {
        this.a = lVar;
    }

    public final boolean a(Throwable th) {
        io.reactivex.rxjava3.disposables.b bVar;
        if (th == null) {
            th = io.reactivex.rxjava3.internal.util.d.a("onError called with a null Throwable.");
        }
        Object obj = get();
        io.reactivex.rxjava3.internal.disposables.b bVar2 = io.reactivex.rxjava3.internal.disposables.b.DISPOSED;
        if (obj == bVar2 || (bVar = (io.reactivex.rxjava3.disposables.b) getAndSet(bVar2)) == bVar2) {
            return false;
        }
        try {
            this.a.onError(th);
        } finally {
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        io.reactivex.rxjava3.internal.disposables.b.a(this);
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        return f.m(a.class.getSimpleName(), "{", super.toString(), "}");
    }
}
