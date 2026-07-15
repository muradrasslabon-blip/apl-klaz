package com.algolia.client.model.search;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class z {
    public static final y Companion = new y();
    public static final kotlin.h[] c = {kotlin.j.e(kotlin.k.PUBLICATION, new atd.g.g(13)), null};
    public final List a;
    public final String b;

    public /* synthetic */ z(String str, int i, List list) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.n.d(this.a, zVar.a) && kotlin.jvm.internal.n.d(this.b, zVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "BannerImage(urls=" + this.a + ", title=" + this.b + ")";
    }
}
