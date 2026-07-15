package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class l3 implements m3 {
    public static final k3 Companion = new k3();
    public final String a;

    public /* synthetic */ l3(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l3) {
            return this.a.equals(((l3) obj).a);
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
