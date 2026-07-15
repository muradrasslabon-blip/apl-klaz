package org.bouncycastle.crypto.digests;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements org.bouncycastle.crypto.h {
    public final byte[] a = new byte[4];
    public int b = 0;
    public long c;

    public a(org.bouncycastle.crypto.c cVar) {
    }

    @Override // org.bouncycastle.crypto.h
    public final void a(byte b) {
        int i = this.b;
        int i2 = i + 1;
        this.b = i2;
        byte[] bArr = this.a;
        bArr[i] = b;
        if (i2 == bArr.length) {
            i(0, bArr);
            this.b = 0;
        }
        this.c++;
    }

    @Override // org.bouncycastle.crypto.h
    public final void e(int i, int i2, byte[] bArr) {
        int i3 = 0;
        int iMax = Math.max(0, i2);
        int i4 = this.b;
        byte[] bArr2 = this.a;
        if (i4 != 0) {
            int i5 = 0;
            while (true) {
                if (i5 >= iMax) {
                    i3 = i5;
                    break;
                }
                int i6 = this.b;
                int i7 = i6 + 1;
                this.b = i7;
                int i8 = i5 + 1;
                bArr2[i6] = bArr[i5 + i];
                if (i7 == 4) {
                    i(0, bArr2);
                    this.b = 0;
                    i3 = i8;
                    break;
                }
                i5 = i8;
            }
        }
        int i9 = iMax - 3;
        while (i3 < i9) {
            i(i + i3, bArr);
            i3 += 4;
        }
        while (i3 < iMax) {
            int i10 = this.b;
            this.b = i10 + 1;
            bArr2[i10] = bArr[i3 + i];
            i3++;
        }
        this.c += (long) iMax;
    }

    public final void f() {
        long j = this.c << 3;
        byte b = -128;
        while (true) {
            a(b);
            if (this.b == 0) {
                h(j);
                g();
                return;
            }
            b = 0;
        }
    }

    public abstract void g();

    public abstract void h(long j);

    public abstract void i(int i, byte[] bArr);

    @Override // org.bouncycastle.crypto.h
    public void reset() {
        this.c = 0L;
        this.b = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return;
            }
            bArr[i] = 0;
            i++;
        }
    }
}
