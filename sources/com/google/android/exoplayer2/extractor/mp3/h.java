package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements f {
    public final long a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long[] f;

    public h(long j, int i, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.f = jArr;
        this.d = j3;
        this.e = j3 != -1 ? j + j3 : -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        double d;
        double d2;
        boolean zG = g();
        int i = this.b;
        long j2 = this.a;
        if (!zG) {
            t tVar = new t(0L, j2 + ((long) i));
            return new r(tVar, tVar);
        }
        long jH = v.h(j, 0L, this.c);
        double d3 = (jH * 100.0d) / this.c;
        double d4 = 0.0d;
        if (d3 <= 0.0d) {
            d = 256.0d;
        } else if (d3 >= 100.0d) {
            d = 256.0d;
            d4 = 256.0d;
        } else {
            int i2 = (int) d3;
            long[] jArr = this.f;
            com.google.android.exoplayer2.util.a.j(jArr);
            double d5 = jArr[i2];
            if (i2 == 99) {
                d = 256.0d;
                d2 = 256.0d;
            } else {
                d = 256.0d;
                d2 = jArr[i2 + 1];
            }
            d4 = ((d2 - d5) * (d3 - ((double) i2))) + d5;
        }
        long j3 = this.d;
        t tVar2 = new t(jH, j2 + v.h(Math.round((d4 / d) * j3), i, j3 - 1));
        return new r(tVar2, tVar2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public final long f() {
        return this.e;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        return this.f != null;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public final long h(long j) {
        long j2 = j - this.a;
        if (!g() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = this.f;
        com.google.android.exoplayer2.util.a.j(jArr);
        double d = (j2 * 256.0d) / this.d;
        int iD = v.d(jArr, (long) d, true);
        long j3 = this.c;
        long j4 = (((long) iD) * j3) / 100;
        long j5 = jArr[iD];
        int i = iD + 1;
        long j6 = (j3 * ((long) i)) / 100;
        return Math.round((j5 == (iD == 99 ? 256L : jArr[i]) ? 0.0d : (d - j5) / (r0 - j5)) * (j6 - j4)) + j4;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.c;
    }
}
