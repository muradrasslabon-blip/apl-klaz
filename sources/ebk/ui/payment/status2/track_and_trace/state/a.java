package ebk.ui.payment.status2.track_and_trace.state;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.room.coroutines.f;
import ebk.ui.payment.status2.track_and_trace.state.TrackAndTraceModelState;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {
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
            iF = f.f(TrackAndTraceModelState.EventItem.CREATOR, parcel, arrayList, iF, 1);
        }
        return new TrackAndTraceModelState(string, string2, arrayList, string3);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new TrackAndTraceModelState[i];
    }
}
