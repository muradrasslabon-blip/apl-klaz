package io.ktor.utils.io;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p0 {
    public static final List b = kotlin.collections.w.h(new p0(1), new p0(2), new p0(4));
    public final int a;

    public /* synthetic */ p0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p0) {
            return this.a == ((p0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        int i = this.a;
        if (i == 1) {
            return "CR";
        }
        if (i == 2) {
            return "LF";
        }
        if (i == 4) {
            return "CRLF";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : b) {
            if ((((p0) obj).a | i) == i) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }
}
