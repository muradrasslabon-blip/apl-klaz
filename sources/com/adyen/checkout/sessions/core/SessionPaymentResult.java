package com.adyen.checkout.sessions.core;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.pipe.g1;
import com.adyen.checkout.components.core.OrderResponse;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class SessionPaymentResult implements Parcelable {
    public static final Parcelable.Creator<SessionPaymentResult> CREATOR = new com.adyen.checkout.core.f(23);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final OrderResponse e;

    public SessionPaymentResult(String str, String str2, String str3, String str4, OrderResponse orderResponse) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = orderResponse;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SessionPaymentResult)) {
            return false;
        }
        SessionPaymentResult sessionPaymentResult = (SessionPaymentResult) obj;
        return n.d(this.a, sessionPaymentResult.a) && n.d(this.b, sessionPaymentResult.b) && n.d(this.c, sessionPaymentResult.c) && n.d(this.d, sessionPaymentResult.d) && n.d(this.e, sessionPaymentResult.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        OrderResponse orderResponse = this.e;
        return iHashCode4 + (orderResponse != null ? orderResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("SessionPaymentResult(sessionId=", this.a, ", sessionResult=", this.b, ", sessionData=");
        androidx.compose.material.c.A(sbW, this.c, ", resultCode=", this.d, ", order=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeParcelable(this.e, i);
    }
}
