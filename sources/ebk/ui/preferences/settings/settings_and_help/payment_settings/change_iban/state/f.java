package ebk.ui.preferences.settings.settings_and_help.payment_settings.change_iban.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import com.adyen.checkout.components.core.internal.data.model.i;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public final String a;
    public final boolean b;
    public final String c;

    public f(String str, String str2, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public static f a(f fVar, String str, boolean z, String str2, int i) {
        if ((i & 1) != 0) {
            str = fVar.a;
        }
        if ((i & 2) != 0) {
            z = fVar.b;
        }
        if ((i & 4) != 0) {
            str2 = fVar.c;
        }
        fVar.getClass();
        str.getClass();
        return new f(str, str2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.a) && this.b == fVar.b && n.d(this.c, fVar.c);
    }

    public final int hashCode() {
        int iE = s.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iE + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b0.d(this.c, ")", i.l("ChangeIbanViewModelState(iban=", this.a, ", isLoading=", this.b, ", validationError="));
    }
}
