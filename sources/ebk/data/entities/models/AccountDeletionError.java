package ebk.data.entities.models;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class AccountDeletionError implements Parcelable {
    public final q0 a;
    public final Dac7ErrorMessage b;
    public static final b Companion = new b();
    public static final Parcelable.Creator<AccountDeletionError> CREATOR = new de.kleinanzeigen.imagepicker.capture.vm.a(13);
    public static final kotlin.h[] c = {kotlin.j.e(kotlin.k.PUBLICATION, new ebk.core.service_locator.j(9)), null};

    public /* synthetic */ AccountDeletionError(int i, q0 q0Var, Dac7ErrorMessage dac7ErrorMessage) {
        this.a = (i & 1) == 0 ? q0.UNKNOWN : q0Var;
        if ((i & 2) == 0) {
            this.b = new Dac7ErrorMessage();
        } else {
            this.b = dac7ErrorMessage;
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
        if (!(obj instanceof AccountDeletionError)) {
            return false;
        }
        AccountDeletionError accountDeletionError = (AccountDeletionError) obj;
        return this.a == accountDeletionError.a && kotlin.jvm.internal.n.d(this.b, accountDeletionError.b);
    }

    public final int hashCode() {
        q0 q0Var = this.a;
        int iHashCode = (q0Var == null ? 0 : q0Var.hashCode()) * 31;
        Dac7ErrorMessage dac7ErrorMessage = this.b;
        return iHashCode + (dac7ErrorMessage != null ? dac7ErrorMessage.hashCode() : 0);
    }

    public final String toString() {
        return "AccountDeletionError(status=" + this.a + ", dac7ErrorMessage=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        q0 q0Var = this.a;
        if (q0Var == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(q0Var.name());
        }
        Dac7ErrorMessage dac7ErrorMessage = this.b;
        if (dac7ErrorMessage == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            dac7ErrorMessage.writeToParcel(parcel, i);
        }
    }

    public AccountDeletionError(q0 q0Var, Dac7ErrorMessage dac7ErrorMessage) {
        this.a = q0Var;
        this.b = dac7ErrorMessage;
    }
}
