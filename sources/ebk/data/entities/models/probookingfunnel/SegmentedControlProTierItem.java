package ebk.data.entities.models.probookingfunnel;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.contact.v;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class SegmentedControlProTierItem implements Parcelable {
    public static final Parcelable.Creator<SegmentedControlProTierItem> CREATOR = new v(11);
    public final ProTiers a;
    public final int b;

    public SegmentedControlProTierItem(ProTiers proTiers, int i) {
        proTiers.getClass();
        this.a = proTiers;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SegmentedControlProTierItem)) {
            return false;
        }
        SegmentedControlProTierItem segmentedControlProTierItem = (SegmentedControlProTierItem) obj;
        return n.d(this.a, segmentedControlProTierItem.a) && this.b == segmentedControlProTierItem.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SegmentedControlProTierItem(tier=" + this.a + ", title=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.a, i);
        parcel.writeInt(this.b);
    }
}
