package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.k;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class f {
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public final int[] f = new int[255];
    public final com.google.android.exoplayer2.text.cea.f g = new com.google.android.exoplayer2.text.cea.f(255);

    public final boolean a(k kVar, boolean z) throws ParserException, EOFException {
        boolean zC;
        boolean zC2;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        com.google.android.exoplayer2.text.cea.f fVar = this.g;
        fVar.v(27);
        try {
            zC = kVar.c(fVar.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zC = false;
        }
        if (zC && fVar.p() == 1332176723) {
            if (fVar.o() == 0) {
                this.a = fVar.o();
                byte[] bArr = fVar.a;
                int i = fVar.b;
                int i2 = i + 1;
                fVar.b = i2;
                long j = ((long) bArr[i]) & 255;
                int i3 = i + 2;
                fVar.b = i3;
                long j2 = j | ((((long) bArr[i2]) & 255) << 8);
                int i4 = i + 3;
                fVar.b = i4;
                long j3 = j2 | ((((long) bArr[i3]) & 255) << 16);
                int i5 = i + 4;
                fVar.b = i5;
                long j4 = j3 | ((((long) bArr[i4]) & 255) << 24);
                int i6 = i + 5;
                fVar.b = i6;
                long j5 = j4 | ((((long) bArr[i5]) & 255) << 32);
                int i7 = i + 6;
                fVar.b = i7;
                long j6 = j5 | ((((long) bArr[i6]) & 255) << 40);
                int i8 = i + 7;
                fVar.b = i8;
                long j7 = j6 | ((((long) bArr[i7]) & 255) << 48);
                fVar.b = i + 8;
                this.b = ((((long) bArr[i8]) & 255) << 56) | j7;
                fVar.g();
                fVar.g();
                fVar.g();
                int iO = fVar.o();
                this.c = iO;
                this.d = iO + 27;
                fVar.v(iO);
                try {
                    zC2 = kVar.c(fVar.a, 0, this.c, z);
                } catch (EOFException e2) {
                    if (!z) {
                        throw e2;
                    }
                    zC2 = false;
                }
                if (zC2) {
                    for (int i9 = 0; i9 < this.c; i9++) {
                        int iO2 = fVar.o();
                        this.f[i9] = iO2;
                        this.e += iO2;
                    }
                    return true;
                }
            } else if (!z) {
                throw ParserException.b("unsupported bit stream revision");
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
    
        if (r10 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0053, code lost:
    
        if (r9.getPosition() >= r10) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005a, code lost:
    
        if (r9.m() == (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b(com.google.android.exoplayer2.extractor.k r9, long r10) {
        /*
            r8 = this;
            long r0 = r9.getPosition()
            long r2 = r9.g()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            com.google.android.exoplayer2.util.a.f(r0)
            com.google.android.exoplayer2.text.cea.f r8 = r8.g
            r0 = 4
            r8.v(r0)
        L1a:
            r3 = -1
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 == 0) goto L2b
            long r4 = r9.getPosition()
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L4b
        L2b:
            byte[] r4 = r8.a
            boolean r4 = r9.c(r4, r1, r0, r2)     // Catch: java.io.EOFException -> L32
            goto L33
        L32:
            r4 = r1
        L33:
            if (r4 == 0) goto L4b
            r8.y(r1)
            long r3 = r8.p()
            r5 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L47
            r9.e()
            return r2
        L47:
            r9.j(r2)
            goto L1a
        L4b:
            if (r3 == 0) goto L55
            long r4 = r9.getPosition()
            int r8 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r8 >= 0) goto L5d
        L55:
            int r8 = r9.m()
            r0 = -1
            if (r8 == r0) goto L5d
            goto L4b
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ogg.f.b(com.google.android.exoplayer2.extractor.k, long):boolean");
    }
}
