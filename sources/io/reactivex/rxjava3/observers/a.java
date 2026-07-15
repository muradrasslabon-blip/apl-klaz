package io.reactivex.rxjava3.observers;

import androidx.appcompat.widget.a0;
import io.reactivex.rxjava3.core.g;
import io.reactivex.rxjava3.disposables.b;
import io.reactivex.rxjava3.internal.util.d;
import io.reactivex.rxjava3.internal.util.e;
import io.reactivex.rxjava3.internal.util.f;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements g, b {
    public final g a;
    public b b;
    public boolean c;
    public a0 d;
    public volatile boolean e;

    public a(g gVar) {
        this.a = gVar;
    }

    @Override // io.reactivex.rxjava3.disposables.b
    public final void b() {
        this.e = true;
        this.b.b();
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void c(b bVar) {
        if (io.reactivex.rxjava3.internal.disposables.b.e(this.b, bVar)) {
            this.b = bVar;
            this.a.c(this);
        }
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onComplete() {
        if (this.e) {
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                if (!this.c) {
                    this.e = true;
                    this.c = true;
                    this.a.onComplete();
                } else {
                    a0 a0Var = this.d;
                    if (a0Var == null) {
                        a0Var = new a0(15);
                        this.d = a0Var;
                    }
                    a0Var.f(f.COMPLETE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onError(Throwable th) {
        if (this.e) {
            io.reactivex.rxjava3.plugins.a.g(th);
            return;
        }
        synchronized (this) {
            try {
                boolean z = true;
                if (!this.e) {
                    if (this.c) {
                        this.e = true;
                        a0 a0Var = this.d;
                        if (a0Var == null) {
                            a0Var = new a0(15);
                            this.d = a0Var;
                        }
                        ((Object[]) a0Var.c)[0] = new e(th);
                        return;
                    }
                    this.e = true;
                    this.c = true;
                    z = false;
                }
                if (z) {
                    io.reactivex.rxjava3.plugins.a.g(th);
                } else {
                    this.a.onError(th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // io.reactivex.rxjava3.core.g
    public final void onNext(Object obj) {
        Object obj2;
        if (this.e) {
            return;
        }
        if (obj == null) {
            this.b.b();
            onError(d.a("onNext called with a null value."));
            return;
        }
        synchronized (this) {
            try {
                if (this.e) {
                    return;
                }
                if (this.c) {
                    a0 a0Var = this.d;
                    if (a0Var == null) {
                        a0Var = new a0(15);
                        this.d = a0Var;
                    }
                    a0Var.f(obj);
                    return;
                }
                this.c = true;
                this.a.onNext(obj);
                while (true) {
                    synchronized (this) {
                        try {
                            a0 a0Var2 = this.d;
                            if (a0Var2 == null) {
                                this.c = false;
                                return;
                            }
                            this.d = null;
                            g gVar = this.a;
                            for (Object[] objArr = (Object[]) a0Var2.c; objArr != null; objArr = objArr[4]) {
                                for (int i = 0; i < 4 && (obj2 = objArr[i]) != null; i++) {
                                    if (obj2 == f.COMPLETE) {
                                        gVar.onComplete();
                                        return;
                                    } else {
                                        if (obj2 instanceof e) {
                                            gVar.onError(((e) obj2).a);
                                            return;
                                        }
                                        gVar.onNext(obj2);
                                    }
                                }
                            }
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }
}
