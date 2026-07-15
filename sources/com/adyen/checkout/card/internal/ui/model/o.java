package com.adyen.checkout.card.internal.ui.model;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class o extends p {
    public final List a;
    public final boolean b;

    public o(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    @Override // com.adyen.checkout.card.internal.ui.model.p
    public final boolean a() {
        return this.b;
    }

    @Override // com.adyen.checkout.card.internal.ui.model.p
    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.a.equals(oVar.a) && this.b == oVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DefaultInstallmentOptions(values=" + this.a + ", includeRevolving=" + this.b + ")";
    }
}
