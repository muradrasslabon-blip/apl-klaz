package ebk.ui.plp.state;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.probookingfunnel.BottomSheetEntry;
import ebk.ui.plp.state.ProBookingBottomSheetState;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        int iF = 0;
        while (iF != i) {
            iF = androidx.room.coroutines.f.f(BottomSheetEntry.CREATOR, parcel, arrayList, iF, 1);
        }
        return new ProBookingBottomSheetState(arrayList, parcel.readInt(), parcel.readString(), ProBookingBottomSheetState.a.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ProBookingBottomSheetState[i];
    }
}
