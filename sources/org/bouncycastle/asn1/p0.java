package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends r {
    public final byte[] a;

    public p0(byte[] bArr) {
        this.a = bArr;
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.k
    public final int hashCode() {
        return org.bouncycastle.util.d.i(this.a);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean i(r rVar) {
        if (rVar instanceof p0) {
            return Arrays.equals(this.a, ((p0) rVar).a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final void j(q qVar, boolean z) {
        qVar.m(this.a, 22, z);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean k() {
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final int l(boolean z) {
        return q.g(this.a.length, z);
    }

    public final String toString() {
        return org.bouncycastle.util.f.a(this.a);
    }
}
