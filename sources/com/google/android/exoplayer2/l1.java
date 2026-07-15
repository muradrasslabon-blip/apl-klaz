package com.google.android.exoplayer2;

import android.util.Log;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l1 {
    public static final i1 a = new i1();

    public int a(boolean z) {
        return p() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i, j1 j1Var, k1 k1Var, int i2, boolean z) {
        int i3 = f(i, j1Var, false).c;
        if (m(i3, k1Var, 0L).n != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return m(iE, k1Var, 0L).m;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        com.google.gson.internal.b.r();
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l1) {
                l1 l1Var = (l1) obj;
                if (l1Var.o() == o() && l1Var.h() == h()) {
                    k1 k1Var = new k1();
                    j1 j1Var = new j1();
                    k1 k1Var2 = new k1();
                    j1 j1Var2 = new j1();
                    int i = 0;
                    while (true) {
                        if (i >= o()) {
                            for (int i2 = 0; i2 < h(); i2++) {
                                if (f(i2, j1Var, true).equals(l1Var.f(i2, j1Var2, true))) {
                                }
                            }
                        } else {
                            if (!m(i, k1Var, 0L).equals(l1Var.m(i, k1Var2, 0L))) {
                                break;
                            }
                            i++;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public abstract j1 f(int i, j1 j1Var, boolean z);

    public j1 g(Object obj, j1 j1Var) {
        return f(b(obj), j1Var, true);
    }

    public abstract int h();

    public final int hashCode() {
        k1 k1Var = new k1();
        j1 j1Var = new j1();
        int iO = o() + 217;
        for (int i = 0; i < o(); i++) {
            iO = (iO * 31) + m(i, k1Var, 0L).hashCode();
        }
        int iH = h() + (iO * 31);
        for (int i2 = 0; i2 < h(); i2++) {
            iH = (iH * 31) + f(i2, j1Var, true).hashCode();
        }
        return iH;
    }

    public final Pair i(k1 k1Var, j1 j1Var, int i, long j) {
        Pair pairJ = j(k1Var, j1Var, i, j, 0L);
        pairJ.getClass();
        return pairJ;
    }

    public final Pair j(k1 k1Var, j1 j1Var, int i, long j, long j2) {
        com.google.android.exoplayer2.util.a.h(i, o());
        m(i, k1Var, j2);
        if (j == -9223372036854775807L) {
            j = k1Var.k;
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = k1Var.m;
        f(i2, j1Var, false);
        while (i2 < k1Var.n && j1Var.e != j) {
            int i3 = i2 + 1;
            if (f(i3, j1Var, false).e > j) {
                break;
            }
            i2 = i3;
        }
        f(i2, j1Var, true);
        long jMin = j - j1Var.e;
        long j3 = j1Var.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        long jMax = Math.max(0L, jMin);
        if (jMax == 9) {
            Log.e("XXX", "YYY");
        }
        Object obj = j1Var.b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    public int k(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        com.google.gson.internal.b.r();
        return 0;
    }

    public abstract Object l(int i);

    public abstract k1 m(int i, k1 k1Var, long j);

    public final void n(int i, k1 k1Var) {
        m(i, k1Var, 0L);
    }

    public abstract int o();

    public final boolean p() {
        return o() == 0;
    }
}
