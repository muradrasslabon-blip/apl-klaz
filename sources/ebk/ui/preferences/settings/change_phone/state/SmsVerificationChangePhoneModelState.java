package ebk.ui.preferences.settings.change_phone.state;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.verification.entities.d;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class SmsVerificationChangePhoneModelState implements Parcelable {
    public static final Parcelable.Creator<SmsVerificationChangePhoneModelState> CREATOR = new ebk.ui.post_ad.a(28);
    public final String a;
    public final d b;

    public SmsVerificationChangePhoneModelState(d dVar, String str) {
        str.getClass();
        dVar.getClass();
        this.a = str;
        this.b = dVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SmsVerificationChangePhoneModelState)) {
            return false;
        }
        SmsVerificationChangePhoneModelState smsVerificationChangePhoneModelState = (SmsVerificationChangePhoneModelState) obj;
        return n.d(this.a, smsVerificationChangePhoneModelState.a) && this.b == smsVerificationChangePhoneModelState.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SmsVerificationChangePhoneModelState(phoneNumber=" + this.a + ", origin=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b.name());
    }
}
