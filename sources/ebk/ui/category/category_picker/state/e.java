package ebk.ui.category.category_picker.state;

import androidx.camera.camera2.pipe.g1;
import ebk.ui.search2.srp.entities.i0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final boolean a;
    public final ArrayList b;
    public final String c;
    public final i0 d;

    public e(boolean z, ArrayList arrayList, String str, i0 i0Var) {
        this.a = z;
        this.b = arrayList;
        this.c = str;
        this.d = i0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b.equals(eVar.b) && this.c.equals(eVar.c) && this.d.equals(eVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + g1.c(g1.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "CategoryPickerViewState(showLoading=" + this.a + ", categoryItems=" + this.b + ", toolbarTitle=" + this.c + ", backButton=" + this.d + ")";
    }
}
