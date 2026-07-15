package ebk.ui.payment.seller_offer;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class SellerOfferStartPoint implements Parcelable {
    public final ebk.core.tracking.meridian.constants.f a;

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class AdConversation extends SellerOfferStartPoint {
        public static final AdConversation b = new AdConversation(ebk.core.tracking.meridian.constants.f.AdConversation);
        public static final Parcelable.Creator<AdConversation> CREATOR = new j();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AdConversation);
        }

        public final int hashCode() {
            return -718260391;
        }

        public final String toString() {
            return "AdConversation";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class OfferFlowSellerInfo extends SellerOfferStartPoint {
        public static final Parcelable.Creator<OfferFlowSellerInfo> CREATOR = new k();
        public final ebk.core.tracking.meridian.constants.f b;
        public final boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OfferFlowSellerInfo(ebk.core.tracking.meridian.constants.f fVar, boolean z) {
            super(fVar);
            fVar.getClass();
            this.b = fVar;
            this.c = z;
        }

        @Override // ebk.ui.payment.seller_offer.SellerOfferStartPoint
        public final ebk.core.tracking.meridian.constants.f a() {
            return this.b;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OfferFlowSellerInfo)) {
                return false;
            }
            OfferFlowSellerInfo offerFlowSellerInfo = (OfferFlowSellerInfo) obj;
            return this.b == offerFlowSellerInfo.b && this.c == offerFlowSellerInfo.c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.c) + (this.b.hashCode() * 31);
        }

        public final String toString() {
            return "OfferFlowSellerInfo(screenViewName=" + this.b + ", shouldCloseCompletely=" + this.c + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b.name());
            parcel.writeInt(this.c ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
    public static final class StatusDisplay extends SellerOfferStartPoint {
        public static final StatusDisplay b = new StatusDisplay(ebk.core.tracking.meridian.constants.f.PaymentStatusDisplay);
        public static final Parcelable.Creator<StatusDisplay> CREATOR = new l();

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof StatusDisplay);
        }

        public final int hashCode() {
            return 294495997;
        }

        public final String toString() {
            return "StatusDisplay";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }
    }

    public SellerOfferStartPoint(ebk.core.tracking.meridian.constants.f fVar) {
        this.a = fVar;
    }

    public ebk.core.tracking.meridian.constants.f a() {
        return this.a;
    }
}
