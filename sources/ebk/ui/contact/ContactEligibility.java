package ebk.ui.contact;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.common.text_input.d;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ContactEligibility implements Parcelable {
    public static final Parcelable.Creator<ContactEligibility> CREATOR = new d(2);
    public final boolean a;
    public final boolean b;

    public ContactEligibility(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContactEligibility)) {
            return false;
        }
        ContactEligibility contactEligibility = (ContactEligibility) obj;
        return this.a == contactEligibility.a && this.b == contactEligibility.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ContactEligibility(isCallAvailable=" + this.a + ", isMessageAvailable=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a ? 1 : 0);
        parcel.writeInt(this.b ? 1 : 0);
    }
}
