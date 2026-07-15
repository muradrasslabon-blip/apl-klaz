package ebk.data.entities.models.user_profile;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class UserProfileRatings implements Parcelable {
    public final double a;
    public static final y0 Companion = new y0();
    public static final Parcelable.Creator<UserProfileRatings> CREATOR = new w(13);

    public /* synthetic */ UserProfileRatings(int i, double d) {
        if ((i & 1) == 0) {
            this.a = 0.0d;
        } else {
            this.a = d;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserProfileRatings) && Double.compare(this.a, ((UserProfileRatings) obj).a) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.a);
    }

    public final String toString() {
        return "UserProfileRatings(averageRating=" + this.a + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeDouble(this.a);
    }

    public UserProfileRatings(double d) {
        this.a = d;
    }

    public /* synthetic */ UserProfileRatings() {
        this(0.0d);
    }
}
