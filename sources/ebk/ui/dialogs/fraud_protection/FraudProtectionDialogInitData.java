package ebk.ui.dialogs.fraud_protection;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.data.entities.models.ad.Ad;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class FraudProtectionDialogInitData implements Parcelable {
    public static final Parcelable.Creator<FraudProtectionDialogInitData> CREATOR = new ebk.ui.common.text_input.d(8);
    public final Ad a;
    public final ebk.data.entities.models.messagebox.fraud_protection.c b;

    public FraudProtectionDialogInitData(Ad ad, ebk.data.entities.models.messagebox.fraud_protection.c cVar) {
        ad.getClass();
        cVar.getClass();
        this.a = ad;
        this.b = cVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FraudProtectionDialogInitData)) {
            return false;
        }
        FraudProtectionDialogInitData fraudProtectionDialogInitData = (FraudProtectionDialogInitData) obj;
        return n.d(this.a, fraudProtectionDialogInitData.a) && this.b == fraudProtectionDialogInitData.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FraudProtectionDialogInitData(ad=" + this.a + ", warningType=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b.name());
    }
}
