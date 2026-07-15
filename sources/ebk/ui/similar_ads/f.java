package ebk.ui.similar_ads;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.similar_ads.SimilarAdsInitData;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        String string = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        int iG = 0;
        while (iG != i) {
            iG = androidx.room.coroutines.f.g(SimilarAdsInitData.Activity.class, parcel, arrayList, iG, 1);
        }
        return new SimilarAdsInitData.Activity(string, arrayList, (SimilarAdsStartSource) parcel.readParcelable(SimilarAdsInitData.Activity.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new SimilarAdsInitData.Activity[i];
    }
}
