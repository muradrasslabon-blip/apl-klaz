package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends k {
    public static r n(byte[] bArr) throws IOException {
        i iVar = new i(new ByteArrayInputStream(bArr), bArr.length, false);
        try {
            r rVarP = iVar.p();
            if (iVar.available() == 0) {
                return rVarP;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            okhttp3.internal.f.i("cannot recognise object in stream");
            return null;
        }
    }

    @Override // org.bouncycastle.asn1.k
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && i(((e) obj).f());
    }

    @Override // org.bouncycastle.asn1.k
    public abstract int hashCode();

    public abstract boolean i(r rVar);

    public abstract void j(q qVar, boolean z);

    public abstract boolean k();

    public abstract int l(boolean z);

    public final boolean m(r rVar) {
        return this == rVar || i(rVar);
    }

    @Override // org.bouncycastle.asn1.k, org.bouncycastle.asn1.e
    public final r f() {
        return this;
    }

    public r o() {
        return this;
    }

    public r p() {
        return this;
    }
}
