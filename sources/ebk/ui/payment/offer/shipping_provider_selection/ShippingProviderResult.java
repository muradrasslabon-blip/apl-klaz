package ebk.ui.payment.offer.shipping_provider_selection;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class ShippingProviderResult implements Parcelable {
    public static final Parcelable.Creator<ShippingProviderResult> CREATOR = new ebk.ui.payment.offer.d(6);
    public final String a;
    public final String b;

    public ShippingProviderResult(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShippingProviderResult)) {
            return false;
        }
        ShippingProviderResult shippingProviderResult = (ShippingProviderResult) obj;
        return n.d(this.a, shippingProviderResult.a) && n.d(this.b, shippingProviderResult.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("ShippingProviderResult(carrierName=", this.a, ", selectedProviderId=", this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }
}
