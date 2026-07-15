package ebk.ui.payment.seller_offer;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.payment.seller_offer.SellerOfferStartPoint;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new SellerOfferStartPoint.OfferFlowSellerInfo(ebk.core.tracking.meridian.constants.f.valueOf(parcel.readString()), parcel.readInt() != 0);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new SellerOfferStartPoint.OfferFlowSellerInfo[i];
    }
}
