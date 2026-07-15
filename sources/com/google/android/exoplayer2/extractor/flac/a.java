package com.google.android.exoplayer2.extractor.flac;

import com.google.android.exoplayer2.extractor.c;
import com.google.android.exoplayer2.extractor.e;
import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.m;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final com.google.android.exoplayer2.extractor.a a;
    public final e b;
    public com.google.android.exoplayer2.extractor.b c;
    public final int d;

    public a(c cVar, e eVar, long j, long j2, long j3, long j4, long j5, int i) {
        this.b = eVar;
        this.d = i;
        this.a = new com.google.android.exoplayer2.extractor.a(cVar, j, j2, j3, j4, j5);
    }

    public static int a(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static int c(k kVar, long j, m mVar) {
        if (j == kVar.getPosition()) {
            return 0;
        }
        mVar.a = j;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cb, code lost:
    
        return c(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(com.google.android.exoplayer2.extractor.k r28, com.google.android.exoplayer2.extractor.m r29) {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.flac.a.b(com.google.android.exoplayer2.extractor.k, com.google.android.exoplayer2.extractor.m):int");
    }

    public final void d(long j) {
        com.google.android.exoplayer2.extractor.b bVar = this.c;
        if (bVar == null || bVar.a != j) {
            com.google.android.exoplayer2.extractor.a aVar = this.a;
            this.c = new com.google.android.exoplayer2.extractor.b(j, aVar.a.a(j), aVar.c, aVar.d, aVar.e, aVar.f);
        }
    }
}
