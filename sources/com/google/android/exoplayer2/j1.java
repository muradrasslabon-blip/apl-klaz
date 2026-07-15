package com.google.android.exoplayer2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j1 {
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public com.google.android.exoplayer2.source.ads.b g = com.google.android.exoplayer2.source.ads.b.c;

    public final long a(int i, int i2) {
        com.google.android.exoplayer2.source.ads.a aVarA = this.g.a(i);
        if (aVarA.a != -1) {
            return aVarA.d[i2];
        }
        return -9223372036854775807L;
    }

    public final int b(long j) {
        com.google.android.exoplayer2.source.ads.a aVarA;
        int i;
        com.google.android.exoplayer2.source.ads.b bVar = this.g;
        long j2 = this.d;
        int i2 = bVar.a;
        if (j != Long.MIN_VALUE && (j2 == -9223372036854775807L || j < j2)) {
            int i3 = 0;
            while (i3 < i2) {
                bVar.a(i3).getClass();
                bVar.a(i3).getClass();
                if (0 > j && ((i = (aVarA = bVar.a(i3)).a) == -1 || aVarA.a(-1) < i)) {
                    break;
                }
                i3++;
            }
            if (i3 < i2) {
                return i3;
            }
        }
        return -1;
    }

    public final long c(int i) {
        this.g.a(i).getClass();
        return 0L;
    }

    public final int d(int i) {
        return this.g.a(i).a(-1);
    }

    public final boolean e(int i) {
        this.g.a(i).getClass();
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !j1.class.equals(obj.getClass())) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return com.google.android.exoplayer2.util.v.a(this.a, j1Var.a) && com.google.android.exoplayer2.util.v.a(this.b, j1Var.b) && this.c == j1Var.c && this.d == j1Var.d && this.e == j1Var.e && this.f == j1Var.f && com.google.android.exoplayer2.util.v.a(this.g, j1Var.g);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j = this.d;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        return this.g.hashCode() + ((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
