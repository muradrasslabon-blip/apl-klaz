package ebk.ui.user_profile.ads.filter;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class UserAdsFilterBottomSheetStartResult implements Parcelable {
    public static final Parcelable.Creator<UserAdsFilterBottomSheetStartResult> CREATOR = new ebk.ui.select_account_type.c(6);
    public final boolean a;
    public final List b;

    public UserAdsFilterBottomSheetStartResult(boolean z, List list) {
        list.getClass();
        this.a = z;
        this.b = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserAdsFilterBottomSheetStartResult)) {
            return false;
        }
        UserAdsFilterBottomSheetStartResult userAdsFilterBottomSheetStartResult = (UserAdsFilterBottomSheetStartResult) obj;
        return this.a == userAdsFilterBottomSheetStartResult.a && n.d(this.b, userAdsFilterBottomSheetStartResult.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "UserAdsFilterBottomSheetStartResult(isFlowCancelled=" + this.a + ", selectedFilterKeys=" + this.b + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.a ? 1 : 0);
        Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p(this.b, parcel);
        while (itP.hasNext()) {
            parcel.writeParcelable((Parcelable) itP.next(), i);
        }
    }
}
