package ebk.core.tracking.meridian.tracking_models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MeridianNotificationTrackingData implements Parcelable {
    public static final Parcelable.Creator<MeridianNotificationTrackingData> CREATOR = new de.kleinanzeigen.imagepicker.capture.vm.a(11);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public MeridianNotificationTrackingData(String str, String str2, String str3, String str4, String str5, String str6) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MeridianNotificationTrackingData)) {
            return false;
        }
        MeridianNotificationTrackingData meridianNotificationTrackingData = (MeridianNotificationTrackingData) obj;
        return kotlin.jvm.internal.n.d(this.a, meridianNotificationTrackingData.a) && kotlin.jvm.internal.n.d(this.b, meridianNotificationTrackingData.b) && kotlin.jvm.internal.n.d(this.c, meridianNotificationTrackingData.c) && kotlin.jvm.internal.n.d(this.d, meridianNotificationTrackingData.d) && kotlin.jvm.internal.n.d(this.e, meridianNotificationTrackingData.e) && kotlin.jvm.internal.n.d(this.f, meridianNotificationTrackingData.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("MeridianNotificationTrackingData(id=", this.a, ", deliveryId=", this.b, ", type=");
        androidx.compose.material.c.A(sbW, this.c, ", channel=", this.d, ", entityId=");
        return androidx.compose.material.c.l(sbW, this.e, ", entityType=", this.f, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }
}
