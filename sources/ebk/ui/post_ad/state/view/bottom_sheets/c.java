package ebk.ui.post_ad.state.view.bottom_sheets;

import androidx.camera.camera2.pipe.g1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements j {
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;

    public c(String str, String str2, String str3, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a.equals(cVar.a) && this.b.equals(cVar.b) && this.c.equals(cVar.c) && this.d.equals(cVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("ClickableOptionsPicker(title=", this.a, ", backButtonTitle=", this.b, ", doneButtonTitle=");
        sbW.append(this.c);
        sbW.append(", groups=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
