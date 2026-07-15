package ebk.ui.product_safety;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import com.adyen.checkout.components.core.internal.data.model.i;
import ebk.data.entities.models.product_safety.SafetyWarning;
import ebk.ui.preferences.settings.settings_and_help.about_us.e;
import ebk.ui.product_safety.state.AttachmentInfo;
import ebk.ui.product_safety.state.ManufacturerInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class ProductSafetyPayload implements Parcelable {
    public static final Parcelable.Creator<ProductSafetyPayload> CREATOR = new e(15);
    public final String a;
    public final ManufacturerInfo b;
    public final List c;
    public final List d;

    public ProductSafetyPayload(String str, ManufacturerInfo manufacturerInfo, List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = manufacturerInfo;
        this.c = list;
        this.d = list2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductSafetyPayload)) {
            return false;
        }
        ProductSafetyPayload productSafetyPayload = (ProductSafetyPayload) obj;
        return n.d(this.a, productSafetyPayload.a) && n.d(this.b, productSafetyPayload.b) && n.d(this.c, productSafetyPayload.c) && n.d(this.d, productSafetyPayload.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ManufacturerInfo manufacturerInfo = this.b;
        return this.d.hashCode() + s.d((iHashCode + (manufacturerInfo != null ? manufacturerInfo.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        return "ProductSafetyPayload(productNumber=" + this.a + ", manufacturer=" + this.b + ", warnings=" + this.c + ", attachments=" + this.d + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        ManufacturerInfo manufacturerInfo = this.b;
        if (manufacturerInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            manufacturerInfo.writeToParcel(parcel, i);
        }
        Iterator itP = i.p(this.c, parcel);
        while (itP.hasNext()) {
            ((SafetyWarning) itP.next()).writeToParcel(parcel, i);
        }
        Iterator itP2 = i.p(this.d, parcel);
        while (itP2.hasNext()) {
            ((AttachmentInfo) itP2.next()).writeToParcel(parcel, i);
        }
    }
}
