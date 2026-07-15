package ebk.ui.payment.offer.make_offer_success;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MakeOfferSuccessDialogResult implements Parcelable {
    public static final Parcelable.Creator<MakeOfferSuccessDialogResult> CREATOR = new ebk.ui.payment.offer.d(4);
    public final boolean a;

    public MakeOfferSuccessDialogResult(boolean z) {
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
        return (obj instanceof MakeOfferSuccessDialogResult) && this.a == ((MakeOfferSuccessDialogResult) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return i.g("MakeOfferSuccessDialogResult(redirectedToChat=", ")", this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a ? 1 : 0);
    }
}
