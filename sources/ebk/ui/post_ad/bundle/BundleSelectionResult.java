package ebk.ui.post_ad.bundle;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.bundle.BundleDomain;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BundleSelectionResult implements Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class PaymentError extends BundleSelectionResult {
        public static final Parcelable.Creator<PaymentError> CREATOR = new e();
        public final BundleDomain a;
        public final String b;

        public PaymentError(BundleDomain bundleDomain, String str) {
            bundleDomain.getClass();
            str.getClass();
            this.a = bundleDomain;
            this.b = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PaymentError)) {
                return false;
            }
            PaymentError paymentError = (PaymentError) obj;
            return n.d(this.a, paymentError.a) && n.d(this.b, paymentError.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }

        public final String toString() {
            return "PaymentError(bundle=" + this.a + ", errorMessage=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            this.a.writeToParcel(parcel, i);
            parcel.writeString(this.b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Success extends BundleSelectionResult {
        public static final Parcelable.Creator<Success> CREATOR = new f();
        public final BundleDomain a;

        public Success(BundleDomain bundleDomain) {
            bundleDomain.getClass();
            this.a = bundleDomain;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && n.d(this.a, ((Success) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return "Success(bundle=" + this.a + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            this.a.writeToParcel(parcel, i);
        }
    }
}
