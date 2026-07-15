package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class o0 implements p0 {
    public static final n0 Companion = new n0();
    public final int a;

    public /* synthetic */ o0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o0) {
            return this.a == ((o0) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return androidx.appcompat.app.s.m(this.a, "IntValue(value=", ")");
    }
}
