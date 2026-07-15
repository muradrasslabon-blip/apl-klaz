package ebk.ui.notification_center;

import android.os.Parcel;
import android.os.Parcelable;
import ebk.core.navigator.ActivityInitData;
import ebk.ui.my_ads.extension_fee.h;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class NotificationCenterInitData implements ActivityInitData<NotificationCenterActivity>, Parcelable {
    public static final Parcelable.Creator<NotificationCenterInitData> CREATOR = new h(7);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(1);
    }
}
