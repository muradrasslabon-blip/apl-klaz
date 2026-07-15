package ebk.ui.book_features_pay;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.book_features_pay.BookFeaturesPaymentResult;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        parcel.readInt();
        return BookFeaturesPaymentResult.PaymentCancel.a;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new BookFeaturesPaymentResult.PaymentCancel[i];
    }
}
