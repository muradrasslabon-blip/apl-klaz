package ebk.ui.pnp.re_package.state;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    public final ArrayList a;
    public final boolean b;
    public final String c;

    public d(ArrayList arrayList, boolean z, String str) {
        this.a = arrayList;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a.equals(dVar.a) && this.b == dVar.b && this.c.equals(dVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("REPackageGroup(bundledPackages=");
        sb.append(this.a);
        sb.append(", isBookingButtonEnabled=");
        sb.append(this.b);
        sb.append(", bookingButtonLabel=");
        return b0.d(this.c, ")", sb);
    }
}
