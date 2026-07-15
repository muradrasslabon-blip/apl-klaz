package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 extends r {
    public final byte[] a;

    static {
        new a(o0.class, 1);
    }

    public o0(byte[] bArr) {
        if (bArr != null) {
            this.a = bArr;
        } else {
            com.braze.models.r.c("'contents' cannot be null");
            throw null;
        }
    }

    @Override // org.bouncycastle.asn1.r, org.bouncycastle.asn1.k
    public final int hashCode() {
        return org.bouncycastle.util.d.i(this.a);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean i(r rVar) {
        if (rVar instanceof o0) {
            return Arrays.equals(this.a, ((o0) rVar).a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final void j(q qVar, boolean z) {
        qVar.m(this.a, 25, z);
    }

    @Override // org.bouncycastle.asn1.r
    public final boolean k() {
        return false;
    }

    @Override // org.bouncycastle.asn1.r
    public final int l(boolean z) {
        return q.g(this.a.length, z);
    }
}
