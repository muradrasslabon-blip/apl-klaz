package ebk.ui.payment.kyc.bottom_sheet;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class KYCImageUploadBottomSheetResult implements Parcelable {
    public static final Parcelable.Creator<KYCImageUploadBottomSheetResult> CREATOR = new ebk.ui.payment.cancel_reasons_bottom_sheet.state.b(28);
    public final a a;
    public final ebk.ui.payment.kyc.bottom_sheet.composables.c b;

    public KYCImageUploadBottomSheetResult(a aVar, ebk.ui.payment.kyc.bottom_sheet.composables.c cVar) {
        aVar.getClass();
        this.a = aVar;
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
        if (!(obj instanceof KYCImageUploadBottomSheetResult)) {
            return false;
        }
        KYCImageUploadBottomSheetResult kYCImageUploadBottomSheetResult = (KYCImageUploadBottomSheetResult) obj;
        return this.a == kYCImageUploadBottomSheetResult.a && this.b == kYCImageUploadBottomSheetResult.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ebk.ui.payment.kyc.bottom_sheet.composables.c cVar = this.b;
        return iHashCode + (cVar == null ? 0 : cVar.hashCode());
    }

    public final String toString() {
        return "KYCImageUploadBottomSheetResult(action=" + this.a + ", bottomSheetType=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a.name());
        ebk.ui.payment.kyc.bottom_sheet.composables.c cVar = this.b;
        if (cVar == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(cVar.name());
        }
    }
}
