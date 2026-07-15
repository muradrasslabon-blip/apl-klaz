package com.adyen.checkout.card.internal.ui.model;

import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.core.CardBrand;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public com.adyen.checkout.components.core.internal.ui.model.a i;
    public boolean j;
    public CardBrand k;
    public com.adyen.checkout.card.internal.ui.view.r l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.n.d(this.a, hVar.a) && kotlin.jvm.internal.n.d(this.b, hVar.b) && kotlin.jvm.internal.n.d(this.c, hVar.c) && this.d.equals(hVar.d) && this.e.equals(hVar.e) && this.f.equals(hVar.f) && this.g.equals(hVar.g) && this.h.equals(hVar.h) && this.i.equals(hVar.i) && this.j == hVar.j && kotlin.jvm.internal.n.d(this.k, hVar.k) && kotlin.jvm.internal.n.d(this.l, hVar.l);
    }

    public final int hashCode() {
        int iE = androidx.appcompat.app.s.e((this.i.hashCode() + g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31, 31, this.j);
        CardBrand cardBrand = this.k;
        int iHashCode = (iE + (cardBrand == null ? 0 : cardBrand.a.hashCode())) * 31;
        com.adyen.checkout.card.internal.ui.view.r rVar = this.l;
        return iHashCode + (rVar != null ? rVar.hashCode() : 0);
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.e;
        String str6 = this.f;
        String str7 = this.g;
        String str8 = this.h;
        com.adyen.checkout.components.core.internal.ui.model.a aVar = this.i;
        boolean z = this.j;
        CardBrand cardBrand = this.k;
        com.adyen.checkout.card.internal.ui.view.r rVar = this.l;
        StringBuilder sbW = g1.w("CardInputData(cardNumber=", str, ", expiryDate=", str2, ", securityCode=");
        androidx.compose.material.c.A(sbW, str3, ", holderName=", str4, ", socialSecurityNumber=");
        androidx.compose.material.c.A(sbW, str5, ", kcpBirthDateOrTaxNumber=", str6, ", kcpCardPassword=");
        androidx.compose.material.c.A(sbW, str7, ", postalCode=", str8, ", address=");
        sbW.append(aVar);
        sbW.append(", isStorePaymentMethodSwitchChecked=");
        sbW.append(z);
        sbW.append(", selectedCardBrand=");
        sbW.append(cardBrand);
        sbW.append(", installmentOption=");
        sbW.append(rVar);
        sbW.append(")");
        return sbW.toString();
    }
}
