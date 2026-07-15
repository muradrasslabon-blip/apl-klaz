package ebk.ui.help.customer_support.category_bottom_sheet;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.ui.help.customer_support.category_bottom_sheet.CustomerSupportBottomSheetAction;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        parcel.getClass();
        return new CustomerSupportBottomSheetAction.ActionCancelReasonCategories(parcel.readString(), parcel.readString(), parcel.readString());
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new CustomerSupportBottomSheetAction.ActionCancelReasonCategories[i];
    }
}
