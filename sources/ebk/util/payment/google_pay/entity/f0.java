package ebk.util.payment.google_pay.entity;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.util.payment.google_pay.entity.PaymentDataResponse;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new PaymentDataResponse.PaymentMethodData.AssuranceDetails(parcel.readInt() != 0, parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new PaymentDataResponse.PaymentMethodData.AssuranceDetails[i];
    }
}
