package com.adyen.checkout.components.core.internal.ui.model;

import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public final Environment a;
    public final String b;
    public final Boolean c;
    public final j d;
    public final Boolean e;
    public final Amount f;
    public final String g;
    public final Locale h;

    public l(Environment environment, String str, Boolean bool, j jVar, Boolean bool2, Amount amount, String str2, Locale locale) {
        environment.getClass();
        str.getClass();
        this.a = environment;
        this.b = str;
        this.c = bool;
        this.d = jVar;
        this.e = bool2;
        this.f = amount;
        this.g = str2;
        this.h = locale;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.n.d(this.a, lVar.a) && kotlin.jvm.internal.n.d(this.b, lVar.b) && kotlin.jvm.internal.n.d(this.c, lVar.c) && this.d.equals(lVar.d) && kotlin.jvm.internal.n.d(this.e, lVar.e) && kotlin.jvm.internal.n.d(this.f, lVar.f) && kotlin.jvm.internal.n.d(this.g, lVar.g) && kotlin.jvm.internal.n.d(this.h, lVar.h);
    }

    public final int hashCode() {
        int iC = g1.c(this.a.hashCode() * 31, 31, this.b);
        Boolean bool = this.c;
        int iHashCode = (this.d.hashCode() + ((iC + (bool == null ? 0 : bool.hashCode())) * 31)) * 31;
        Boolean bool2 = this.e;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Amount amount = this.f;
        int iHashCode3 = (iHashCode2 + (amount == null ? 0 : amount.hashCode())) * 31;
        String str = this.g;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Locale locale = this.h;
        return iHashCode4 + (locale != null ? locale.hashCode() : 0);
    }

    public final String toString() {
        return "SessionParams(environment=" + this.a + ", clientKey=" + this.b + ", enableStoreDetails=" + this.c + ", installmentConfiguration=" + this.d + ", showRemovePaymentMethodButton=" + this.e + ", amount=" + this.f + ", returnUrl=" + this.g + ", shopperLocale=" + this.h + ")";
    }
}
