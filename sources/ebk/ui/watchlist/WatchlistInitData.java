package ebk.ui.watchlist;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.core.navigator.ActivityInitData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class WatchlistInitData implements ActivityInitData<WatchlistActivity>, Parcelable {
    public static final Parcelable.Creator<WatchlistInitData> CREATOR = new ebk.ui.select_account_type.c(25);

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
