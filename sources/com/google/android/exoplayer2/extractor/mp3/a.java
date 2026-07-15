package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements f, s {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;

    public a(int i, int i2, long j, long j2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = (Math.max(0L, j3) * 8000000) / ((long) i);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1) {
            t tVar = new t(0L, j3);
            return new r(tVar, tVar);
        }
        int i = this.e;
        long j4 = this.c;
        long jH = v.h((((((long) i) * j) / 8000000) / j4) * j4, 0L, j2 - j4) + j3;
        long jMax = (Math.max(0L, jH - j3) * 8000000) / ((long) i);
        t tVar2 = new t(jMax, jH);
        if (jMax < j) {
            long j5 = jH + j4;
            if (j5 < this.a) {
                return new r(tVar2, new t((Math.max(0L, j5 - j3) * 8000000) / ((long) i), j5));
            }
        }
        return new r(tVar2, tVar2);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public final long f() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        return this.d != -1;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public final long h(long j) {
        return (Math.max(0L, j - this.b) * 8000000) / ((long) this.e);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.f;
    }
}
