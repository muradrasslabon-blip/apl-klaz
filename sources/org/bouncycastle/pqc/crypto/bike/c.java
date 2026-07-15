package org.bouncycastle.pqc.crypto.bike;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {
    public byte[] c;
    public byte[] d;
    public byte[] e;

    public final byte[] getEncoded() {
        byte[] bArr = this.c;
        byte[] bArr2 = this.d;
        byte[] bArr3 = this.e;
        if (bArr == null) {
            return org.bouncycastle.util.d.d(bArr2, bArr3);
        }
        if (bArr2 == null) {
            return org.bouncycastle.util.d.d(bArr, bArr3);
        }
        if (bArr3 == null) {
            return org.bouncycastle.util.d.d(bArr, bArr2);
        }
        byte[] bArr4 = new byte[bArr.length + bArr2.length + bArr3.length];
        System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr4, length, bArr2.length);
        System.arraycopy(bArr3, 0, bArr4, length + bArr2.length, bArr3.length);
        return bArr4;
    }
}
