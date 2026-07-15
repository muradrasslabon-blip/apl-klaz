package ebk.ui.bundle_stripe_payment;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BundleStripePaymentResult implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PaymentCancel extends BundleStripePaymentResult {
        public static final PaymentCancel a = new PaymentCancel();
        public static final Parcelable.Creator<PaymentCancel> CREATOR = new c();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PaymentCancel);
        }

        public final int hashCode() {
            return 2118292271;
        }

        public final String toString() {
            return "PaymentCancel";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PaymentFailure extends BundleStripePaymentResult {
        public static final Parcelable.Creator<PaymentFailure> CREATOR = new d();
        public final String a;

        public PaymentFailure(String str) {
            str.getClass();
            this.a = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PaymentFailure) && n.d(this.a, ((PaymentFailure) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return s.s("PaymentFailure(errorMessage=", this.a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PaymentSuccess extends BundleStripePaymentResult {
        public static final PaymentSuccess a = new PaymentSuccess();
        public static final Parcelable.Creator<PaymentSuccess> CREATOR = new e();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PaymentSuccess);
        }

        public final int hashCode() {
            return -1174834706;
        }

        public final String toString() {
            return "PaymentSuccess";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }
}
