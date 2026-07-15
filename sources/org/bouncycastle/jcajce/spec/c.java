package org.bouncycastle.jcajce.spec;

import java.security.spec.KeySpec;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements KeySpec {
    public final a a;
    public final byte[] b;

    public c(a aVar, byte[] bArr) {
        this.a = aVar;
        this.b = d.b(bArr);
    }
}
