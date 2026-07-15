package ebk.core.tracking.meridian.tracking_models;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import ebk.data.entities.models.ad.Ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MeridianAdTrackingData implements Parcelable {
    public static final Parcelable.Creator<MeridianAdTrackingData> CREATOR = new de.kleinanzeigen.imagepicker.capture.vm.a(10);
    public final Ad a;
    public final String b;
    public final Boolean c;

    /* JADX WARN: Illegal instructions before constructor call */
    public MeridianAdTrackingData(Ad ad, String str, Boolean bool, int i) {
        ad = (i & 1) != 0 ? null : ad;
        if ((i & 2) != 0) {
            str = ad != null ? ad.D : null;
            if (str == null) {
                str = "";
            }
        }
        this(ad, str, (i & 4) != 0 ? null : bool);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MeridianAdTrackingData)) {
            return false;
        }
        MeridianAdTrackingData meridianAdTrackingData = (MeridianAdTrackingData) obj;
        return kotlin.jvm.internal.n.d(this.a, meridianAdTrackingData.a) && kotlin.jvm.internal.n.d(this.b, meridianAdTrackingData.b) && kotlin.jvm.internal.n.d(this.c, meridianAdTrackingData.c);
    }

    public final int hashCode() {
        Ad ad = this.a;
        int iC = g1.c((ad == null ? 0 : ad.hashCode()) * 31, 31, this.b);
        Boolean bool = this.c;
        return iC + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "MeridianAdTrackingData(ad=" + this.a + ", selectedCategoryId=" + this.b + ", isPostAdAiUsedForPosting=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelable(this.a, i);
        parcel.writeString(this.b);
        Boolean bool = this.c;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            androidx.room.coroutines.f.t(parcel, 1, bool);
        }
    }

    public MeridianAdTrackingData(Ad ad, String str, Boolean bool) {
        str.getClass();
        this.a = ad;
        this.b = str;
        this.c = bool;
    }

    public MeridianAdTrackingData(u uVar) {
        this(uVar.a, uVar.b, null, 4);
    }
}
