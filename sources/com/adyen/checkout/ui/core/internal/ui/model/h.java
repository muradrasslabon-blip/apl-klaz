package com.adyen.checkout.ui.core.internal.ui.model;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends l {
    public final com.adyen.checkout.components.core.internal.ui.model.a a;

    public h(com.adyen.checkout.components.core.internal.ui.model.a aVar) {
        this.a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && kotlin.jvm.internal.n.d(this.a, ((h) obj).a);
    }

    public final int hashCode() {
        com.adyen.checkout.components.core.internal.ui.model.a aVar = this.a;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "Form(selectedAddress=" + this.a + ")";
    }
}
