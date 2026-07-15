package com.adyen.checkout.components.core.internal.ui.model;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.Amount;
import com.adyen.checkout.core.Environment;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements g {
    public final Locale a;
    public final Environment b;
    public final String c;
    public final b d;
    public final Amount e;

    public e(Locale locale, Environment environment, String str, b bVar, Amount amount) {
        environment.getClass();
        str.getClass();
        this.a = locale;
        this.b = environment;
        this.c = str;
        this.d = bVar;
        this.e = amount;
    }

    @Override // com.adyen.checkout.components.core.internal.ui.model.g
    public final Locale a() {
        return this.a;
    }

    @Override // com.adyen.checkout.components.core.internal.ui.model.g
    public final Environment b() {
        return this.b;
    }

    @Override // com.adyen.checkout.components.core.internal.ui.model.g
    public final b c() {
        return this.d;
    }

    @Override // com.adyen.checkout.components.core.internal.ui.model.g
    public final boolean d() {
        return false;
    }

    @Override // com.adyen.checkout.components.core.internal.ui.model.g
    public final String e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a.equals(eVar.a) && kotlin.jvm.internal.n.d(this.b, eVar.b) && kotlin.jvm.internal.n.d(this.c, eVar.c) && this.d.equals(eVar.d) && kotlin.jvm.internal.n.d(this.e, eVar.e);
    }

    @Override // com.adyen.checkout.components.core.internal.ui.model.g
    public final Amount getAmount() {
        return this.e;
    }

    public final int hashCode() {
        int iE = s.e((this.d.hashCode() + g1.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c)) * 31, 31, false);
        Amount amount = this.e;
        return iE + (amount != null ? amount.hashCode() : 0);
    }

    public final String toString() {
        return "CommonComponentParams(shopperLocale=" + this.a + ", environment=" + this.b + ", clientKey=" + this.c + ", analyticsParams=" + this.d + ", isCreatedByDropIn=false, amount=" + this.e + ")";
    }
}
