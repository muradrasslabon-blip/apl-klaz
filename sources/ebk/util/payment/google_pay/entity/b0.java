package ebk.util.payment.google_pay.entity;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.util.payment.google_pay.entity.PaymentDataResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new PaymentDataResponse(parcel.readInt(), parcel.readInt(), PaymentDataResponse.PaymentMethodData.CREATOR.createFromParcel(parcel));
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new PaymentDataResponse[i];
    }
}
