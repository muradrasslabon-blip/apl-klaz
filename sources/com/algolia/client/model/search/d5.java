package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d5 implements i5 {
    public static final c5 Companion = new c5();
    public final boolean a;

    public /* synthetic */ d5(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d5) {
            return this.a == ((d5) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return com.adyen.checkout.components.core.internal.data.model.i.g("BooleanValue(value=", ")", this.a);
    }
}
