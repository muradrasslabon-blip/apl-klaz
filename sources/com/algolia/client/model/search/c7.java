package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class c7 implements e7 {
    public static final b7 Companion = new b7();
    public final boolean a;

    public /* synthetic */ c7(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c7) {
            return this.a == ((c7) obj).a;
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
