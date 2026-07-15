package ebk.ui.post_ad.drafts;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class FallbackDisplayInfo implements Parcelable {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public static final w Companion = new w();
    public static final Parcelable.Creator<FallbackDisplayInfo> CREATOR = new ebk.ui.post_ad.a(17);

    public /* synthetic */ FallbackDisplayInfo(String str, String str2, String str3, String str4, int i) {
        if (15 != (i & 15)) {
            z0.j(i, 15, v.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FallbackDisplayInfo)) {
            return false;
        }
        FallbackDisplayInfo fallbackDisplayInfo = (FallbackDisplayInfo) obj;
        return kotlin.jvm.internal.n.d(this.a, fallbackDisplayInfo.a) && kotlin.jvm.internal.n.d(this.b, fallbackDisplayInfo.b) && kotlin.jvm.internal.n.d(this.c, fallbackDisplayInfo.c) && kotlin.jvm.internal.n.d(this.d, fallbackDisplayInfo.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return androidx.compose.material.c.l(g1.w("FallbackDisplayInfo(title=", this.a, ", message=", this.b, ", primaryButtonText="), this.c, ", secondaryButtonText=", this.d, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
    }

    public FallbackDisplayInfo(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }
}
