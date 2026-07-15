package androidx.lifecycle;

import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static final Object k = new Object();
    public final Object a;
    public final androidx.arch.core.internal.f b;
    public int c;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final f0 j;

    public j0() {
        this.a = new Object();
        this.b = new androidx.arch.core.internal.f();
        this.c = 0;
        Object obj = k;
        this.f = obj;
        this.j = new f0(this);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        androidx.arch.core.executor.b.S().b.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        com.braze.l1.a(androidx.appcompat.app.s.s("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(i0 i0Var) {
        if (i0Var.b) {
            if (!i0Var.f()) {
                i0Var.a(false);
                return;
            }
            int i = i0Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            i0Var.c = i2;
            i0Var.a.a(this.e);
        }
    }

    public final void c(i0 i0Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (i0Var != null) {
                b(i0Var);
                i0Var = null;
            } else {
                androidx.arch.core.internal.f fVar = this.b;
                fVar.getClass();
                androidx.arch.core.internal.d dVar = new androidx.arch.core.internal.d(fVar);
                fVar.c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((i0) ((Map.Entry) dVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public Object d() {
        Object obj = this.e;
        if (obj != k) {
            return obj;
        }
        return null;
    }

    public final void e(LifecycleOwner lifecycleOwner, n0 n0Var) {
        Object obj;
        a("observe");
        if (lifecycleOwner.getLifecycle().b() == Lifecycle.State.DESTROYED) {
            return;
        }
        h0 h0Var = new h0(this, lifecycleOwner, n0Var);
        androidx.arch.core.internal.f fVar = this.b;
        androidx.arch.core.internal.c cVarB = fVar.b(n0Var);
        if (cVarB != null) {
            obj = cVarB.b;
        } else {
            androidx.arch.core.internal.c cVar = new androidx.arch.core.internal.c(n0Var, h0Var);
            fVar.d++;
            androidx.arch.core.internal.c cVar2 = fVar.b;
            if (cVar2 == null) {
                fVar.a = cVar;
                fVar.b = cVar;
            } else {
                cVar2.c = cVar;
                cVar.d = cVar2;
                fVar.b = cVar;
            }
            obj = null;
        }
        i0 i0Var = (i0) obj;
        if (i0Var != null && !i0Var.c(lifecycleOwner)) {
            com.google.gson.internal.b.n("Cannot add the same observer with different lifecycles");
        } else {
            if (i0Var != null) {
                return;
            }
            lifecycleOwner.getLifecycle().a(h0Var);
        }
    }

    public final void f(n0 n0Var) {
        Object obj;
        a("observeForever");
        g0 g0Var = new g0(this, n0Var);
        androidx.arch.core.internal.f fVar = this.b;
        androidx.arch.core.internal.c cVarB = fVar.b(n0Var);
        if (cVarB != null) {
            obj = cVarB.b;
        } else {
            androidx.arch.core.internal.c cVar = new androidx.arch.core.internal.c(n0Var, g0Var);
            fVar.d++;
            androidx.arch.core.internal.c cVar2 = fVar.b;
            if (cVar2 == null) {
                fVar.a = cVar;
                fVar.b = cVar;
            } else {
                cVar2.c = cVar;
                cVar.d = cVar2;
                fVar.b = cVar;
            }
            obj = null;
        }
        i0 i0Var = (i0) obj;
        if (i0Var instanceof h0) {
            com.google.gson.internal.b.n("Cannot add the same observer with different lifecycles");
        } else {
            if (i0Var != null) {
                return;
            }
            g0Var.a(true);
        }
    }

    public void i(n0 n0Var) {
        a("removeObserver");
        i0 i0Var = (i0) this.b.c(n0Var);
        if (i0Var == null) {
            return;
        }
        i0Var.b();
        i0Var.a(false);
    }

    public void j(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void g() {
    }

    public void h() {
    }

    public j0(Object obj) {
        this.a = new Object();
        this.b = new androidx.arch.core.internal.f();
        this.c = 0;
        this.f = k;
        this.j = new f0(this);
        this.e = obj;
        this.g = 0;
    }
}
