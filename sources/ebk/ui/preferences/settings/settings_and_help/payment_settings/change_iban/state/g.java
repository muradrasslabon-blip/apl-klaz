package ebk.ui.preferences.settings.settings_and_help.payment_settings.change_iban.state;

import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final String d;

    public g(boolean z, boolean z2, String str, String str2) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.a.equals(gVar.a) && this.b == gVar.b && this.c == gVar.c && n.d(this.d, gVar.d);
    }

    public final int hashCode() {
        int iE = s.e(s.e(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbL = i.l("ChangeIbanViewState(iban=", this.a, ", isLoading=", this.b, ", canSave=");
        sbL.append(this.c);
        sbL.append(", validationErrorMessage=");
        sbL.append(this.d);
        sbL.append(")");
        return sbL.toString();
    }
}
