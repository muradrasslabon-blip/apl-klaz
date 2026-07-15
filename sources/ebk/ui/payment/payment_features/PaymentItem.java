package ebk.ui.payment.payment_features;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import java.util.Map;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PaymentItem implements Parcelable {
    public static final Parcelable.Creator<PaymentItem> CREATOR = new ebk.ui.payment.offer.d(10);
    public final String a;
    public final String b;
    public final Map c;

    public PaymentItem(String str, String str2, Map map) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = map;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentItem)) {
            return false;
        }
        PaymentItem paymentItem = (PaymentItem) obj;
        return n.d(this.a, paymentItem.a) && n.d(this.b, paymentItem.b) && n.d(this.c, paymentItem.c);
    }

    public final int hashCode() {
        int iC = g1.c(this.a.hashCode() * 31, 31, this.b);
        Map map = this.c;
        return iC + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = g1.w("PaymentItem(adId=", this.a, ", articleId=", this.b, ", attributes=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        Map map = this.c;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeString((String) entry.getValue());
        }
    }
}
