package ebk.ui.post_ad.custom_views.date_picker.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.compose.material.c;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final boolean f;
    public final int g;
    public final int h;

    public b(String str, String str2, String str3, int i, int i2, boolean z, int i3, int i4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = i2;
        this.f = z;
        this.g = i3;
        this.h = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a.equals(bVar.a) && this.b.equals(bVar.b) && this.c.equals(bVar.c) && this.d == bVar.d && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g && this.h == bVar.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + s.c(this.g, s.e(s.c(this.e, s.c(this.d, g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31), 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("PostAdDatePickerViewState(title=", this.a, ", backButtonTitle=", this.b, ", doneButtonTitle=");
        c.w(sbW, this.d, this.c, ", minYear=", ", maxYear=");
        i.x(sbW, this.e, ", showMonth=", this.f, ", selectedYear=");
        return c.j(sbW, this.g, ", selectedMonth=", this.h, ")");
    }
}
