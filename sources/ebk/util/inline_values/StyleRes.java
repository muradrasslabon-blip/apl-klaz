package ebk.util.inline_values;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import ebk.util.deeplink.path_data_object.a;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class StyleRes implements Parcelable {
    public static final Parcelable.Creator<StyleRes> CREATOR = new a(4);
    public final int a;

    public /* synthetic */ StyleRes(int i) {
        this.a = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof StyleRes) {
            return this.a == ((StyleRes) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return s.m(this.a, "StyleRes(resId=", ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a);
    }
}
