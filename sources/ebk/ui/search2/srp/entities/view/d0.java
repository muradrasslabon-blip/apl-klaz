package ebk.ui.search2.srp.entities.view;

import ebk.data.entities.models.location.SelectedLocation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends j0 {
    public final SelectedLocation a;

    public d0(SelectedLocation selectedLocation) {
        selectedLocation.getClass();
        this.a = selectedLocation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && kotlin.jvm.internal.n.d(this.a, ((d0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Location(selectedLocation=" + this.a + ")";
    }
}
