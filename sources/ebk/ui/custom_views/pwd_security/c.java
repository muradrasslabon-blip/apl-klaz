package ebk.ui.custom_views.pwd_security;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final a f;

    public c(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, a aVar) {
        aVar.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = aVar;
    }

    public final boolean a() {
        return this.a && this.b && this.c && this.d && this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.b == cVar.b && this.c == cVar.c && this.d == cVar.d && this.e == cVar.e && this.f == cVar.f;
    }

    public final int hashCode() {
        return this.f.hashCode() + s.e(s.e(s.e(s.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbM = i.m("PwdSecurityState(hasRequiredLength=", ", hasUppercase=", ", hasLowercase=", this.a, this.b);
        i.C(sbM, this.c, ", hasSpecialCharacter=", this.d, ", hasNumber=");
        sbM.append(this.e);
        sbM.append(", compromisationState=");
        sbM.append(this.f);
        sbM.append(")");
        return sbM.toString();
    }
}
