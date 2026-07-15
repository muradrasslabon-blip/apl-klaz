package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class n4 implements o4 {
    public static final m4 Companion = new m4();
    public final String a;

    public /* synthetic */ n4(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n4) {
            return this.a.equals(((n4) obj).a);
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
