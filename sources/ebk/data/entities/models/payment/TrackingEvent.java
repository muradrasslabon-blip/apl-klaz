package ebk.data.entities.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class TrackingEvent implements Parcelable {
    public final String a;
    public final Date b;
    public final String c;
    public static final a8 Companion = new a8();
    public static final Parcelable.Creator<TrackingEvent> CREATOR = new c(19);

    public /* synthetic */ TrackingEvent(int i, String str, Date date, String str2) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = new Date(0L);
        } else {
            this.b = date;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str2;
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
        if (!(obj instanceof TrackingEvent)) {
            return false;
        }
        TrackingEvent trackingEvent = (TrackingEvent) obj;
        return kotlin.jvm.internal.n.d(this.a, trackingEvent.a) && kotlin.jvm.internal.n.d(this.b, trackingEvent.b) && kotlin.jvm.internal.n.d(this.c, trackingEvent.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TrackingEvent(location=");
        sb.append(this.a);
        sb.append(", eventDate=");
        sb.append(this.b);
        sb.append(", text=");
        return androidx.camera.camera2.adapter.b0.d(this.c, ")", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeSerializable(this.b);
        parcel.writeString(this.c);
    }

    public TrackingEvent(String str, String str2, Date date) {
        str.getClass();
        date.getClass();
        str2.getClass();
        this.a = str;
        this.b = date;
        this.c = str2;
    }
}
