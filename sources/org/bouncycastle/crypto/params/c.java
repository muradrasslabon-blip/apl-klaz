package org.bouncycastle.crypto.params;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final byte[] a;
    public final int b;

    public c(byte[] bArr, int i) {
        this.a = org.bouncycastle.util.d.b(bArr);
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (cVar.b != this.b) {
            return false;
        }
        return Arrays.equals(this.a, cVar.a);
    }

    public final int hashCode() {
        return this.b ^ org.bouncycastle.util.d.i(this.a);
    }
}
