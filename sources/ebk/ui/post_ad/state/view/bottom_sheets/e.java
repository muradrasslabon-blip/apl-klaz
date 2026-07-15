package ebk.ui.post_ad.state.view.bottom_sheets;

import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final f d;

    public e(String str, boolean z, f fVar, int i) {
        boolean z2 = (i & 4) == 0;
        z = (i & 8) != 0 ? true : z;
        fVar.getClass();
        this.a = str;
        this.b = z2;
        this.c = z;
        this.d = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a.equals(eVar.a) && this.b == eVar.b && this.c == eVar.c && this.d == eVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + s.e(s.e(this.a.hashCode() * 961, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbL = com.adyen.checkout.components.core.internal.data.model.i.l("Entry(label=", this.a, ", icon=null, warning=", this.b, ", enabled=");
        sbL.append(this.c);
        sbL.append(", action=");
        sbL.append(this.d);
        sbL.append(")");
        return sbL.toString();
    }
}
