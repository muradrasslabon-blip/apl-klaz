package ebk.ui.msgbox.user_rating;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.msgbox.user_rating.RateUserOrTransactionBottomSheetInitData;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        parcel.getClass();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        boolean z5 = true;
        if (parcel.readInt() != 0) {
            z2 = false;
            z = true;
        } else {
            z = false;
            z2 = false;
        }
        String string10 = parcel.readString();
        if (parcel.readInt() != 0) {
            z3 = true;
            z4 = z2;
        } else {
            z3 = true;
            z5 = z2;
            z4 = z5;
        }
        String string11 = parcel.readString();
        RateUserOrTransactionBottomSheetInitData.a aVarValueOf = RateUserOrTransactionBottomSheetInitData.a.valueOf(parcel.readString());
        if (parcel.readInt() != 0) {
            z4 = z3;
        }
        return new RateUserOrTransactionBottomSheetInitData(string, string2, string3, string4, string5, string6, string7, string8, string9, z, string10, z5, string11, aVarValueOf, z4);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new RateUserOrTransactionBottomSheetInitData[i];
    }
}
