package org.bouncycastle.pqc.crypto.xmss;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends m {
    public final int e;
    public final int f;
    public final int g;

    public k(i iVar) {
        super(iVar);
        this.e = iVar.e;
        this.f = iVar.f;
        this.g = iVar.g;
    }

    @Override // org.bouncycastle.pqc.crypto.xmss.m
    public final byte[] a() {
        byte[] bArrA = super.a();
        org.bouncycastle.util.d.j(this.e, 16, bArrA);
        org.bouncycastle.util.d.j(this.f, 20, bArrA);
        org.bouncycastle.util.d.j(this.g, 24, bArrA);
        return bArrA;
    }
}
