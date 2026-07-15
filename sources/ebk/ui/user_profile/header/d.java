package ebk.ui.user_profile.header;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.user_profile.header.UserProfileHeaderModelState;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new UserProfileHeaderModelState.LoadingStore(parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new UserProfileHeaderModelState.LoadingStore[i];
    }
}
