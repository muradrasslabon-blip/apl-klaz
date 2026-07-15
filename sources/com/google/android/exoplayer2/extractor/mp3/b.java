package com.google.android.exoplayer2.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements f {
    public final long[] a;
    public final long[] b;
    public final long c;

    public b(long[] jArr, long[] jArr2, long j) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? com.google.android.exoplayer2.e.b(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair a(long j, long[] jArr, long[] jArr2) {
        int iD = v.d(jArr, j, true);
        long j2 = jArr[iD];
        long j3 = jArr2[iD];
        int i = iD + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        Pair pairA = a(com.google.android.exoplayer2.e.c(v.h(j, 0L, this.c)), this.b, this.a);
        t tVar = new t(com.google.android.exoplayer2.e.b(((Long) pairA.first).longValue()), ((Long) pairA.second).longValue());
        return new r(tVar, tVar);
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public final long f() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public final long h(long j) {
        return com.google.android.exoplayer2.e.b(((Long) a(j, this.a, this.b).second).longValue());
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.c;
    }
}
