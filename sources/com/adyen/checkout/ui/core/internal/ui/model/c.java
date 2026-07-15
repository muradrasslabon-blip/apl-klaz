package com.adyen.checkout.ui.core.internal.ui.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {
    public final com.adyen.checkout.components.core.internal.ui.model.a a;

    public c(com.adyen.checkout.components.core.internal.ui.model.a aVar) {
        this.a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.a.equals(((c) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Initialize(address=" + this.a + ")";
    }
}
