package ebk.util.payment.google_pay.entity.main;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import androidx.room.coroutines.f;
import com.adyen.checkout.components.core.internal.data.model.i;
import ebk.util.payment.google_pay.entity.BillingAddressParameters;
import ebk.util.payment.google_pay.entity.MerchantInfo;
import ebk.util.payment.google_pay.entity.ShippingAddressParameters;
import ebk.util.payment.google_pay.entity.TransactionInfo;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class GooglePaymentRequest implements Parcelable {
    public static final Parcelable.Creator<GooglePaymentRequest> CREATOR = new ebk.util.deeplink.path_data_object.a(11);
    public final TransactionInfo a;
    public final MerchantInfo b;
    public final BillingAddressParameters c;
    public final ShippingAddressParameters d;
    public final Boolean e;
    public final boolean f;
    public final Boolean g;
    public final Boolean h;
    public final Boolean i;

    public GooglePaymentRequest(TransactionInfo transactionInfo, MerchantInfo merchantInfo, BillingAddressParameters billingAddressParameters, ShippingAddressParameters shippingAddressParameters, Boolean bool, boolean z, Boolean bool2, Boolean bool3, Boolean bool4) {
        transactionInfo.getClass();
        merchantInfo.getClass();
        this.a = transactionInfo;
        this.b = merchantInfo;
        this.c = billingAddressParameters;
        this.d = shippingAddressParameters;
        this.e = bool;
        this.f = z;
        this.g = bool2;
        this.h = bool3;
        this.i = bool4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GooglePaymentRequest)) {
            return false;
        }
        GooglePaymentRequest googlePaymentRequest = (GooglePaymentRequest) obj;
        return n.d(this.a, googlePaymentRequest.a) && n.d(this.b, googlePaymentRequest.b) && n.d(this.c, googlePaymentRequest.c) && n.d(this.d, googlePaymentRequest.d) && n.d(this.e, googlePaymentRequest.e) && this.f == googlePaymentRequest.f && n.d(this.g, googlePaymentRequest.g) && n.d(this.h, googlePaymentRequest.h) && n.d(this.i, googlePaymentRequest.i);
    }

    public final int hashCode() {
        int iC = g1.c(this.a.hashCode() * 31, 31, this.b.a);
        BillingAddressParameters billingAddressParameters = this.c;
        int iHashCode = (iC + (billingAddressParameters == null ? 0 : billingAddressParameters.hashCode())) * 31;
        ShippingAddressParameters shippingAddressParameters = this.d;
        int iHashCode2 = (iHashCode + (shippingAddressParameters == null ? 0 : shippingAddressParameters.hashCode())) * 31;
        Boolean bool = this.e;
        int iE = s.e((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31, 31, this.f);
        Boolean bool2 = this.g;
        int iHashCode3 = (iE + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.h;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.i;
        return iHashCode4 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GooglePaymentRequest(transactionInfo=");
        sb.append(this.a);
        sb.append(", merchantInfo=");
        sb.append(this.b);
        sb.append(", billingAddressParameters=");
        sb.append(this.c);
        sb.append(", shippingAddressParameters=");
        sb.append(this.d);
        sb.append(", isEmailRequired=");
        sb.append(this.e);
        sb.append(", allowCreditCards=");
        sb.append(this.f);
        sb.append(", allowPrepaidCards=");
        i.y(sb, this.g, ", assuranceDetailsRequired=", this.h, ", existingPaymentMethodRequired=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.a.writeToParcel(parcel, i);
        MerchantInfo merchantInfo = this.b;
        merchantInfo.getClass();
        parcel.writeString(merchantInfo.a);
        BillingAddressParameters billingAddressParameters = this.c;
        if (billingAddressParameters == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            billingAddressParameters.writeToParcel(parcel, i);
        }
        ShippingAddressParameters shippingAddressParameters = this.d;
        if (shippingAddressParameters == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            shippingAddressParameters.writeToParcel(parcel, i);
        }
        Boolean bool = this.e;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            f.t(parcel, 1, bool);
        }
        parcel.writeInt(this.f ? 1 : 0);
        Boolean bool2 = this.g;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            f.t(parcel, 1, bool2);
        }
        Boolean bool3 = this.h;
        if (bool3 == null) {
            parcel.writeInt(0);
        } else {
            f.t(parcel, 1, bool3);
        }
        Boolean bool4 = this.i;
        if (bool4 == null) {
            parcel.writeInt(0);
        } else {
            f.t(parcel, 1, bool4);
        }
    }
}
