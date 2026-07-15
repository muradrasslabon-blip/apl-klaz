package ebk.ui.payment.accept_seller_offer;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.internal.data.model.i;
import ebk.ui.my_ads.extension_fee.h;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class AcceptSellerOfferBottomSheetResult implements Parcelable {
    public static final Parcelable.Creator<AcceptSellerOfferBottomSheetResult> CREATOR = new h(12);
    public final boolean a;

    public AcceptSellerOfferBottomSheetResult(boolean z) {
        this.a = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AcceptSellerOfferBottomSheetResult) && this.a == ((AcceptSellerOfferBottomSheetResult) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return i.g("AcceptSellerOfferBottomSheetResult(isSuccess=", ")", this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a ? 1 : 0);
    }
}
