package ebk.ui.book_features;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class BookFeaturesResult$Cancelled extends d implements Parcelable {
    public static final BookFeaturesResult$Cancelled a = new BookFeaturesResult$Cancelled();
    public static final Parcelable.Creator<BookFeaturesResult$Cancelled> CREATOR = new ebk.ui.auth.authentication.state.b(4);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(1);
    }
}
