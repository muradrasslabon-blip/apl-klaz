package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m {
    public final int a;
    public long b;
    public int c;
    public int d;

    public m(m mVar) {
        this.a = mVar.c;
        this.b = mVar.b;
        this.c = mVar.a;
        this.d = mVar.d;
    }

    public byte[] a() {
        byte[] bArr = new byte[32];
        org.bouncycastle.util.d.j(this.a, 0, bArr);
        org.bouncycastle.util.d.n(4, this.b, bArr);
        org.bouncycastle.util.d.j(this.c, 12, bArr);
        org.bouncycastle.util.d.j(this.d, 28, bArr);
        return bArr;
    }

    public m(int i) {
        this.c = 0;
        this.b = 0L;
        this.d = 0;
        this.a = i;
    }
}
