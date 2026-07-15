package ebk.ui.book_features.availability_radius;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AvailabilityRadiusResultData implements Parcelable {
    public static final Parcelable.Creator<AvailabilityRadiusResultData> CREATOR = new ebk.ui.auth.authentication.state.b(12);
    public final double a;

    public AvailabilityRadiusResultData(double d) {
        this.a = d;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AvailabilityRadiusResultData) && Double.compare(this.a, ((AvailabilityRadiusResultData) obj).a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return "AvailabilityRadiusResultData(newRadius=" + this.a + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeDouble(this.a);
    }
}
