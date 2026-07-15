package androidx.concurrent.futures;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public Object a;
    public l b;
    public n c;
    public boolean d;

    public final void a(Runnable runnable, Executor executor) {
        n nVar = this.c;
        if (nVar != null) {
            nVar.addListener(runnable, executor);
        }
    }

    public final boolean b(Object obj) {
        this.d = true;
        l lVar = this.b;
        boolean z = lVar != null && lVar.b.i(obj);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void c() {
        this.d = true;
        l lVar = this.b;
        if (lVar == null || !lVar.b.cancel(true)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final boolean d(Throwable th) {
        this.d = true;
        l lVar = this.b;
        boolean z = lVar != null && lVar.b.j(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        n nVar;
        l lVar = this.b;
        if (lVar != null && !lVar.b.isDone()) {
            lVar.a(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 1));
        }
        if (this.d || (nVar = this.c) == null) {
            return;
        }
        nVar.i(null);
    }
}
