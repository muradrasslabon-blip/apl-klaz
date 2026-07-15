package ebk.ui.location2.picker.adapter;

import ebk.data.entities.models.location.EbkLocation;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends g {
    public final EbkLocation a;

    public f(EbkLocation ebkLocation) {
        ebkLocation.getClass();
        this.a = ebkLocation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && n.d(this.a, ((f) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LocationPickerSuggestionsLocationItem(location=" + this.a + ")";
    }
}
