package com.google.android.exoplayer2;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k1 {
    public static final Object o = new Object();
    public static final e0 p;
    public Object a = o;
    public e0 b = p;
    public long c;
    public long d;
    public long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public c0 i;
    public boolean j;
    public long k;
    public long l;
    public int m;
    public int n;

    static {
        List list = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        Uri uri = Uri.EMPTY;
        p = new e0("com.google.android.exoplayer2.Timeline", new b0(Long.MIN_VALUE), uri != null ? new d0(uri, null, null) : null, new c0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), g0.s);
    }

    public final boolean a() {
        com.google.android.exoplayer2.util.a.i(this.h == (this.i != null));
        return this.i != null;
    }

    public final void b(e0 e0Var, boolean z, boolean z2, c0 c0Var, long j, long j2) {
        this.a = o;
        this.b = e0Var != null ? e0Var : p;
        if (e0Var != null) {
            d0 d0Var = e0Var.b;
        }
        this.c = -9223372036854775807L;
        this.d = -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = z;
        this.g = z2;
        this.h = c0Var != null;
        this.i = c0Var;
        this.k = j;
        this.l = j2;
        this.m = 0;
        this.n = 0;
        this.j = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !k1.class.equals(obj.getClass())) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return com.google.android.exoplayer2.util.v.a(this.a, k1Var.a) && com.google.android.exoplayer2.util.v.a(this.b, k1Var.b) && com.google.android.exoplayer2.util.v.a(this.i, k1Var.i) && this.c == k1Var.c && this.d == k1Var.d && this.e == k1Var.e && this.f == k1Var.f && this.g == k1Var.g && this.j == k1Var.j && this.k == k1Var.k && this.l == k1Var.l && this.m == k1Var.m && this.n == k1Var.n;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + ((this.a.hashCode() + 217) * 31)) * 961;
        c0 c0Var = this.i;
        int iHashCode2 = c0Var == null ? 0 : c0Var.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = (((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31;
        long j4 = this.k;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.l;
        return (((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + this.m) * 31) + this.n) * 31;
    }
}
