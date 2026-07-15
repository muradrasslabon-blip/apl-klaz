package ebk.ui.plp.state;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.plp.state.ProBookingFunnelSteps;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new ProBookingFunnelSteps.ProBookingNewFlow(parcel.readInt() != 0, parcel.readInt() != 0, (ProBookingFunnelSteps) parcel.readParcelable(ProBookingFunnelSteps.ProBookingNewFlow.class.getClassLoader()));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ProBookingFunnelSteps.ProBookingNewFlow[i];
    }
}
