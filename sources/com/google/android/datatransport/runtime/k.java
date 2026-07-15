package com.google.android.datatransport.runtime;

import com.braze.models.r;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final com.google.android.datatransport.c a;
    public final byte[] b;

    public k(com.google.android.datatransport.c cVar, byte[] bArr) {
        if (cVar == null) {
            r.c("encoding is null");
            throw null;
        }
        if (bArr == null) {
            r.c("bytes is null");
            throw null;
        }
        this.a = cVar;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.a.equals(kVar.a)) {
            return Arrays.equals(this.b, kVar.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
