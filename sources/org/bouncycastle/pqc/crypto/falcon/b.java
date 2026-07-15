package org.bouncycastle.pqc.crypto.falcon;

import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends org.bouncycastle.pqc.crypto.bike.a {
    public final byte[] c;
    public final byte[] d;
    public final byte[] e;
    public final byte[] f;

    public b(a aVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super((Object) aVar, true);
        this.d = d.b(bArr);
        this.e = d.b(bArr2);
        this.f = d.b(bArr3);
        this.c = d.b(bArr4);
    }
}
