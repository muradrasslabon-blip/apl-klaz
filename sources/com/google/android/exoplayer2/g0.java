package com.google.android.exoplayer2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g0 {
    public static final g0 s = new g0(new f0());
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final byte[] f;
    public final Integer g;
    public final Integer h;
    public final Integer i;
    public final Integer j;
    public final Integer k;
    public final Integer l;
    public final Integer m;
    public final Integer n;
    public final Integer o;
    public final CharSequence p;
    public final CharSequence q;
    public final CharSequence r;

    public g0(f0 f0Var) {
        this.a = f0Var.a;
        this.b = f0Var.b;
        this.c = f0Var.c;
        this.d = f0Var.d;
        this.e = f0Var.e;
        this.f = f0Var.f;
        this.g = f0Var.g;
        this.h = f0Var.h;
        this.i = f0Var.i;
        this.j = f0Var.j;
        this.k = f0Var.k;
        this.l = f0Var.l;
        this.m = f0Var.m;
        this.n = f0Var.n;
        this.o = f0Var.o;
        this.p = f0Var.p;
        this.q = f0Var.q;
        this.r = f0Var.r;
    }

    public final f0 a() {
        f0 f0Var = new f0();
        f0Var.a = this.a;
        f0Var.b = this.b;
        f0Var.c = this.c;
        f0Var.d = this.d;
        f0Var.e = this.e;
        f0Var.f = this.f;
        f0Var.g = this.g;
        f0Var.h = this.h;
        f0Var.i = this.i;
        f0Var.j = this.j;
        f0Var.k = this.k;
        f0Var.l = this.l;
        f0Var.m = this.m;
        f0Var.n = this.n;
        f0Var.o = this.o;
        f0Var.p = this.p;
        f0Var.q = this.q;
        f0Var.r = this.r;
        return f0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g0.class != obj.getClass()) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return com.google.android.exoplayer2.util.v.a(this.a, g0Var.a) && com.google.android.exoplayer2.util.v.a(this.b, g0Var.b) && com.google.android.exoplayer2.util.v.a(this.c, g0Var.c) && com.google.android.exoplayer2.util.v.a(this.d, g0Var.d) && com.google.android.exoplayer2.util.v.a(this.e, g0Var.e) && Arrays.equals(this.f, g0Var.f) && com.google.android.exoplayer2.util.v.a(this.g, g0Var.g) && com.google.android.exoplayer2.util.v.a(this.h, g0Var.h) && com.google.android.exoplayer2.util.v.a(this.i, g0Var.i) && com.google.android.exoplayer2.util.v.a(this.j, g0Var.j) && com.google.android.exoplayer2.util.v.a(this.k, g0Var.k) && com.google.android.exoplayer2.util.v.a(this.l, g0Var.l) && com.google.android.exoplayer2.util.v.a(this.m, g0Var.m) && com.google.android.exoplayer2.util.v.a(this.n, g0Var.n) && com.google.android.exoplayer2.util.v.a(this.o, g0Var.o) && com.google.android.exoplayer2.util.v.a(this.p, g0Var.p) && com.google.android.exoplayer2.util.v.a(this.q, g0Var.q) && com.google.android.exoplayer2.util.v.a(this.r, g0Var.r);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, null, null, this.e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f)), this.g, null, this.h, this.i, null, null, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, null, null, null, null});
    }
}
