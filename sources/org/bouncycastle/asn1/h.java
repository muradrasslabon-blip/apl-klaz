package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class h extends r {
    public final byte[] a;

    public h(byte[] bArr) {
        if (bArr.length < 4) {
            com.google.gson.internal.b.n("GeneralizedTime string too short");
            throw null;
        }
        this.a = bArr;
        if (q(0) && q(1) && q(2) && q(3)) {
            return;
        }
        com.google.gson.internal.b.n("illegal characters in GeneralizedTime string");
        throw null;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.k
    public final int hashCode() {
        return org.bouncycastle.util.d.i(this.a);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean i(r rVar) {
        if (!(rVar instanceof h)) {
            return false;
        }
        return Arrays.equals(this.a, ((h) rVar).a);
    }

    @Override // org.bouncycastle.asn1.r
    public void j(q qVar, boolean z) {
        qVar.m(this.a, 24, z);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean k() {
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public int l(boolean z) {
        return q.g(this.a.length, z);
    }

    @Override // org.bouncycastle.asn1.r
    public r o() {
        return new n0(this.a);
    }

    public final boolean q(int i) {
        byte b;
        byte[] bArr = this.a;
        return bArr.length > i && (b = bArr[i]) >= 48 && b <= 57;
    }
}
