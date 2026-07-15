package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class i0 {
    public final com.google.android.exoplayer2.source.q a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public i0(com.google.android.exoplayer2.source.q qVar, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        com.google.android.exoplayer2.util.a.f(!z4 || z2);
        com.google.android.exoplayer2.util.a.f(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        com.google.android.exoplayer2.util.a.f(z5);
        this.a = qVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
    }

    public final i0 a(long j) {
        if (j == this.c) {
            return this;
        }
        return new i0(this.a, this.b, j, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final i0 b(long j) {
        if (j == this.b) {
            return this;
        }
        return new i0(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i0.class == obj.getClass()) {
            i0 i0Var = (i0) obj;
            if (this.b == i0Var.b && this.c == i0Var.c && this.d == i0Var.d && this.e == i0Var.e && this.f == i0Var.f && this.g == i0Var.g && this.h == i0Var.h && this.i == i0Var.i && com.google.android.exoplayer2.util.v.a(this.a, i0Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0);
    }
}
