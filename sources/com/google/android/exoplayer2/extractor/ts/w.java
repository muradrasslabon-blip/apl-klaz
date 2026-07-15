package com.google.android.exoplayer2.extractor.ts;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public final /* synthetic */ int a;
    public final com.google.android.exoplayer2.util.u b;
    public final com.google.android.exoplayer2.text.cea.f c;
    public boolean d;
    public boolean e;
    public boolean f;
    public long g;
    public long h;
    public long i;

    public w(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new com.google.android.exoplayer2.util.u(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new com.google.android.exoplayer2.text.cea.f();
                break;
            default:
                this.b = new com.google.android.exoplayer2.util.u(0L);
                this.g = -9223372036854775807L;
                this.h = -9223372036854775807L;
                this.i = -9223372036854775807L;
                this.c = new com.google.android.exoplayer2.text.cea.f();
                break;
        }
    }

    public static int b(int i, byte[] bArr) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static long c(com.google.android.exoplayer2.text.cea.f fVar) {
        int i = fVar.b;
        if (fVar.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        fVar.c(0, 9, bArr);
        fVar.y(i);
        byte b = bArr[0];
        if ((b & 196) == 68) {
            byte b2 = bArr[2];
            if ((b2 & 4) == 4) {
                byte b3 = bArr[4];
                if ((b3 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = b;
                    long j2 = b2;
                    return ((j2 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b3) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    public final void a(com.google.android.exoplayer2.extractor.k kVar) {
        int i = this.a;
        com.google.android.exoplayer2.text.cea.f fVar = this.c;
        switch (i) {
            case 0:
                byte[] bArr = com.google.android.exoplayer2.util.v.f;
                fVar.getClass();
                fVar.w(bArr.length, bArr);
                this.d = true;
                kVar.e();
                break;
            default:
                byte[] bArr2 = com.google.android.exoplayer2.util.v.f;
                fVar.getClass();
                fVar.w(bArr2.length, bArr2);
                this.d = true;
                kVar.e();
                break;
        }
    }
}
