package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends r {
    public final o0 a;

    public l(o0 o0Var) {
        this.a = o0Var;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.k
    public final int hashCode() {
        return ~org.bouncycastle.util.d.i(this.a.a);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean i(r rVar) {
        if (rVar instanceof l) {
            return this.a.i(((l) rVar).a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final void j(q qVar, boolean z) throws IOException {
        qVar.p(7, z);
        qVar.m(this.a.a, 25, false);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean k() {
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final int l(boolean z) {
        return this.a.l(z);
    }

    @Override // org.bouncycastle.asn1.r
    public final r o() {
        return this;
    }

    @Override // org.bouncycastle.asn1.r
    public final r p() {
        return this;
    }
}
