package ebk.ui.flag.done.state;

import androidx.appcompat.app.s;
import androidx.compose.material.c;
import com.ebay.kleinanzeigen.R;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, int i8) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && this.i == aVar.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + s.c(this.h, s.c(this.g, s.c(this.f, s.c(this.e, s.c(this.d, s.c(this.c, s.c(R.string.ka_flag_ad_done_toolbar_menu_done, s.c(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlagDoneViewState(isMultiStepEnabled=");
        sb.append(this.a);
        sb.append(", toolbarTitleResId=");
        sb.append(this.b);
        sb.append(", toolbarMenuDoneResId=2132018761, section1TitleResId=");
        c.v(sb, this.c, ", section1BodyResId=", this.d, ", section2HeaderResId=");
        c.v(sb, this.e, ", section2TitleResId=", this.f, ", section2TitleLinkResId=");
        c.v(sb, this.g, ", section2BodyResId=", this.h, ", progressContentDescription=");
        return s.n(this.i, ")", sb);
    }
}
