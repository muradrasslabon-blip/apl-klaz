package ebk.data.entities.models.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class SelectedLocation implements Parcelable {
    public static final SelectedLocation d;
    public final EbkLocation a;
    public final int b;
    public final Boolean c;
    public static final e0 Companion = new e0();
    public static final Parcelable.Creator<SelectedLocation> CREATOR = new ebk.data.entities.models.contact.v(5);

    static {
        EbkLocation.Companion.getClass();
        d = new SelectedLocation(EbkLocation.i, 0, Boolean.FALSE);
    }

    public SelectedLocation(int i, EbkLocation ebkLocation, int i2, Boolean bool) {
        this.a = (i & 1) == 0 ? ebk.util.location.a.a : ebkLocation;
        if ((i & 2) == 0) {
            this.b = 0;
        } else {
            this.b = i2;
        }
        if ((i & 4) == 0) {
            this.c = Boolean.TRUE;
        } else {
            this.c = bool;
        }
    }

    public final int a() {
        Double d2;
        int i = this.b;
        if (i != 0) {
            return i;
        }
        EbkLocation ebkLocation = this.a;
        if (ebkLocation == null || (d2 = ebkLocation.f) == null) {
            return 0;
        }
        return kotlin.math.a.e0(d2.doubleValue());
    }

    public final String b() {
        EbkLocation ebkLocation = this.a;
        if (ebkLocation != null) {
            return ebkLocation.a;
        }
        return null;
    }

    public final Double c() {
        EbkLocation ebkLocation = this.a;
        if (ebkLocation != null) {
            return ebkLocation.d;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final Double e() {
        EbkLocation ebkLocation = this.a;
        if (ebkLocation != null) {
            return ebkLocation.e;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectedLocation)) {
            return false;
        }
        SelectedLocation selectedLocation = (SelectedLocation) obj;
        return kotlin.jvm.internal.n.d(this.a, selectedLocation.a) && this.b == selectedLocation.b && kotlin.jvm.internal.n.d(this.c, selectedLocation.c);
    }

    public final String f() {
        EbkLocation ebkLocation = this.a;
        if (ebkLocation != null) {
            return ebkLocation.b;
        }
        return null;
    }

    public final boolean h() {
        EbkLocation ebkLocation = this.a;
        if (ebkLocation == null) {
            return false;
        }
        EbkLocation.Companion.getClass();
        return !kotlin.jvm.internal.n.d(ebkLocation, EbkLocation.i);
    }

    public final int hashCode() {
        EbkLocation ebkLocation = this.a;
        int iC = androidx.appcompat.app.s.c(this.b, (ebkLocation == null ? 0 : ebkLocation.hashCode()) * 31, 31);
        Boolean bool = this.c;
        return iC + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "SelectedLocation(ebkLocation=" + this.a + ", radiusShownOnMap=" + this.b + ", useLocationIdOnly=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        EbkLocation ebkLocation = this.a;
        if (ebkLocation == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            ebkLocation.writeToParcel(parcel, i);
        }
        parcel.writeInt(this.b);
        Boolean bool = this.c;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            androidx.room.coroutines.f.t(parcel, 1, bool);
        }
    }

    public SelectedLocation(EbkLocation ebkLocation, int i, Boolean bool) {
        this.a = ebkLocation;
        this.b = i;
        this.c = bool;
    }

    public SelectedLocation() {
        this(ebk.util.location.a.a, 0, Boolean.TRUE);
    }
}
