package ebk.ui.location2.picker.vm;

import ebk.data.entities.models.location.SelectedLocation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends f {
    public final SelectedLocation a;

    public d(SelectedLocation selectedLocation) {
        selectedLocation.getClass();
        this.a = selectedLocation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && kotlin.jvm.internal.n.d(this.a, ((d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SelectedLocationChangedEvent(selectedLocation=" + this.a + ")";
    }
}
