package ebk.ui.product_safety.search_manufacturer;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.preferences.settings.settings_and_help.about_us.e;
import ebk.ui.product_safety.state.ManufacturerInfo;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class SearchManufacturerReturnData implements Parcelable {
    public static final Parcelable.Creator<SearchManufacturerReturnData> CREATOR = new e(18);
    public final ManufacturerInfo a;

    public SearchManufacturerReturnData(ManufacturerInfo manufacturerInfo) {
        manufacturerInfo.getClass();
        this.a = manufacturerInfo;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchManufacturerReturnData) && n.d(this.a, ((SearchManufacturerReturnData) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SearchManufacturerReturnData(manufacturer=" + this.a + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.a.writeToParcel(parcel, i);
    }
}
