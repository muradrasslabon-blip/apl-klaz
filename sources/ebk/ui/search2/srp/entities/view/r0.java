package ebk.ui.search2.srp.entities.view;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends s0 {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;

    public r0(String str, String str2, String str3, boolean z) {
        androidx.room.coroutines.f.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return kotlin.jvm.internal.n.d(this.a, r0Var.a) && kotlin.jvm.internal.n.d(this.b, r0Var.b) && kotlin.jvm.internal.n.d(this.c, r0Var.c) && this.d == r0Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return de.kleinanzeigen.imagepicker.editor.composables.i.r(this.c, ", showAsSelected=", ")", g1.w("SelectableItem(field=", this.a, ", value=", this.b, ", title="), this.d);
    }
}
