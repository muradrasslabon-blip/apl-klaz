package com.uid2.network;

import androidx.appcompat.app.s;
import java.util.Map;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final d a;
    public final Map b;
    public final String c;

    public c(d dVar, Map map, String str) {
        dVar.getClass();
        this.a = dVar;
        this.b = map;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b.equals(cVar.b) && n.d(this.c, cVar.c);
    }

    public final int hashCode() {
        int iF = s.f(this.a.hashCode() * 31, this.b, 31);
        String str = this.c;
        return iF + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkRequest(type=");
        sb.append(this.a);
        sb.append(", headers=");
        sb.append(this.b);
        sb.append(", data=");
        return s.v(sb, this.c, ')');
    }
}
