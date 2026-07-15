package ebk.ui.book_features.availability_radius.state;

import androidx.appcompat.app.s;
import com.ebay.kleinanzeigen.R;
import ebk.ui.vip.state.t;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final boolean a;
    public final t b;

    public b(boolean z, t tVar, int i) {
        z = (i & 2) != 0 ? false : z;
        tVar = (i & 4) != 0 ? new t(0.0d, 0.0d, 0.0d) : tVar;
        this.a = z;
        this.b = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + s.e(Integer.hashCode(R.string.ka_book_features_ar_toolbar) * 31, 31, this.a);
    }

    public final String toString() {
        return "AvailabilityRadiusViewState(toolbarLabel=2132018085, isUpdateInProgress=" + this.a + ", addressMarker=" + this.b + ")";
    }
}
