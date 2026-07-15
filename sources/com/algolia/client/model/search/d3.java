package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d3 implements e3 {
    public static final c3 Companion = new c3();
    public final String a;

    public /* synthetic */ d3(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d3) {
            return this.a.equals(((d3) obj).a);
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
