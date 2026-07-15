package kotlinx.coroutines;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x0 implements Runnable, Comparable, r0 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public x0(long j) {
        this.a = j;
    }

    @Override // kotlinx.coroutines.r0
    public final void b() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                com.auth0.android.util.a aVar = f0.a;
                if (obj == aVar) {
                    return;
                }
                y0 y0Var = obj instanceof y0 ? (y0) obj : null;
                if (y0Var != null) {
                    synchronized (y0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof kotlinx.coroutines.internal.u ? (kotlinx.coroutines.internal.u) obj2 : null) != null) {
                            y0Var.b(this.b);
                        }
                    }
                }
                this._heap = aVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int c(long j, y0 y0Var, z0 z0Var) {
        synchronized (this) {
            if (this._heap == f0.a) {
                return 2;
            }
            synchronized (y0Var) {
                try {
                    x0[] x0VarArr = y0Var.a;
                    x0 x0Var = x0VarArr != null ? x0VarArr[0] : null;
                    if (z0.h.get(z0Var) == 1) {
                        return 1;
                    }
                    if (x0Var == null) {
                        y0Var.c = j;
                    } else {
                        long j2 = x0Var.a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - y0Var.c > 0) {
                            y0Var.c = j;
                        }
                    }
                    long j3 = this.a;
                    long j4 = y0Var.c;
                    if (j3 - j4 < 0) {
                        this.a = j4;
                    }
                    y0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((x0) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(y0 y0Var) {
        if (this._heap != f0.a) {
            this._heap = y0Var;
        } else {
            com.google.gson.internal.b.n("Failed requirement.");
        }
    }

    public String toString() {
        return androidx.camera.camera2.adapter.b0.e(new StringBuilder("Delayed[nanos="), this.a, ']');
    }
}
