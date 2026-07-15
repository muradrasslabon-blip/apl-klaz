package ebk.ui.post_ad.custom_views.date_picker.state;

import androidx.appcompat.app.s;
import androidx.compose.material.c;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public final String a;
    public final int b;
    public final int c;
    public final boolean d;
    public final int e;
    public final int f;

    public a(String str, int i, int i2, int i3, boolean z, int i4) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = i3;
        this.f = i4;
    }

    public static a a(a aVar, int i, int i2, int i3) {
        String str = aVar.a;
        int i4 = aVar.b;
        int i5 = aVar.c;
        boolean z = aVar.d;
        if ((i3 & 16) != 0) {
            i = aVar.e;
        }
        int i6 = i;
        if ((i3 & 32) != 0) {
            i2 = aVar.f;
        }
        aVar.getClass();
        return new a(str, i4, i5, i6, z, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a.equals(aVar.a) && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f) + s.c(this.e, s.e(s.c(this.c, s.c(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sbN = c.n("PostAdDatePickerModelState(title=", this.a, ", minYear=", ", maxYear=", this.b);
        i.x(sbN, this.c, ", showMonth=", this.d, ", selectedYear=");
        return c.j(sbN, this.e, ", selectedMonth=", this.f, ")");
    }
}
