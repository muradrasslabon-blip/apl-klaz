package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends m {
    public final int e;
    public final int f;

    public h(g gVar) {
        super(gVar);
        this.e = gVar.e;
        this.f = gVar.f;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.m
    public final byte[] a() {
        byte[] bArrA = super.a();
        org.bouncycastle.util.d.j(0, 16, bArrA);
        org.bouncycastle.util.d.j(this.e, 20, bArrA);
        org.bouncycastle.util.d.j(this.f, 24, bArrA);
        return bArrA;
    }
}
