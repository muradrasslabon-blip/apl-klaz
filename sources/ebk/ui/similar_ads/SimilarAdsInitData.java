package ebk.ui.similar_ads;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import ebk.core.navigator.ActivityInitData;
import ebk.core.navigator.DialogInitData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public interface SimilarAdsInitData extends Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class Activity implements SimilarAdsInitData, ActivityInitData<SimilarAdsActivity> {
        public static final Parcelable.Creator<Activity> CREATOR = new f();
        public final String a;
        public final List b;
        public final SimilarAdsStartSource c;

        public Activity(String str, List list, SimilarAdsStartSource similarAdsStartSource) {
            str.getClass();
            list.getClass();
            similarAdsStartSource.getClass();
            this.a = str;
            this.b = list;
            this.c = similarAdsStartSource;
        }

        @Override // ebk.ui.similar_ads.SimilarAdsInitData
        public final String Q() {
            return this.a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Activity)) {
                return false;
            }
            Activity activity = (Activity) obj;
            return n.d(this.a, activity.a) && n.d(this.b, activity.b) && this.c == activity.c;
        }

        @Override // ebk.ui.similar_ads.SimilarAdsInitData
        public final SimilarAdsStartSource g0() {
            return this.c;
        }

        public final int hashCode() {
            return this.c.hashCode() + s.d(this.a.hashCode() * 31, 31, this.b);
        }

        @Override // ebk.ui.similar_ads.SimilarAdsInitData
        public final List r0() {
            return this.b;
        }

        public final String toString() {
            StringBuilder sbQ = androidx.room.coroutines.f.q("Activity(sourceId=", this.a, ", ads=", ", startSource=", this.b);
            sbQ.append(this.c);
            sbQ.append(")");
            return sbQ.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p(this.b, parcel);
            while (itP.hasNext()) {
                parcel.writeParcelable((Parcelable) itP.next(), i);
            }
            parcel.writeParcelable(this.c, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class BottomSheet implements SimilarAdsInitData, DialogInitData<e> {
        public static final Parcelable.Creator<BottomSheet> CREATOR = new g();
        public final String a;
        public final List b;
        public final SimilarAdsStartSource c;

        public BottomSheet(String str, List list, SimilarAdsStartSource similarAdsStartSource) {
            str.getClass();
            list.getClass();
            similarAdsStartSource.getClass();
            this.a = str;
            this.b = list;
            this.c = similarAdsStartSource;
        }

        @Override // ebk.ui.similar_ads.SimilarAdsInitData
        public final String Q() {
            return this.a;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BottomSheet)) {
                return false;
            }
            BottomSheet bottomSheet = (BottomSheet) obj;
            return n.d(this.a, bottomSheet.a) && n.d(this.b, bottomSheet.b) && this.c == bottomSheet.c;
        }

        @Override // ebk.ui.similar_ads.SimilarAdsInitData
        public final SimilarAdsStartSource g0() {
            return this.c;
        }

        public final int hashCode() {
            return this.c.hashCode() + s.d(this.a.hashCode() * 31, 31, this.b);
        }

        @Override // ebk.ui.similar_ads.SimilarAdsInitData
        public final List r0() {
            return this.b;
        }

        public final String toString() {
            StringBuilder sbQ = androidx.room.coroutines.f.q("BottomSheet(sourceId=", this.a, ", ads=", ", startSource=", this.b);
            sbQ.append(this.c);
            sbQ.append(")");
            return sbQ.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            Iterator itP = com.adyen.checkout.components.core.internal.data.model.i.p(this.b, parcel);
            while (itP.hasNext()) {
                parcel.writeParcelable((Parcelable) itP.next(), i);
            }
            parcel.writeParcelable(this.c, i);
        }
    }

    String Q();

    SimilarAdsStartSource g0();

    List r0();
}
