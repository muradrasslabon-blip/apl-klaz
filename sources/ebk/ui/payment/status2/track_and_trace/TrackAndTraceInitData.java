package ebk.ui.payment.status2.track_and_trace;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import androidx.room.coroutines.f;
import ebk.core.navigator.DialogInitData;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class TrackAndTraceInitData implements DialogInitData<a>, Parcelable {
    public static final Parcelable.Creator<TrackAndTraceInitData> CREATOR = new b();
    public final String a;
    public final String b;
    public final String c;
    public final ArrayList d;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class EventItem implements Parcelable {
        public static final Parcelable.Creator<EventItem> CREATOR = new c();
        public final String a;
        public final Date b;
        public final String c;

        public EventItem(String str, String str2, Date date) {
            str.getClass();
            date.getClass();
            str2.getClass();
            this.a = str;
            this.b = date;
            this.c = str2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EventItem)) {
                return false;
            }
            EventItem eventItem = (EventItem) obj;
            return n.d(this.a, eventItem.a) && n.d(this.b, eventItem.b) && n.d(this.c, eventItem.c);
        }

        public final int hashCode() {
            return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("EventItem(location=");
            sb.append(this.a);
            sb.append(", eventDate=");
            sb.append(this.b);
            sb.append(", text=");
            return b0.d(this.c, ")", sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            parcel.writeSerializable(this.b);
            parcel.writeString(this.c);
        }
    }

    public TrackAndTraceInitData(String str, String str2, String str3, ArrayList arrayList) {
        f.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackAndTraceInitData)) {
            return false;
        }
        TrackAndTraceInitData trackAndTraceInitData = (TrackAndTraceInitData) obj;
        return n.d(this.a, trackAndTraceInitData.a) && n.d(this.b, trackAndTraceInitData.b) && n.d(this.c, trackAndTraceInitData.c) && this.d.equals(trackAndTraceInitData.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("TrackAndTraceInitData(trackingLink=", this.a, ", trackingNumber=", this.b, ", carrierId=");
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
        ArrayList arrayList = this.d;
        parcel.writeInt(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((EventItem) it.next()).writeToParcel(parcel, i);
        }
    }
}
