package com.braze.models.response;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements d {
    public final com.braze.requests.o a;
    public final int b;
    public final String c;
    public final String d;

    public h(com.braze.requests.o oVar, int i, String str, String str2) {
        oVar.getClass();
        this.a = oVar;
        this.b = i;
        this.c = str;
        this.d = str2;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.n.d(this.a, hVar.a) && this.b == hVar.b && kotlin.jvm.internal.n.d(this.c, hVar.c) && kotlin.jvm.internal.n.d(this.d, hVar.d);
    }

    public final int hashCode() {
        int iC = s.c(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        int i = this.b;
        return b0.d(this.d, "}", androidx.room.coroutines.f.p("{code = ", ", reason = ", this.c, ", message = ", i));
    }
}
