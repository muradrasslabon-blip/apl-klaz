package org.bouncycastle.crypto.digests;

import androidx.camera.camera2.adapter.b0;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends a {
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int[] i;
    public int j;

    @Override // org.bouncycastle.crypto.h
    public final String b() {
        return "SHA-1";
    }

    @Override // org.bouncycastle.crypto.h
    public final int c() {
        return 20;
    }

    @Override // org.bouncycastle.crypto.h
    public final int d(int i, byte[] bArr) {
        f();
        org.bouncycastle.util.d.j(this.d, i, bArr);
        org.bouncycastle.util.d.j(this.e, i + 4, bArr);
        org.bouncycastle.util.d.j(this.f, i + 8, bArr);
        org.bouncycastle.util.d.j(this.g, i + 12, bArr);
        org.bouncycastle.util.d.j(this.h, i + 16, bArr);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.crypto.digests.a
    public final void g() {
        int[] iArr = this.i;
        for (int i = 16; i < 80; i++) {
            int i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
            iArr[i] = (i2 >>> 31) | (i2 << 1);
        }
        int iR = this.d;
        int iR2 = this.e;
        int i3 = this.f;
        int i4 = this.g;
        int i5 = this.h;
        int i6 = 0;
        for (int i7 = 0; i7 < 4; i7++) {
            int iR3 = b0.r(((iR2 & i3) | ((~iR2) & i4)) + ((iR << 5) | (iR >>> 27)), iArr[i6], 1518500249, i5);
            int i8 = (iR2 >>> 2) | (iR2 << 30);
            int iR4 = b0.r(((iR & i8) | ((~iR) & i3)) + ((iR3 << 5) | (iR3 >>> 27)), iArr[i6 + 1], 1518500249, i4);
            int i9 = (iR >>> 2) | (iR << 30);
            int iR5 = b0.r(((iR3 & i9) | ((~iR3) & i8)) + ((iR4 << 5) | (iR4 >>> 27)), iArr[i6 + 2], 1518500249, i3);
            i5 = (iR3 >>> 2) | (iR3 << 30);
            int i10 = i6 + 4;
            iR2 = b0.r(((iR4 & i5) | ((~iR4) & i9)) + ((iR5 << 5) | (iR5 >>> 27)), iArr[i6 + 3], 1518500249, i8);
            i4 = (iR4 >>> 2) | (iR4 << 30);
            i6 += 5;
            iR = b0.r(((iR5 & i4) | ((~iR5) & i5)) + ((iR2 << 5) | (iR2 >>> 27)), iArr[i10], 1518500249, i9);
            i3 = (iR5 >>> 2) | (iR5 << 30);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            int iR6 = b0.r(((iR << 5) | (iR >>> 27)) + ((iR2 ^ i3) ^ i4), iArr[i6], 1859775393, i5);
            int i12 = (iR2 >>> 2) | (iR2 << 30);
            int iR7 = b0.r(((iR6 << 5) | (iR6 >>> 27)) + ((iR ^ i12) ^ i3), iArr[i6 + 1], 1859775393, i4);
            int i13 = (iR >>> 2) | (iR << 30);
            int iR8 = b0.r(((iR7 << 5) | (iR7 >>> 27)) + ((iR6 ^ i13) ^ i12), iArr[i6 + 2], 1859775393, i3);
            i5 = (iR6 >>> 2) | (iR6 << 30);
            int i14 = i6 + 4;
            iR2 = b0.r(((iR8 << 5) | (iR8 >>> 27)) + ((iR7 ^ i5) ^ i13), iArr[i6 + 3], 1859775393, i12);
            i4 = (iR7 >>> 2) | (iR7 << 30);
            i6 += 5;
            iR = b0.r(((iR2 << 5) | (iR2 >>> 27)) + ((iR8 ^ i4) ^ i5), iArr[i14], 1859775393, i13);
            i3 = (iR8 >>> 2) | (iR8 << 30);
        }
        for (int i15 = 0; i15 < 4; i15++) {
            int iR9 = b0.r((((i3 | i4) & iR2) | (i3 & i4)) + ((iR << 5) | (iR >>> 27)), iArr[i6], -1894007588, i5);
            int i16 = (iR2 >>> 2) | (iR2 << 30);
            int iR10 = b0.r((((i16 | i3) & iR) | (i16 & i3)) + ((iR9 << 5) | (iR9 >>> 27)), iArr[i6 + 1], -1894007588, i4);
            int i17 = (iR >>> 2) | (iR << 30);
            int iR11 = b0.r((((i17 | i16) & iR9) | (i17 & i16)) + ((iR10 << 5) | (iR10 >>> 27)), iArr[i6 + 2], -1894007588, i3);
            i5 = (iR9 >>> 2) | (iR9 << 30);
            int i18 = i6 + 4;
            iR2 = b0.r((((i5 | i17) & iR10) | (i5 & i17)) + ((iR11 << 5) | (iR11 >>> 27)), iArr[i6 + 3], -1894007588, i16);
            i4 = (iR10 >>> 2) | (iR10 << 30);
            i6 += 5;
            iR = b0.r((((i4 | i5) & iR11) | (i4 & i5)) + ((iR2 << 5) | (iR2 >>> 27)), iArr[i18], -1894007588, i17);
            i3 = (iR11 >>> 2) | (iR11 << 30);
        }
        for (int i19 = 0; i19 <= 3; i19++) {
            int iR12 = b0.r(((iR << 5) | (iR >>> 27)) + ((iR2 ^ i3) ^ i4), iArr[i6], -899497514, i5);
            int i20 = (iR2 >>> 2) | (iR2 << 30);
            int iR13 = b0.r(((iR12 << 5) | (iR12 >>> 27)) + ((iR ^ i20) ^ i3), iArr[i6 + 1], -899497514, i4);
            int i21 = (iR >>> 2) | (iR << 30);
            int iR14 = b0.r(((iR13 << 5) | (iR13 >>> 27)) + ((iR12 ^ i21) ^ i20), iArr[i6 + 2], -899497514, i3);
            i5 = (iR12 >>> 2) | (iR12 << 30);
            int i22 = i6 + 4;
            iR2 = b0.r(((iR14 << 5) | (iR14 >>> 27)) + ((iR13 ^ i5) ^ i21), iArr[i6 + 3], -899497514, i20);
            i4 = (iR13 >>> 2) | (iR13 << 30);
            i6 += 5;
            iR = b0.r(((iR2 << 5) | (iR2 >>> 27)) + ((iR14 ^ i4) ^ i5), iArr[i22], -899497514, i21);
            i3 = (iR14 >>> 2) | (iR14 << 30);
        }
        this.d += iR;
        this.e += iR2;
        this.f += i3;
        this.g += i4;
        this.h += i5;
        this.j = 0;
        for (int i23 = 0; i23 < 16; i23++) {
            iArr[i23] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.a
    public final void h(long j) {
        if (this.j > 14) {
            g();
        }
        int[] iArr = this.i;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // org.bouncycastle.crypto.digests.a
    public final void i(int i, byte[] bArr) {
        this.i[this.j] = org.bouncycastle.util.d.a(i, bArr);
        int i2 = this.j + 1;
        this.j = i2;
        if (i2 == 16) {
            g();
        }
    }

    @Override // org.bouncycastle.crypto.digests.a, org.bouncycastle.crypto.h
    public final void reset() {
        super.reset();
        this.d = 1732584193;
        this.e = -271733879;
        this.f = -1732584194;
        this.g = 271733878;
        this.h = -1009589776;
        this.j = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.i;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }
}
