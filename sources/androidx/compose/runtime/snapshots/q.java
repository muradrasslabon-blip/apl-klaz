package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.text.z1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static final Object c = new Object();

    public static final void a(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index (" + i + ") is out of bound of [0, " + i2 + ')');
        }
    }

    public static final boolean b(w wVar, int i, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar, boolean z) {
        boolean z2;
        synchronized (a) {
            try {
                int i2 = wVar.d;
                if (i2 == i) {
                    wVar.c = cVar;
                    z2 = true;
                    if (z) {
                        wVar.e++;
                    }
                    wVar.d = i2 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static final boolean c(e0 e0Var, int i, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedSet.b bVar) {
        boolean z;
        synchronized (c) {
            int i2 = e0Var.d;
            if (i2 == i) {
                e0Var.c = bVar;
                z = true;
                e0Var.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    public static final int d(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static f f() {
        return (f) m.b.get();
    }

    public static final w g(SnapshotStateList snapshotStateList) {
        w wVar = snapshotStateList.a;
        wVar.getClass();
        return (w) m.t(wVar, snapshotStateList);
    }

    public static final e0 h(SnapshotStateSet snapshotStateSet) {
        e0 e0Var = snapshotStateSet.a;
        e0Var.getClass();
        return (e0) m.t(e0Var, snapshotStateSet);
    }

    public static final int i(SnapshotStateList snapshotStateList) {
        w wVar = snapshotStateList.a;
        wVar.getClass();
        return ((w) m.h(wVar)).e;
    }

    public static f j(f fVar) {
        if (fVar instanceof h0) {
            h0 h0Var = (h0) fVar;
            if (h0Var.t == androidx.compose.runtime.internal.h.b()) {
                h0Var.r = null;
                return fVar;
            }
        }
        if (fVar instanceof i0) {
            i0 i0Var = (i0) fVar;
            if (i0Var.i == androidx.compose.runtime.internal.h.b()) {
                i0Var.h = null;
                return fVar;
            }
        }
        f fVarG = m.g(fVar, null, false);
        fVarG.j();
        return fVarG;
    }

    public static final boolean k(SnapshotStateList snapshotStateList, Function1 function1) {
        int i;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVar;
        Object objInvoke;
        f fVarJ;
        boolean zB;
        do {
            synchronized (a) {
                w wVar = snapshotStateList.a;
                wVar.getClass();
                w wVar2 = (w) m.h(wVar);
                i = wVar2.d;
                cVar = wVar2.c;
            }
            cVar.getClass();
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.f fVarH = cVar.h();
            objInvoke = function1.invoke(fVarH);
            androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.c cVarD = fVarH.d();
            if (kotlin.jvm.internal.n.d(cVarD, cVar)) {
                break;
            }
            w wVar3 = snapshotStateList.a;
            wVar3.getClass();
            synchronized (m.c) {
                fVarJ = m.j();
                zB = b((w) m.w(wVar3, snapshotStateList, fVarJ), i, cVarD, true);
            }
            m.n(fVarJ, snapshotStateList);
        } while (!zB);
        return ((Boolean) objInvoke).booleanValue();
    }

    public static Object l(z1 z1Var, Function0 function0) {
        f h0Var;
        f fVar = (f) m.b.get();
        if (fVar instanceof h0) {
            h0 h0Var2 = (h0) fVar;
            if (h0Var2.t == androidx.compose.runtime.internal.h.b()) {
                Function1 function1 = h0Var2.r;
                Function1 function12 = h0Var2.s;
                try {
                    ((h0) fVar).r = m.k(z1Var, function1, true);
                    ((h0) fVar).s = function12;
                    return function0.invoke();
                } finally {
                    h0Var2.r = function1;
                    h0Var2.s = function12;
                }
            }
        }
        if (fVar == null || (fVar instanceof b)) {
            h0Var = new h0(fVar instanceof b ? (b) fVar : null, z1Var, null, true, false);
        } else {
            h0Var = fVar.u(z1Var);
        }
        try {
            f fVarJ = h0Var.j();
            try {
                Object objInvoke = function0.invoke();
                f.q(fVarJ);
                h0Var.c();
                return objInvoke;
            } catch (Throwable th) {
                f.q(fVarJ);
                throw th;
            }
        } catch (Throwable th2) {
            h0Var.c();
            throw th2;
        }
    }

    public static void m(f fVar, f fVar2, Function1 function1) {
        if (fVar != fVar2) {
            fVar2.getClass();
            f.q(fVar);
            fVar2.c();
        } else if (fVar instanceof h0) {
            ((h0) fVar).r = function1;
        } else if (fVar instanceof i0) {
            ((i0) fVar).h = function1;
        } else {
            com.google.gson.internal.b.l(fVar, "Non-transparent snapshot was reused: ");
        }
    }

    public static final void n() {
        throw new UnsupportedOperationException();
    }

    public abstract void e();
}
