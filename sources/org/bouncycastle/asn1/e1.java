package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes5.dex */
public class e1 extends q {
    @Override // org.bouncycastle.asn1.q
    public void l(e[] eVarArr) {
        for (e eVar : eVarArr) {
            eVar.f().p().j(this, true);
        }
    }

    @Override // org.bouncycastle.asn1.q
    public void q(r rVar) {
        rVar.p().j(this, true);
    }

    @Override // org.bouncycastle.asn1.q
    public void r(r[] rVarArr) {
        for (r rVar : rVarArr) {
            rVar.p().j(this, true);
        }
    }

    @Override // org.bouncycastle.asn1.q
    public final e1 e() {
        return this;
    }
}
