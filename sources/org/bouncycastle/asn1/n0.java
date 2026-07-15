package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends h {
    @Override // org.bouncycastle.asn1.h, org.bouncycastle.asn1.r
    public final void j(q qVar, boolean z) {
        qVar.m(r(), 24, z);
    }

    @Override // org.bouncycastle.asn1.h, org.bouncycastle.asn1.r
    public final int l(boolean z) {
        return q.g(r().length, z);
    }

    public final byte[] r() {
        byte[] bArr = this.a;
        if (bArr[bArr.length - 1] == 90) {
            if (!q(10) || !q(11)) {
                byte[] bArr2 = new byte[bArr.length + 4];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                String str = org.bouncycastle.util.f.a;
                byte[] bArr3 = new byte[5];
                for (int i = 0; i != 5; i++) {
                    bArr3[i] = (byte) "0000Z".charAt(i);
                }
                System.arraycopy(bArr3, 0, bArr2, bArr.length - 1, 5);
                return bArr2;
            }
            if (!q(12) || !q(13)) {
                byte[] bArr4 = new byte[bArr.length + 2];
                System.arraycopy(bArr, 0, bArr4, 0, bArr.length - 1);
                String str2 = org.bouncycastle.util.f.a;
                byte[] bArr5 = new byte[3];
                for (int i2 = 0; i2 != 3; i2++) {
                    bArr5[i2] = (byte) "00Z".charAt(i2);
                }
                System.arraycopy(bArr5, 0, bArr4, bArr.length - 1, 3);
                return bArr4;
            }
            for (int i3 = 0; i3 != bArr.length; i3++) {
                if (bArr[i3] == 46 && i3 == 14) {
                    int length = bArr.length - 2;
                    while (length > 0 && bArr[length] == 48) {
                        length--;
                    }
                    if (bArr[length] == 46) {
                        byte[] bArr6 = new byte[length + 1];
                        System.arraycopy(bArr, 0, bArr6, 0, length);
                        bArr6[length] = 90;
                        return bArr6;
                    }
                    byte[] bArr7 = new byte[length + 2];
                    int i4 = length + 1;
                    System.arraycopy(bArr, 0, bArr7, 0, i4);
                    bArr7[i4] = 90;
                    return bArr7;
                }
            }
        }
        return bArr;
    }

    @Override // org.bouncycastle.asn1.h, org.bouncycastle.asn1.r
    public final r o() {
        return this;
    }

    @Override // org.bouncycastle.asn1.r
    public final r p() {
        return this;
    }
}
