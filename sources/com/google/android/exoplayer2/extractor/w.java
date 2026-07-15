package com.google.android.exoplayer2.extractor;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w {
    public final /* synthetic */ int a;
    public byte[] b;
    public int c;
    public int d;
    public int e;

    public w(byte[] bArr, int i, int i2) {
        this.a = 2;
        this.b = bArr;
        this.d = i;
        this.c = i2;
        this.e = 0;
        a();
    }

    public void a() {
        int i;
        int i2;
        switch (this.a) {
            case 1:
                int i3 = this.c;
                com.google.android.exoplayer2.util.a.i(i3 >= 0 && (i3 < (i = this.e) || (i3 == i && this.d == 0)));
                break;
            default:
                int i4 = this.d;
                com.google.android.exoplayer2.util.a.i(i4 >= 0 && (i4 < (i2 = this.c) || (i4 == i2 && this.e == 0)));
                break;
        }
    }

    public int b() {
        return ((this.e - this.c) * 8) - this.d;
    }

    public void c() {
        if (this.d == 0) {
            return;
        }
        this.d = 0;
        this.c++;
        a();
    }

    public boolean d(int i) {
        int i2 = this.d;
        int i3 = i / 8;
        int i4 = i2 + i3;
        int i5 = (this.e + i) - (i3 * 8);
        if (i5 > 7) {
            i4++;
            i5 -= 8;
        }
        while (true) {
            i2++;
            if (i2 > i4 || i4 >= this.c) {
                break;
            }
            if (o(i2)) {
                i4++;
                i2 += 2;
            }
        }
        int i6 = this.c;
        return i4 < i6 || (i4 == i6 && i5 == 0);
    }

    public boolean e() {
        int i = this.d;
        int i2 = this.e;
        int i3 = 0;
        while (this.d < this.c && !g()) {
            i3++;
        }
        boolean z = this.d == this.c;
        this.d = i;
        this.e = i2;
        return !z && d((i3 * 2) + 1);
    }

    public int f() {
        com.google.android.exoplayer2.util.a.i(this.d == 0);
        return this.c;
    }

    public final boolean g() {
        switch (this.a) {
            case 0:
                boolean z = (((this.b[this.d] & 255) >> this.e) & 1) == 1;
                q(1);
                return z;
            case 1:
                boolean z2 = (this.b[this.c] & (UserVerificationMethods.USER_VERIFY_PATTERN >> this.d)) != 0;
                p();
                return z2;
            default:
                boolean z3 = (this.b[this.d] & (UserVerificationMethods.USER_VERIFY_PATTERN >> this.e)) != 0;
                p();
                return z3;
        }
    }

    public final int h(int i) {
        switch (this.a) {
            case 0:
                int i2 = this.d;
                int iMin = Math.min(i, 8 - this.e);
                byte[] bArr = this.b;
                int i3 = i2 + 1;
                int i4 = ((bArr[i2] & 255) >> this.e) & (255 >> (8 - iMin));
                while (iMin < i) {
                    i4 |= (bArr[i3] & 255) << iMin;
                    iMin += 8;
                    i3++;
                }
                int i5 = i4 & ((-1) >>> (32 - i));
                q(i);
                return i5;
            case 1:
                if (i == 0) {
                    return 0;
                }
                this.d += i;
                int i6 = 0;
                while (true) {
                    int i7 = this.d;
                    if (i7 <= 8) {
                        byte[] bArr2 = this.b;
                        int i8 = this.c;
                        int i9 = ((-1) >>> (32 - i)) & (i6 | ((255 & bArr2[i8]) >> (8 - i7)));
                        if (i7 == 8) {
                            this.d = 0;
                            this.c = i8 + 1;
                        }
                        a();
                        return i9;
                    }
                    int i10 = i7 - 8;
                    this.d = i10;
                    byte[] bArr3 = this.b;
                    int i11 = this.c;
                    this.c = i11 + 1;
                    i6 |= (bArr3[i11] & 255) << i10;
                }
                break;
            default:
                this.e += i;
                int i12 = 0;
                while (true) {
                    int i13 = this.e;
                    int i14 = 2;
                    if (i13 <= 8) {
                        byte[] bArr4 = this.b;
                        int i15 = this.d;
                        int i16 = ((-1) >>> (32 - i)) & (i12 | ((255 & bArr4[i15]) >> (8 - i13)));
                        if (i13 == 8) {
                            this.e = 0;
                            this.d = i15 + (o(i15 + 1) ? 2 : 1);
                        }
                        a();
                        return i16;
                    }
                    int i17 = i13 - 8;
                    this.e = i17;
                    byte[] bArr5 = this.b;
                    int i18 = this.d;
                    i12 |= (bArr5[i18] & 255) << i17;
                    if (!o(i18 + 1)) {
                        i14 = 1;
                    }
                    this.d = i18 + i14;
                }
                break;
        }
    }

    public void i(int i, byte[] bArr) {
        int i2 = i >> 3;
        for (int i3 = 0; i3 < i2; i3++) {
            byte[] bArr2 = this.b;
            int i4 = this.c;
            int i5 = i4 + 1;
            this.c = i5;
            byte b = bArr2[i4];
            int i6 = this.d;
            byte b2 = (byte) (b << i6);
            bArr[i3] = b2;
            bArr[i3] = (byte) (((255 & bArr2[i5]) >> (8 - i6)) | b2);
        }
        int i7 = i & 7;
        if (i7 == 0) {
            return;
        }
        byte b3 = (byte) (bArr[i2] & (255 >> i7));
        bArr[i2] = b3;
        int i8 = this.d;
        if (i8 + i7 > 8) {
            byte[] bArr3 = this.b;
            int i9 = this.c;
            this.c = i9 + 1;
            bArr[i2] = (byte) (b3 | ((bArr3[i9] & 255) << i8));
            this.d = i8 - 8;
        }
        int i10 = this.d + i7;
        this.d = i10;
        byte[] bArr4 = this.b;
        int i11 = this.c;
        bArr[i2] = (byte) (((byte) (((255 & bArr4[i11]) >> (8 - i10)) << (8 - i7))) | bArr[i2]);
        if (i10 == 8) {
            this.d = 0;
            this.c = i11 + 1;
        }
        a();
    }

    public void j(int i, byte[] bArr) {
        com.google.android.exoplayer2.util.a.i(this.d == 0);
        System.arraycopy(this.b, this.c, bArr, 0, i);
        this.c += i;
        a();
    }

    public int k() {
        int i = 0;
        while (!g()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? h(i) : 0);
    }

    public int l() {
        int iK = k();
        return ((iK + 1) / 2) * (iK % 2 == 0 ? -1 : 1);
    }

    public void m(int i, byte[] bArr) {
        this.b = bArr;
        this.c = 0;
        this.d = 0;
        this.e = i;
    }

    public void n(int i) {
        int i2 = i / 8;
        this.c = i2;
        this.d = i - (i2 * 8);
        a();
    }

    public boolean o(int i) {
        if (2 > i || i >= this.c) {
            return false;
        }
        byte[] bArr = this.b;
        return bArr[i] == 3 && bArr[i + (-2)] == 0 && bArr[i - 1] == 0;
    }

    public void p() {
        switch (this.a) {
            case 1:
                int i = this.d + 1;
                this.d = i;
                if (i == 8) {
                    this.d = 0;
                    this.c++;
                }
                a();
                break;
            default:
                int i2 = this.e + 1;
                this.e = i2;
                if (i2 == 8) {
                    this.e = 0;
                    int i3 = this.d;
                    this.d = i3 + (o(i3 + 1) ? 2 : 1);
                }
                a();
                break;
        }
    }

    public final void q(int i) {
        int i2;
        switch (this.a) {
            case 0:
                int i3 = i / 8;
                int i4 = this.d + i3;
                this.d = i4;
                int i5 = (i - (i3 * 8)) + this.e;
                this.e = i5;
                boolean z = true;
                if (i5 > 7) {
                    this.d = i4 + 1;
                    this.e = i5 - 8;
                }
                int i6 = this.d;
                if (i6 < 0 || (i6 >= (i2 = this.c) && (i6 != i2 || this.e != 0))) {
                    z = false;
                }
                com.google.android.exoplayer2.util.a.i(z);
                break;
            case 1:
                int i7 = i / 8;
                int i8 = this.c + i7;
                this.c = i8;
                int i9 = (i - (i7 * 8)) + this.d;
                this.d = i9;
                if (i9 > 7) {
                    this.c = i8 + 1;
                    this.d = i9 - 8;
                }
                a();
                break;
            default:
                int i10 = this.d;
                int i11 = i / 8;
                int i12 = i10 + i11;
                this.d = i12;
                int i13 = (i - (i11 * 8)) + this.e;
                this.e = i13;
                if (i13 > 7) {
                    this.d = i12 + 1;
                    this.e = i13 - 8;
                }
                while (true) {
                    i10++;
                    if (i10 > this.d) {
                        a();
                        break;
                    } else if (o(i10)) {
                        this.d++;
                        i10 += 2;
                    }
                }
                break;
        }
    }

    public void r(int i) {
        com.google.android.exoplayer2.util.a.i(this.d == 0);
        this.c += i;
        a();
    }

    public w() {
        this.a = 1;
        this.b = com.google.android.exoplayer2.util.v.f;
    }

    public w(byte[] bArr) {
        this.a = 0;
        this.b = bArr;
        this.c = bArr.length;
    }

    public w(byte[] bArr, int i) {
        this.a = 1;
        this.b = bArr;
        this.e = i;
    }
}
