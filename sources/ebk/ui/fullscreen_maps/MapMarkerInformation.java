package ebk.ui.fullscreen_maps;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.internal.data.model.i;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.ui.common.text_input.d;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class MapMarkerInformation implements Parcelable {
    public static final Parcelable.Creator<MapMarkerInformation> CREATOR = new d(17);
    public final String a;
    public final String b;
    public final String c;
    public final double d;
    public final double e;
    public final double f;
    public final String g;
    public final boolean h;

    public /* synthetic */ MapMarkerInformation(String str, String str2, String str3, double d, double d2, double d3, String str4, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? 0.0d : d, (i & 16) != 0 ? 0.0d : d2, (i & 32) != 0 ? 0.0d : d3, (i & 64) != 0 ? "" : str4, (i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapMarkerInformation)) {
            return false;
        }
        MapMarkerInformation mapMarkerInformation = (MapMarkerInformation) obj;
        return n.d(this.a, mapMarkerInformation.a) && n.d(this.b, mapMarkerInformation.b) && n.d(this.c, mapMarkerInformation.c) && Double.compare(this.d, mapMarkerInformation.d) == 0 && Double.compare(this.e, mapMarkerInformation.e) == 0 && Double.compare(this.f, mapMarkerInformation.f) == 0 && n.d(this.g, mapMarkerInformation.g) && this.h == mapMarkerInformation.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + g1.c(androidx.compose.material.c.b(androidx.compose.material.c.b(androidx.compose.material.c.b(g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("MapMarkerInformation(street=", this.a, ", title=", this.b, ", name=");
        sbW.append(this.c);
        sbW.append(", lat=");
        sbW.append(this.d);
        sbW.append(", lng=");
        sbW.append(this.e);
        sbW.append(", radius=");
        sbW.append(this.f);
        sbW.append(", fullAddress=");
        sbW.append(this.g);
        sbW.append(", showARMarker=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeDouble(this.d);
        parcel.writeDouble(this.e);
        parcel.writeDouble(this.f);
        parcel.writeString(this.g);
        parcel.writeInt(this.h ? 1 : 0);
    }

    public MapMarkerInformation(String str, String str2, String str3, double d, double d2, double d3, String str4, boolean z) {
        i.t(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = str4;
        this.h = z;
    }
}
