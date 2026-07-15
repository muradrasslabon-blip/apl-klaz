package ebk.data.entities.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class TrackingStatus implements Parcelable {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public static final c8 Companion = new c8();
    public static final Parcelable.Creator<TrackingStatus> CREATOR = new c(20);
    public static final kotlin.h[] e = {null, null, null, kotlin.j.e(kotlin.k.PUBLICATION, new c5(21))};

    public /* synthetic */ TrackingStatus(int i, String str, String str2, String str3, List list) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = kotlin.collections.g0.a;
        } else {
            this.d = list;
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
        if (!(obj instanceof TrackingStatus)) {
            return false;
        }
        TrackingStatus trackingStatus = (TrackingStatus) obj;
        return kotlin.jvm.internal.n.d(this.a, trackingStatus.a) && kotlin.jvm.internal.n.d(this.b, trackingStatus.b) && kotlin.jvm.internal.n.d(this.c, trackingStatus.c) && kotlin.jvm.internal.n.d(this.d, trackingStatus.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("TrackingStatus(trackingLink=", this.a, ", trackingNumber=", this.b, ", carrierId=");
        sbW.append(this.c);
        sbW.append(", events=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p(this.d, parcel);
        while (itP.hasNext()) {
            ((TrackingEvent) itP.next()).writeToParcel(parcel, i);
        }
    }

    public TrackingStatus(String str, String str2, List list, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }
}
