package ebk.ui.vip.flag_ad;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import ebk.core.navigator.ActivityInitData;
import ebk.core.tracking.meridian.tracking_models.MeridianAdTrackingData;
import ebk.ui.flag.FlagActivity;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FlagInitData implements ActivityInitData<FlagActivity>, Parcelable {

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class FlagAdInitData extends FlagInitData {
        public static final Parcelable.Creator<FlagAdInitData> CREATOR = new a();
        public final String a;
        public final MeridianAdTrackingData b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlagAdInitData(String str, MeridianAdTrackingData meridianAdTrackingData) {
            super(0);
            str.getClass();
            this.a = str;
            this.b = meridianAdTrackingData;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FlagAdInitData)) {
                return false;
            }
            FlagAdInitData flagAdInitData = (FlagAdInitData) obj;
            return n.d(this.a, flagAdInitData.a) && n.d(this.b, flagAdInitData.b);
        }

        public final int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            MeridianAdTrackingData meridianAdTrackingData = this.b;
            return iHashCode + (meridianAdTrackingData == null ? 0 : meridianAdTrackingData.hashCode());
        }

        public final String toString() {
            return "FlagAdInitData(adId=" + this.a + ", trackingData=" + this.b + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
            parcel.writeParcelable(this.b, i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class FlagConversationInitData extends FlagInitData {
        public static final Parcelable.Creator<FlagConversationInitData> CREATOR = new b();
        public final String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlagConversationInitData(String str) {
            super(0);
            str.getClass();
            this.a = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FlagConversationInitData) && n.d(this.a, ((FlagConversationInitData) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            return s.s("FlagConversationInitData(conversationId=", this.a, ")");
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.a);
        }
    }

    public /* synthetic */ FlagInitData(int i) {
        this();
    }

    private FlagInitData() {
    }
}
