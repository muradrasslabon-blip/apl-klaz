package ebk.ui.payment.intro.entities;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.compose.material.c;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final boolean h;

    public a(int i, int i2, int i3, int i4, String str, int i5, int i6) {
        i5 = (i6 & 16) != 0 ? 0 : i5;
        str = (i6 & 32) != 0 ? "" : str;
        String str2 = (i6 & 64) == 0 ? "PAYMENT_INTRO_LINK_TYPE_STATUS" : "";
        boolean z = (i6 & UserVerificationMethods.USER_VERIFY_PATTERN) == 0;
        str.getClass();
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = str;
        this.g = str2;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f.equals(aVar.f) && this.g.equals(aVar.g) && this.h == aVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + g1.c(g1.c(s.c(this.e, s.c(this.d, s.c(this.c, s.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbU = g1.u("PaymentIntroSlide(pictureResId=", this.a, ", headlineResId=", this.b, ", buttonTextResId=");
        c.v(sbU, this.c, ", textResId=", this.d, ", textFormatArgResId=");
        i.w(sbU, this.e, ", linkUrl=", this.f, ", linkType=");
        return de.kleinanzeigen.imagepicker.editor.composables.i.r(this.g, ", displayPaymentLogos=", ")", sbU, this.h);
    }
}
