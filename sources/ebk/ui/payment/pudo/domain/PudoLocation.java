package ebk.ui.payment.pudo.domain;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class PudoLocation implements Parcelable {
    public static final Parcelable.Creator<PudoLocation> CREATOR = new c(1);
    public final String a;
    public final Carrier b;
    public final String c;
    public final LocationType d;
    public final PudoAddress e;
    public final PudoCoordinates f;
    public final double g;
    public final ArrayList h;
    public final WeeklyOpeningHours i;
    public final ArrayList j;

    public PudoLocation(String str, Carrier carrier, String str2, LocationType locationType, PudoAddress pudoAddress, PudoCoordinates pudoCoordinates, double d, ArrayList arrayList, WeeklyOpeningHours weeklyOpeningHours, ArrayList arrayList2) {
        str.getClass();
        carrier.getClass();
        str2.getClass();
        locationType.getClass();
        pudoAddress.getClass();
        pudoCoordinates.getClass();
        this.a = str;
        this.b = carrier;
        this.c = str2;
        this.d = locationType;
        this.e = pudoAddress;
        this.f = pudoCoordinates;
        this.g = d;
        this.h = arrayList;
        this.i = weeklyOpeningHours;
        this.j = arrayList2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PudoLocation)) {
            return false;
        }
        PudoLocation pudoLocation = (PudoLocation) obj;
        return n.d(this.a, pudoLocation.a) && this.b == pudoLocation.b && n.d(this.c, pudoLocation.c) && this.d == pudoLocation.d && n.d(this.e, pudoLocation.e) && n.d(this.f, pudoLocation.f) && Double.compare(this.g, pudoLocation.g) == 0 && this.h.equals(pudoLocation.h) && n.d(this.i, pudoLocation.i) && this.j.equals(pudoLocation.j);
    }

    public final int hashCode() {
        int iD = g1.d(this.h, androidx.compose.material.c.b((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + g1.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c)) * 31)) * 31)) * 31, 31, this.g), 31);
        WeeklyOpeningHours weeklyOpeningHours = this.i;
        return this.j.hashCode() + ((iD + (weeklyOpeningHours == null ? 0 : weeklyOpeningHours.hashCode())) * 31);
    }

    public final String toString() {
        return "PudoLocation(id=" + this.a + ", carrier=" + this.b + ", name=" + this.c + ", locationType=" + this.d + ", address=" + this.e + ", coordinates=" + this.f + ", distance=" + this.g + ", services=" + this.h + ", openingHours=" + this.i + ", closurePeriods=" + this.j + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        this.b.writeToParcel(parcel, i);
        parcel.writeString(this.c);
        this.d.writeToParcel(parcel, i);
        this.e.writeToParcel(parcel, i);
        this.f.writeToParcel(parcel, i);
        parcel.writeDouble(this.g);
        ArrayList arrayList = this.h;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ServiceType) it.next()).writeToParcel(parcel, i);
        }
        WeeklyOpeningHours weeklyOpeningHours = this.i;
        if (weeklyOpeningHours == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            weeklyOpeningHours.writeToParcel(parcel, i);
        }
        ArrayList arrayList2 = this.j;
        parcel.writeInt(arrayList2.size());
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((ClosurePeriod) it2.next()).writeToParcel(parcel, i);
        }
    }
}
