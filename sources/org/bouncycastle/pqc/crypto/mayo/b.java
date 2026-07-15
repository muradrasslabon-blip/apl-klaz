package org.bouncycastle.pqc.crypto.mayo;

import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends org.bouncycastle.pqc.crypto.bike.a {
    public final byte[] c;

    public b(a aVar, byte[] bArr) {
        super((Object) aVar, true);
        this.c = d.b(bArr);
    }

    public final byte[] getEncoded() {
        return d.b(this.c);
    }
}
