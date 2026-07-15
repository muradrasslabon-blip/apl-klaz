package org.bouncycastle.pqc.crypto.mlkem;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends org.bouncycastle.pqc.crypto.bike.a {
    public final byte[] c;
    public final byte[] d;

    public c(a aVar, byte[] bArr) {
        super((Object) aVar, false);
        this.c = org.bouncycastle.util.d.g(0, bArr.length - 32, bArr);
        this.d = org.bouncycastle.util.d.g(bArr.length - 32, bArr.length, bArr);
    }

    public final byte[] getEncoded() {
        return org.bouncycastle.util.d.d(this.c, this.d);
    }

    public c(a aVar, byte[] bArr, byte[] bArr2) {
        super((Object) aVar, false);
        this.c = org.bouncycastle.util.d.b(bArr);
        this.d = org.bouncycastle.util.d.b(bArr2);
    }
}
