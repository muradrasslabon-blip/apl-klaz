package ebk.data.entities.models.probookingfunnel;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.contact.v;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class BottomSheetEntry implements Parcelable {
    public static final Parcelable.Creator<BottomSheetEntry> CREATOR = new v(10);
    public final String a;
    public final boolean b;

    public BottomSheetEntry(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomSheetEntry)) {
            return false;
        }
        BottomSheetEntry bottomSheetEntry = (BottomSheetEntry) obj;
        return n.d(this.a, bottomSheetEntry.a) && this.b == bottomSheetEntry.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.room.coroutines.f.n("BottomSheetEntry(text=", this.a, ", enabled=", this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeInt(this.b ? 1 : 0);
    }
}
