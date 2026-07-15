package ebk.ui.plp.screens_v2.state;

import androidx.camera.camera2.pipe.g1;
import java.util.ArrayList;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final String a;
    public final String b;
    public final ArrayList c;

    public b(String str, String str2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.d(this.a, bVar.a) && n.d(this.b, bVar.b) && this.c.equals(bVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("CategoryInfoEntry(id=", this.a, ", title=", this.b, ", subcategories=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
