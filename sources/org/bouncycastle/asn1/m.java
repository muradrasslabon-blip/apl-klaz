package org.bouncycastle.asn1;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class m {
    public final int a;
    public final byte[] b;

    public m(byte[] bArr) {
        this.a = org.bouncycastle.util.d.i(bArr);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        return Arrays.equals(this.b, ((m) obj).b);
    }

    public final int hashCode() {
        return this.a;
    }
}
