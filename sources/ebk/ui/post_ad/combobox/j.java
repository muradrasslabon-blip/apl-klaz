package ebk.ui.post_ad.combobox;

import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j {
    public final String a;
    public final String b;
    public final String c;

    public j(int i, String str, String str2, String str3) {
        str3 = (i & 16) != 0 ? null : str3;
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return n.d(this.a, jVar.a) && n.d(this.b, jVar.b) && n.d(this.c, jVar.c);
    }

    public final int hashCode() {
        int iC = g1.c(this.a.hashCode() * 31, 29791, this.b);
        String str = this.c;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b0.d(this.c, ")", g1.w("KaComboboxOption(text=", this.a, ", value=", this.b, ", iconLeft=null, iconRight=null, subLine="));
    }
}
