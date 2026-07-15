package com.adyen.checkout.card.internal.ui.view;

import com.adyen.checkout.components.core.Amount;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public final Integer a;
    public final com.adyen.checkout.card.internal.ui.model.m b;
    public final Amount c;
    public final Locale d;
    public final boolean e;

    public r(Integer num, com.adyen.checkout.card.internal.ui.model.m mVar, Amount amount, Locale locale, boolean z) {
        mVar.getClass();
        locale.getClass();
        this.a = num;
        this.b = mVar;
        this.c = amount;
        this.d = locale;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return kotlin.jvm.internal.n.d(this.a, rVar.a) && this.b == rVar.b && kotlin.jvm.internal.n.d(this.c, rVar.c) && kotlin.jvm.internal.n.d(this.d, rVar.d) && this.e == rVar.e;
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (this.b.hashCode() + ((num == null ? 0 : num.hashCode()) * 31)) * 31;
        Amount amount = this.c;
        return Boolean.hashCode(this.e) + ((this.d.hashCode() + ((iHashCode + (amount != null ? amount.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallmentModel(numberOfInstallments=");
        sb.append(this.a);
        sb.append(", option=");
        sb.append(this.b);
        sb.append(", amount=");
        sb.append(this.c);
        sb.append(", shopperLocale=");
        sb.append(this.d);
        sb.append(", showAmount=");
        return androidx.appcompat.app.s.y(sb, this.e, ")");
    }
}
