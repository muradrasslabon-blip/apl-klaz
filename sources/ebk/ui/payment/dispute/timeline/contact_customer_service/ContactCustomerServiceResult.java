package ebk.ui.payment.dispute.timeline.contact_customer_service;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.checkout.components.core.internal.data.model.i;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ContactCustomerServiceResult implements Parcelable {
    public static final Parcelable.Creator<ContactCustomerServiceResult> CREATOR = new ebk.ui.payment.cancel_reasons_bottom_sheet.state.b(15);
    public final boolean a;

    public ContactCustomerServiceResult(boolean z) {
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
        return (obj instanceof ContactCustomerServiceResult) && this.a == ((ContactCustomerServiceResult) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return i.g("ContactCustomerServiceResult(isSuccess=", ")", this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a ? 1 : 0);
    }
}
