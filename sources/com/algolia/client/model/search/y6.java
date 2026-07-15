package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class y6 implements z6 {
    public static final x6 Companion = new x6();
    public final String a;

    public /* synthetic */ y6(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y6) {
            return this.a.equals(((y6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return androidx.appcompat.app.s.s("StringValue(value=", this.a, ")");
    }
}
