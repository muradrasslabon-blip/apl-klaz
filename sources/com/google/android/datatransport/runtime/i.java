package com.google.android.datatransport.runtime;

import android.util.Base64;
import androidx.camera.camera2.adapter.b0;
import com.braze.models.r;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public final String a;
    public final byte[] b;
    public final com.google.android.datatransport.d c;

    public i(String str, byte[] bArr, com.google.android.datatransport.d dVar) {
        this.a = str;
        this.b = bArr;
        this.c = dVar;
    }

    public static io.ktor.client.plugins.api.c a() {
        io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c();
        com.google.android.datatransport.d dVar = com.google.android.datatransport.d.DEFAULT;
        if (dVar != null) {
            cVar.c = dVar;
            return cVar;
        }
        r.c("Null priority");
        return null;
    }

    public final i b(com.google.android.datatransport.d dVar) {
        io.ktor.client.plugins.api.c cVarA = a();
        cVarA.L(this.a);
        if (dVar == null) {
            r.c("Null priority");
            return null;
        }
        cVarA.c = dVar;
        cVarA.b = this.b;
        return cVarA.n();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.a.equals(iVar.a) && Arrays.equals(this.b, iVar.b) && this.c.equals(iVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return b0.d(strEncodeToString, ")", sb);
    }
}
