package ebk.ui.payment.status2.track_and_trace.state;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import androidx.room.coroutines.f;
import com.adyen.checkout.components.core.internal.data.model.i;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class TrackAndTraceModelState implements Parcelable {
    public static final Parcelable.Creator<TrackAndTraceModelState> CREATOR = new a();
    public static final TrackAndTraceModelState e = new TrackAndTraceModelState("", "", g0.a, "");
    public final String a;
    public final String b;
    public final String c;
    public final List d;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class EventItem implements Parcelable {
        public static final Parcelable.Creator<EventItem> CREATOR = new b();
        public final String a;
        public final String b;
        public final Date c;

        public EventItem(String str, String str2, Date date) {
            str.getClass();
            str2.getClass();
            date.getClass();
            this.a = str;
            this.b = str2;
            this.c = date;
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
            return this.c.hashCode() + g1.c(this.a.hashCode() * 31, 31, this.b);
        }

        public final String toString() {
            StringBuilder sbW = g1.w("EventItem(text=", this.a, ", location=", this.b, ", date=");
            sbW.append(this.c);
            sbW.append(")");
            return sbW.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            parcel.writeString(this.b);
            parcel.writeSerializable(this.c);
        }
    }

    public TrackAndTraceModelState(String str, String str2, List list, String str3) {
        f.x(str, str2, str3);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrackAndTraceModelState)) {
            return false;
        }
        TrackAndTraceModelState trackAndTraceModelState = (TrackAndTraceModelState) obj;
        return n.d(this.a, trackAndTraceModelState.a) && n.d(this.b, trackAndTraceModelState.b) && n.d(this.c, trackAndTraceModelState.c) && this.d.equals(trackAndTraceModelState.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("TrackAndTraceModelState(trackingLink=", this.a, ", trackingNumber=", this.b, ", carrierId=");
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
        Iterator itP = i.p(this.d, parcel);
        while (itP.hasNext()) {
            ((EventItem) itP.next()).writeToParcel(parcel, i);
        }
    }
}
