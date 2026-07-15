package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class t3 implements u3 {
    public static final s3 Companion = new s3();
    public final String a;

    public /* synthetic */ t3(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t3) {
            return this.a.equals(((t3) obj).a);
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
