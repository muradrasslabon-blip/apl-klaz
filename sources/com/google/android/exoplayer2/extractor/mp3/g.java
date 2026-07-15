package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.extractor.r;
import com.google.android.exoplayer2.extractor.t;
import com.google.android.exoplayer2.util.v;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements f {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;

    public g(long[] jArr, long[] jArr2, long j, long j2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        long[] jArr = this.a;
        int iD = v.d(jArr, j, true);
        long j2 = jArr[iD];
        long[] jArr2 = this.b;
        t tVar = new t(j2, jArr2[iD]);
        if (j2 >= j || iD == jArr.length - 1) {
            return new r(tVar, tVar);
        }
        int i = iD + 1;
        return new r(tVar, new t(jArr[i], jArr2[i]));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public final long f() {
        return this.d;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.f
    public final long h(long j) {
        return this.a[v.d(this.b, j, true)];
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.c;
    }
}
