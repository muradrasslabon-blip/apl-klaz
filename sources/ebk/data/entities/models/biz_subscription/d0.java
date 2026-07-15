package ebk.data.entities.models.biz_subscription;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d0 {
    public static final c0 Companion = new c0();
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public /* synthetic */ d0(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        if ((i & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z3;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z4;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.a == d0Var.a && this.b == d0Var.b && this.c == d0Var.c && this.d == d0Var.d && this.e == d0Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbM = com.adyen.checkout.components.core.internal.data.model.i.m("EligibilityResponse(isCatPro=", ", canBookFreeTrial=", ", canBookPro=", this.a, this.b);
        com.adyen.checkout.components.core.internal.data.model.i.C(sbM, this.c, ", canUpgradeToPro=", this.d, ", canBookMbo=");
        return androidx.appcompat.app.s.y(sbM, this.e, ")");
    }

    public d0() {
        this.a = false;
        this.b = false;
        this.c = false;
        this.d = false;
        this.e = false;
    }
}
