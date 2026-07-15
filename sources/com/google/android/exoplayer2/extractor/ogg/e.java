package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.k;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    public final f a = new f();
    public final com.google.android.exoplayer2.text.cea.f b = new com.google.android.exoplayer2.text.cea.f(new byte[65025], 0);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            f fVar = this.a;
            if (i5 >= fVar.c) {
                break;
            }
            int[] iArr = fVar.f;
            this.d = i4 + 1;
            i2 = iArr[i5];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final boolean b(k kVar) {
        int i;
        com.google.android.exoplayer2.util.a.i(kVar != null);
        boolean z = this.e;
        com.google.android.exoplayer2.text.cea.f fVar = this.b;
        if (z) {
            this.e = false;
            fVar.v(0);
        }
        while (!this.e) {
            int i2 = this.c;
            f fVar2 = this.a;
            if (i2 < 0) {
                if (fVar2.b(kVar, -1L) && fVar2.a(kVar, true)) {
                    int iA = fVar2.d;
                    if ((fVar2.a & 1) == 1 && fVar.c == 0) {
                        iA += a(0);
                        i = this.d;
                    } else {
                        i = 0;
                    }
                    try {
                        kVar.j(iA);
                        this.c = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int iA2 = a(this.c);
            int i3 = this.c + this.d;
            if (iA2 > 0) {
                fVar.b(fVar.c + iA2);
                try {
                    kVar.readFully(fVar.a, fVar.c, iA2);
                    fVar.x(fVar.c + iA2);
                    this.e = fVar2.f[i3 + (-1)] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == fVar2.c) {
                i3 = -1;
            }
            this.c = i3;
        }
        return true;
    }
}
