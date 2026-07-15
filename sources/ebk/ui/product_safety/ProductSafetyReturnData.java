package ebk.ui.product_safety;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.preferences.settings.settings_and_help.about_us.e;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ProductSafetyReturnData implements Parcelable {
    public static final Parcelable.Creator<ProductSafetyReturnData> CREATOR = new e(16);
    public final ProductSafetyPayload a;

    public ProductSafetyReturnData(ProductSafetyPayload productSafetyPayload) {
        this.a = productSafetyPayload;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProductSafetyReturnData) && n.d(this.a, ((ProductSafetyReturnData) obj).a);
    }

    public final int hashCode() {
        ProductSafetyPayload productSafetyPayload = this.a;
        if (productSafetyPayload == null) {
            return 0;
        }
        return productSafetyPayload.hashCode();
    }

    public final String toString() {
        return "ProductSafetyReturnData(returnData=" + this.a + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        ProductSafetyPayload productSafetyPayload = this.a;
        if (productSafetyPayload == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            productSafetyPayload.writeToParcel(parcel, i);
        }
    }
}
