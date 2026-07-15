package org.bouncycastle.jcajce.spec;

import java.security.spec.KeySpec;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements KeySpec {
    public final byte[] a;
    public final byte[] b;
    public final a c;
    public final boolean d;

    public b(a aVar, byte[] bArr) {
        if (bArr.length != 64) {
            com.google.gson.internal.b.n("incorrect length for seed");
            throw null;
        }
        this.d = true;
        this.c = aVar;
        this.a = d.b(bArr);
        this.b = null;
    }

    public b(a aVar, byte[] bArr, byte[] bArr2) {
        this.d = false;
        this.c = aVar;
        this.a = d.b(bArr);
        this.b = d.b(bArr2);
    }
}
