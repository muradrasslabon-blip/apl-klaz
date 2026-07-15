package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements s {
    public final e a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public f(e eVar, int i, long j, long j2) {
        this.a = eVar;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) eVar.d);
        this.d = j3;
        this.e = v.v(j3 * ((long) i), 1000000L, eVar.c);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        e eVar = this.a;
        long j2 = ((long) eVar.c) * j;
        int i = this.b;
        long j3 = this.d - 1;
        long jH = v.h(j2 / (((long) i) * 1000000), 0L, j3);
        int i2 = eVar.d;
        long j4 = this.c;
        long jV = v.v(jH * ((long) i), 1000000L, eVar.c);
        t tVar = new t(jV, (((long) i2) * jH) + j4);
        if (jV >= j || jH == j3) {
            return new r(tVar, tVar);
        }
        long j5 = jH + 1;
        return new r(tVar, new t(v.v(j5 * ((long) i), 1000000L, eVar.c), (((long) i2) * j5) + j4));
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.e;
    }
}
