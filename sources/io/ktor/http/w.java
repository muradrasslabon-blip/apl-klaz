package io.ktor.http;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w {
    public static final w b;
    public static final w c;
    public static final w d;
    public static final w e;
    public static final w f;
    public static final w g;
    public static final w h;
    public static final w i;
    public static final List j;
    public final String a;

    static {
        w wVar = new w("GET");
        b = wVar;
        w wVar2 = new w("POST");
        c = wVar2;
        w wVar3 = new w("PUT");
        d = wVar3;
        w wVar4 = new w("PATCH");
        e = wVar4;
        w wVar5 = new w("DELETE");
        f = wVar5;
        w wVar6 = new w("HEAD");
        g = wVar6;
        w wVar7 = new w("OPTIONS");
        h = wVar7;
        i = new w("TRACE");
        j = kotlin.collections.w.h(wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7);
    }

    public w(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && this.a.equals(((w) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
