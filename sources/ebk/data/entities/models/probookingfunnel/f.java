package ebk.data.entities.models.probookingfunnel;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.probookingfunnel.ProTiers;
import ebk.data.entities.models.user_profile.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new ProTiers.PREMIUM(parcel.readString(), i.valueOf(parcel.readString()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ProTiers.PREMIUM[i];
    }
}
