package org.bouncycastle.pqc.crypto.crystals.dilithium;

import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends org.bouncycastle.pqc.crypto.bike.a {
    public final byte[] c;
    public final byte[] d;

    public c(a aVar, byte[] bArr) {
        super((Object) aVar, false);
        this.c = d.g(0, 32, bArr);
        this.d = d.g(32, bArr.length, bArr);
    }

    public c(a aVar, byte[] bArr, byte[] bArr2) {
        super((Object) aVar, false);
        this.c = d.b(bArr);
        this.d = d.b(bArr2);
    }
}
