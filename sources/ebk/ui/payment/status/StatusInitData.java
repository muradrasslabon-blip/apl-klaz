package ebk.ui.payment.status;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import ebk.data.entities.models.ad.Ad;
import ebk.data.entities.models.payment.PaymentStatus;
import ebk.ui.payment.data_objects.PaymentTrackingDataObject;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class StatusInitData implements Parcelable {
    public static final Parcelable.Creator<StatusInitData> CREATOR = new ebk.ui.payment.pudo.domain.c(13);
    public final String a;
    public final String b;
    public final String c;
    public final PaymentTrackingDataObject d;
    public final PaymentStatus e;
    public final Boolean f;
    public final boolean g;
    public final Ad h;

    public StatusInitData(String str, String str2, String str3, PaymentTrackingDataObject paymentTrackingDataObject, PaymentStatus paymentStatus, Boolean bool, boolean z, Ad ad) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        paymentTrackingDataObject.getClass();
        ad.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = paymentTrackingDataObject;
        this.e = paymentStatus;
        this.f = bool;
        this.g = z;
        this.h = ad;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StatusInitData)) {
            return false;
        }
        StatusInitData statusInitData = (StatusInitData) obj;
        return n.d(this.a, statusInitData.a) && n.d(this.b, statusInitData.b) && n.d(this.c, statusInitData.c) && n.d(this.d, statusInitData.d) && n.d(this.e, statusInitData.e) && n.d(this.f, statusInitData.f) && this.g == statusInitData.g && n.d(this.h, statusInitData.h);
    }

    public final int hashCode() {
        int iC = de.kleinanzeigen.imagepicker.editor.composables.i.c(this.d, g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
        PaymentStatus paymentStatus = this.e;
        int iHashCode = (iC + (paymentStatus == null ? 0 : paymentStatus.hashCode())) * 31;
        Boolean bool = this.f;
        return this.h.hashCode() + s.e((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31, this.g);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("StatusInitData(conversationId=", this.a, ", buyerUserId=", this.b, ", sellerUserId=");
        sbW.append(this.c);
        sbW.append(", trackingDataObject=");
        sbW.append(this.d);
        sbW.append(", paymentStatus=");
        sbW.append(this.e);
        sbW.append(", isSeller=");
        sbW.append(this.f);
        sbW.append(", isInformationSectionsVisible=");
        sbW.append(this.g);
        sbW.append(", ad=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        this.d.writeToParcel(parcel, i);
        PaymentStatus paymentStatus = this.e;
        if (paymentStatus == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            paymentStatus.writeToParcel(parcel, i);
        }
        Boolean bool = this.f;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            androidx.room.coroutines.f.t(parcel, 1, bool);
        }
        parcel.writeInt(this.g ? 1 : 0);
        parcel.writeParcelable(this.h, i);
    }
}
