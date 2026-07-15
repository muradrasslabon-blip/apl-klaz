package io.reactivex.rxjava3.subjects;

import io.reactivex.rxjava3.core.g;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends e {
    public static final c[] c = new c[0];
    public static final c[] d = new c[0];
    public final AtomicReference a = new AtomicReference(d);
    public Throwable b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.rxjava3.core.f
    public final void b(g gVar) {
        c cVar = new c(gVar, this);
        gVar.c(cVar);
        while (true) {
            AtomicReference atomicReference = this.a;
            c[] cVarArr = (c[]) atomicReference.get();
            if (cVarArr == c) {
                Throwable th = this.b;
                if (th != null) {
                    gVar.onError(th);
                    return;
                } else {
                    gVar.onComplete();
                    return;
                }
            }
            int length = cVarArr.length;
            c[] cVarArr2 = new c[length + 1];
            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
            cVarArr2[length] = cVar;
            while (!atomicReference.compareAndSet(cVarArr, cVarArr2)) {
                if (atomicReference.get() != cVarArr) {
                    break;
                }
            }
            if (cVar.get()) {
                e(cVar);
                return;
            }
            return;
        }
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void c(io.reactivex.rxjava3.disposables.b bVar) {
        if (this.a.get() == c) {
            bVar.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(c cVar) {
        c[] cVarArr;
        while (true) {
            AtomicReference atomicReference = this.a;
            c[] cVarArr2 = (c[]) atomicReference.get();
            if (cVarArr2 == c || cVarArr2 == (cVarArr = d)) {
                return;
            }
            int length = cVarArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (cVarArr2[i] == cVar) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length != 1) {
                cVarArr = new c[length - 1];
                System.arraycopy(cVarArr2, 0, cVarArr, 0, i);
                System.arraycopy(cVarArr2, i + 1, cVarArr, i, (length - i) - 1);
            }
            while (!atomicReference.compareAndSet(cVarArr2, cVarArr)) {
                if (atomicReference.get() != cVarArr2) {
                    break;
                }
            }
            return;
        }
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onComplete() {
        AtomicReference atomicReference = this.a;
        Object obj = atomicReference.get();
        Object obj2 = c;
        if (obj == obj2) {
            return;
        }
        c[] cVarArr = (c[]) atomicReference.getAndSet(obj2);
        for (c cVar : cVarArr) {
            if (!cVar.get()) {
                cVar.a.onComplete();
            }
        }
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onError(Throwable th) {
        if (th == null) {
            throw io.reactivex.rxjava3.internal.util.d.a("onError called with a null Throwable.");
        }
        io.reactivex.rxjava3.internal.util.c cVar = io.reactivex.rxjava3.internal.util.d.a;
        AtomicReference atomicReference = this.a;
        Object obj = atomicReference.get();
        Object obj2 = c;
        if (obj == obj2) {
            io.reactivex.rxjava3.plugins.a.g(th);
            return;
        }
        this.b = th;
        for (c cVar2 : (c[]) atomicReference.getAndSet(obj2)) {
            if (cVar2.get()) {
                io.reactivex.rxjava3.plugins.a.g(th);
            } else {
                cVar2.a.onError(th);
            }
        }
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onNext(Object obj) {
        if (obj == null) {
            throw io.reactivex.rxjava3.internal.util.d.a("onNext called with a null value.");
        }
        io.reactivex.rxjava3.internal.util.c cVar = io.reactivex.rxjava3.internal.util.d.a;
        for (c cVar2 : (c[]) this.a.get()) {
            if (!cVar2.get()) {
                cVar2.a.onNext(obj);
            }
        }
    }
}
