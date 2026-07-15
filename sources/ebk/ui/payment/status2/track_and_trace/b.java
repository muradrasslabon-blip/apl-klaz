package ebk.ui.payment.status2.track_and_trace;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.coroutines.f;
import ebk.ui.payment.status2.track_and_trace.TrackAndTraceInitData;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        int iF = 0;
        while (iF != i) {
            iF = f.f(TrackAndTraceInitData.EventItem.CREATOR, parcel, arrayList, iF, 1);
        }
        return new TrackAndTraceInitData(string, string2, string3, arrayList);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new TrackAndTraceInitData[i];
    }
}
