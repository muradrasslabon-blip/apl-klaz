package ebk.ui.payment.status2.track_and_trace.state;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.payment.status2.track_and_trace.state.TrackAndTraceModelState;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new TrackAndTraceModelState.EventItem(parcel.readString(), parcel.readString(), (Date) parcel.readSerializable());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new TrackAndTraceModelState.EventItem[i];
    }
}
