package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public class n implements s {
    public final /* synthetic */ int a = 1;
    public final long b;
    public final Object c;

    public n(long j, long j2) {
        this.b = j;
        t tVar = j2 == 0 ? t.c : new t(0L, j2);
        this.c = new r(tVar, tVar);
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final r d(long j) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                o oVar = (o) obj;
                com.google.android.exoplayer2.util.a.j(oVar.k);
                com.adyen.checkout.components.core.internal.data.api.j jVar = oVar.k;
                long[] jArr = (long[]) jVar.b;
                long[] jArr2 = (long[]) jVar.c;
                int iD = com.google.android.exoplayer2.util.v.d(jArr, com.google.android.exoplayer2.util.v.h((((long) oVar.e) * j) / 1000000, 0L, oVar.j - 1), false);
                long j2 = iD == -1 ? 0L : jArr[iD];
                long j3 = iD != -1 ? jArr2[iD] : 0L;
                int i2 = oVar.e;
                long j4 = (j2 * 1000000) / ((long) i2);
                long j5 = this.b;
                t tVar = new t(j4, j3 + j5);
                if (j4 == j || iD == jArr.length - 1) {
                    return new r(tVar, tVar);
                }
                int i3 = iD + 1;
                return new r(tVar, new t((jArr[i3] * 1000000) / ((long) i2), j5 + jArr2[i3]));
            default:
                return (r) obj;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final boolean g() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.s
    public final long i() {
        switch (this.a) {
            case 0:
                return ((o) this.c).c();
            default:
                return this.b;
        }
    }

    public n(long j) {
        this(j, 0L);
    }

    public n(o oVar, long j) {
        this.c = oVar;
        this.b = j;
    }
}
