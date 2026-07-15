package ebk.data.remote;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class PaymentValidationError implements Parcelable {
    public final String a;
    public final String b;
    public static final q Companion = new q();
    public static final Parcelable.Creator<PaymentValidationError> CREATOR = new r();

    public /* synthetic */ PaymentValidationError(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentValidationError)) {
            return false;
        }
        PaymentValidationError paymentValidationError = (PaymentValidationError) obj;
        return kotlin.jvm.internal.n.d(this.a, paymentValidationError.a) && kotlin.jvm.internal.n.d(this.b, paymentValidationError.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.compose.material.c.i("PaymentValidationError(fieldName=", this.a, ", localizedMessage=", this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

    public PaymentValidationError(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }
}
