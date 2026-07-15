package kotlin.io.encoding;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.braze.l1;
import com.google.android.gms.common.api.Api;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static final a f;
    public static final byte[] g;
    public static final c h;
    public final boolean a;
    public final boolean b;
    public final int c;
    public final b d;
    public final int e;

    static {
        b bVar = b.PRESENT;
        f = new a(false, false, -1, bVar);
        g = new byte[]{13, 10};
        h = new c(true, false, -1, bVar);
        new c(false, true, 76, bVar);
        new c(false, true, 64, bVar);
    }

    public c(boolean z, boolean z2, int i, b bVar) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = bVar;
        if (z && z2) {
            com.google.gson.internal.b.n("Failed requirement.");
            throw null;
        }
        this.e = i / 4;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] a(kotlin.io.encoding.c r20, java.lang.CharSequence r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.encoding.c.a(kotlin.io.encoding.c, java.lang.CharSequence, int, int):byte[]");
    }

    public static String b(c cVar, byte[] bArr) {
        int i;
        int length = bArr.length;
        cVar.getClass();
        b bVar = cVar.d;
        kotlin.collections.c.a(0, length, bArr.length);
        int iC = cVar.c(length);
        byte[] bArr2 = new byte[iC];
        kotlin.collections.c.a(0, length, bArr.length);
        int iC2 = cVar.c(length);
        if (iC < 0) {
            com.google.gson.internal.b.v(s.l(iC, "destination offset: 0, destination size: "));
            return null;
        }
        if (iC2 < 0 || iC2 > iC) {
            com.google.gson.internal.b.v(g1.m(iC, iC2, "The destination array does not have enough capacity, destination offset: 0, destination size: ", ", capacity needed: "));
            return null;
        }
        byte[] bArr3 = cVar.a ? d.c : d.a;
        int i2 = cVar.b ? cVar.e : Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = i3 + 2;
            if (i >= length) {
                break;
            }
            int iMin = Math.min((length - i3) / 3, i2);
            for (int i5 = 0; i5 < iMin; i5++) {
                int i6 = bArr[i3] & 255;
                int i7 = i3 + 2;
                int i8 = bArr[i3 + 1] & 255;
                i3 += 3;
                int i9 = (i8 << 8) | (i6 << 16) | (bArr[i7] & 255);
                bArr2[i4] = bArr3[i9 >>> 18];
                bArr2[i4 + 1] = bArr3[(i9 >>> 12) & 63];
                int i10 = i4 + 3;
                bArr2[i4 + 2] = bArr3[(i9 >>> 6) & 63];
                i4 += 4;
                bArr2[i10] = bArr3[i9 & 63];
            }
            if (iMin == i2 && i3 != length) {
                int i11 = i4 + 1;
                byte[] bArr4 = g;
                bArr2[i4] = bArr4[0];
                i4 += 2;
                bArr2[i11] = bArr4[1];
            }
        }
        int i12 = length - i3;
        if (i12 == 1) {
            int i13 = i3 + 1;
            int i14 = (bArr[i3] & 255) << 4;
            bArr2[i4] = bArr3[i14 >>> 6];
            int i15 = i4 + 2;
            bArr2[i4 + 1] = bArr3[i14 & 63];
            if (bVar == b.PRESENT || bVar == b.PRESENT_OPTIONAL) {
                bArr2[i15] = 61;
                bArr2[i4 + 3] = 61;
            }
            i3 = i13;
        } else if (i12 == 2) {
            int i16 = ((bArr[i3 + 1] & 255) << 2) | ((bArr[i3] & 255) << 10);
            bArr2[i4] = bArr3[i16 >>> 12];
            int i17 = i4 + 2;
            bArr2[i4 + 1] = bArr3[(i16 >>> 6) & 63];
            int i18 = i4 + 3;
            bArr2[i17] = bArr3[i16 & 63];
            if (bVar == b.PRESENT || bVar == b.PRESENT_OPTIONAL) {
                bArr2[i18] = 61;
            }
            i3 = i;
        }
        if (i3 == length) {
            return new String(bArr2, kotlin.text.a.e);
        }
        l1.a("Check failed.");
        return null;
    }

    public final int c(int i) {
        int i2 = i / 3;
        int i3 = i % 3;
        int i4 = 4;
        int i5 = i2 * 4;
        if (i3 != 0) {
            b bVar = b.PRESENT;
            b bVar2 = this.d;
            if (bVar2 != bVar && bVar2 != b.PRESENT_OPTIONAL) {
                i4 = i3 + 1;
            }
            i5 += i4;
        }
        if (i5 < 0) {
            com.google.gson.internal.b.n("Input is too big");
            return 0;
        }
        if (this.b) {
            i5 += ((i5 - 1) / this.c) * 2;
        }
        if (i5 >= 0) {
            return i5;
        }
        com.google.gson.internal.b.n("Input is too big");
        return 0;
    }
}
