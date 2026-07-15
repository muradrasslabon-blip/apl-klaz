package ebk.ui.preferences.settings.settings_and_help.payment_settings.change_iban.model;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.preferences.settings.settings_and_help.payment_settings.change_iban.model.ChangeIbanBottomSheetResult;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        parcel.readInt();
        return ChangeIbanBottomSheetResult.Success.a;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new ChangeIbanBottomSheetResult.Success[i];
    }
}
