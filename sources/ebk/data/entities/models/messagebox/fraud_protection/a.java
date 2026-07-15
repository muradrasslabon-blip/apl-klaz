package ebk.data.entities.models.messagebox.fraud_protection;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a d = new a(false, false, false);
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public a(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + s.e(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return s.y(com.adyen.checkout.components.core.internal.data.model.i.m("FraudProtectionFlags(warnPhoneNumber=", ", warnEmail=", ", warnBankDetails=", this.a, this.b), this.c, ")");
    }
}
