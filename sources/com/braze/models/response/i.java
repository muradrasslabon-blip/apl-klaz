package com.braze.models.response;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements d {
    public final com.braze.requests.o a;
    public final int b;
    public final String c;

    public i(com.braze.requests.o oVar, int i, String str) {
        oVar.getClass();
        this.a = oVar;
        this.b = i;
        this.c = str;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.n.d(this.a, iVar.a) && this.b == iVar.b && kotlin.jvm.internal.n.d(this.c, iVar.c);
    }

    public final int hashCode() {
        int iC = s.c(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "{code = " + this.b + ", reason = " + this.c + "}";
    }
}
