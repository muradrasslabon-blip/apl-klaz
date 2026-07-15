package com.adyen.checkout.card.internal.ui.model;

import com.adyen.checkout.core.CardBrand;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends p {
    public final List a;
    public final boolean b;
    public final CardBrand c;

    public n(List list, boolean z, CardBrand cardBrand) {
        cardBrand.getClass();
        this.a = list;
        this.b = z;
        this.c = cardBrand;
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
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.a.equals(nVar.a) && this.b == nVar.b && kotlin.jvm.internal.n.d(this.c, nVar.c);
    }

    public final int hashCode() {
        return this.c.a.hashCode() + androidx.appcompat.app.s.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "CardBasedInstallmentOptions(values=" + this.a + ", includeRevolving=" + this.b + ", cardBrand=" + this.c + ")";
    }
}
