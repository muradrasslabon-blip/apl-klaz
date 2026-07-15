package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class p {
    public static final int[] a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean a(com.google.android.exoplayer2.extractor.k kVar, boolean z, boolean z2) {
        boolean z3;
        int i;
        int i2;
        long length = kVar.getLength();
        long j = -1;
        int i3 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j2 = 4096;
        if (i3 != 0 && length <= 4096) {
            j2 = length;
        }
        int i4 = (int) j2;
        com.google.android.exoplayer2.text.cea.f fVar = new com.google.android.exoplayer2.text.cea.f(64);
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (i6 < i4) {
            fVar.v(8);
            if (!kVar.c(fVar.a, i5, 8, true)) {
                break;
            }
            long jP = fVar.p();
            int iD = fVar.d();
            if (jP == 1) {
                kVar.a(8, 8, fVar.a);
                fVar.x(16);
                i = i6;
                i2 = 16;
                jP = fVar.j();
            } else {
                if (jP == 0) {
                    long length2 = kVar.getLength();
                    if (length2 != j) {
                        jP = (length2 - kVar.g()) + 8;
                    }
                }
                i = i6;
                i2 = 8;
            }
            long j3 = i2;
            if (jP < j3) {
                return false;
            }
            int i7 = i + i2;
            if (iD == 1836019574) {
                i4 += (int) jP;
                if (i3 != 0 && i4 > length) {
                    i4 = (int) length;
                }
                i6 = i7;
            } else {
                if (iD == 1836019558 || iD == 1836475768) {
                    z3 = true;
                    break;
                }
                int i8 = i3;
                if ((((long) i7) + jP) - j3 >= i4) {
                    break;
                }
                int i9 = (int) (jP - j3);
                i6 = i7 + i9;
                if (iD == 1718909296) {
                    if (i9 < 8) {
                        return false;
                    }
                    fVar.v(i9);
                    kVar.a(0, i9, fVar.a);
                    int i10 = i9 / 4;
                    for (int i11 = 0; i11 < i10; i11++) {
                        if (i11 != 1) {
                            int iD2 = fVar.d();
                            if ((iD2 >>> 8) != 3368816 && (iD2 != 1751476579 || !z2)) {
                                for (int i12 = 0; i12 < 29; i12++) {
                                    if (a[i12] != iD2) {
                                    }
                                }
                            }
                            z4 = true;
                            break;
                        }
                        fVar.z(4);
                    }
                    if (!z4) {
                        return false;
                    }
                } else if (i9 != 0) {
                    kVar.i(i9);
                }
                i3 = i8;
            }
            j = -1;
            i5 = 0;
        }
        z3 = false;
        return z4 && z == z3;
    }
}
