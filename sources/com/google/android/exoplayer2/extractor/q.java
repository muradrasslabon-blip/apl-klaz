package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements s {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final boolean d;

    public q(long[] jArr, long[] jArr2, long j) {
        com.google.android.exoplayer2.util.a.f(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z = length > 0;
        this.d = z;
        if (!z || jArr2[0] <= 0) {
            this.a = jArr;
            this.b = jArr2;
        } else {
            int i = length + 1;
            long[] jArr3 = new long[i];
            this.a = jArr3;
            long[] jArr4 = new long[i];
            this.b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.c = j;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        if (!this.d) {
            t tVar = t.c;
            return new r(tVar, tVar);
        }
        long[] jArr = this.b;
        int iD = com.google.android.exoplayer2.util.v.d(jArr, j, true);
        long j2 = jArr[iD];
        long[] jArr2 = this.a;
        t tVar2 = new t(j2, jArr2[iD]);
        if (j2 == j || iD == jArr.length - 1) {
            return new r(tVar2, tVar2);
        }
        int i = iD + 1;
        return new r(tVar2, new t(jArr[i], jArr2[i]));
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        return this.d;
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        return this.c;
    }
}
