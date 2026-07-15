package ebk.data.entities.models.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class EbkLocation implements Parcelable {
    public static final EbkLocation i;
    public final String a;
    public final String b;
    public final String c;
    public final Double d;
    public final Double e;
    public final Double f;
    public final List g;
    public static final b Companion = new b();
    public static final Parcelable.Creator<EbkLocation> CREATOR = new ebk.data.entities.models.contact.v(4);
    public static final kotlin.h[] h = {null, null, null, null, null, null, kotlin.j.e(kotlin.k.PUBLICATION, new ebk.data.entities.models.gdpr2.r(21))};

    static {
        Double dValueOf = Double.valueOf(0.0d);
        i = new EbkLocation("", "", dValueOf, dValueOf, dValueOf, 64);
    }

    public /* synthetic */ EbkLocation(int i2, String str, String str2, String str3, Double d, Double d2, Double d3, List list) {
        if ((i2 & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = d;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = d2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = d3;
        }
        if ((i2 & 64) == 0) {
            this.g = g0.a;
        } else {
            this.g = list;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EbkLocation)) {
            return false;
        }
        EbkLocation ebkLocation = (EbkLocation) obj;
        return kotlin.jvm.internal.n.d(this.a, ebkLocation.a) && kotlin.jvm.internal.n.d(this.b, ebkLocation.b) && kotlin.jvm.internal.n.d(this.c, ebkLocation.c) && kotlin.jvm.internal.n.d(this.d, ebkLocation.d) && kotlin.jvm.internal.n.d(this.e, ebkLocation.e) && kotlin.jvm.internal.n.d(this.f, ebkLocation.f) && kotlin.jvm.internal.n.d(this.g, ebkLocation.g);
    }

    public final int hashCode() {
        int iC = g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Double d = this.d;
        int iHashCode = (iC + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.e;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.f;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        List list = this.g;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("EbkLocation(id=", this.a, ", name=", this.b, ", optionalRegion=");
        sbW.append(this.c);
        sbW.append(", latitude=");
        sbW.append(this.d);
        sbW.append(", longitude=");
        sbW.append(this.e);
        sbW.append(", radius=");
        sbW.append(this.f);
        sbW.append(", subLocations=");
        return androidx.appcompat.app.s.w(sbW, this.g, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        Double d = this.d;
        if (d == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d.doubleValue());
        }
        Double d2 = this.e;
        if (d2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d2.doubleValue());
        }
        Double d3 = this.f;
        if (d3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeDouble(d3.doubleValue());
        }
        List list = this.g;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        Iterator itR = androidx.room.coroutines.f.r(parcel, 1, list);
        while (itR.hasNext()) {
            ((EbkLocation) itR.next()).writeToParcel(parcel, i2);
        }
    }

    public EbkLocation(String str, String str2, String str3, Double d, Double d2, Double d3, List list) {
        androidx.room.coroutines.f.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = d3;
        this.g = list;
    }

    public /* synthetic */ EbkLocation(String str, String str2, Double d, Double d2, Double d3, int i2) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, "", d, d2, d3, g0.a);
    }
}
