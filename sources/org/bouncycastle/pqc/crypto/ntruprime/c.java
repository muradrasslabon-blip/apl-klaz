package org.bouncycastle.pqc.crypto.ntruprime;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends org.bouncycastle.pqc.crypto.bike.a {
    public final byte[] c;
    public final byte[] d;

    public c(a aVar, byte[] bArr) {
        super((Object) aVar, false);
        byte[] bArrG = org.bouncycastle.util.d.g(0, 32, bArr);
        this.c = bArrG;
        this.d = org.bouncycastle.util.d.g(bArrG.length, bArr.length, bArr);
    }
}
