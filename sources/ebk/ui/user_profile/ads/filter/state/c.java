package ebk.ui.user_profile.ads.filter.state;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.user_profile.ads.filter.state.UserAdsFilterViewItem;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        String string = parcel.readString();
        String string2 = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        int iG = 0;
        while (iG != i) {
            iG = androidx.room.coroutines.f.g(UserAdsFilterViewItem.CategoryFilter.class, parcel, arrayList, iG, 1);
        }
        return new UserAdsFilterViewItem.CategoryFilter(string, string2, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new UserAdsFilterViewItem.CategoryFilter[i];
    }
}
