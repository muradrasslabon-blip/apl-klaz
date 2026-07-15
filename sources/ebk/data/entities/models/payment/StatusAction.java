package ebk.data.entities.models.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class StatusAction implements Parcelable {
    public static final Parcelable.Creator<StatusAction> CREATOR;
    public static final u7 Companion = new u7();
    public static final kotlin.h[] I;
    public final o7 A;
    public final String B;
    public final int C;
    public final boolean D;
    public final String E;
    public final v5 F;
    public final boolean G;
    public final String H;
    public final y7 a;
    public final w7 b;
    public final String c;
    public final String d;
    public final boolean e;
    public final String f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final g6 l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final String t;
    public final n2 u;
    public final String v;
    public final int w;
    public final String x;
    public final String y;
    public final int z;

    static {
        int i = 18;
        CREATOR = new c(i);
        kotlin.k kVar = kotlin.k.PUBLICATION;
        I = new kotlin.h[]{kotlin.j.e(kVar, new c5(15)), kotlin.j.e(kVar, new c5(16)), null, null, null, null, null, null, null, null, null, kotlin.j.e(kVar, new c5(17)), null, null, null, null, null, null, null, null, kotlin.j.e(kVar, new c5(i)), null, null, null, null, null, null, null, null, null, null, kotlin.j.e(kVar, new c5(19)), null, null};
    }

    public /* synthetic */ StatusAction(int i, int i2, y7 y7Var, w7 w7Var, String str, String str2, boolean z, String str3, int i3, int i4, int i5, int i6, int i7, g6 g6Var, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, n2 n2Var, String str12, int i8, String str13, String str14, int i9, o7 o7Var, String str15, int i10, boolean z2, String str16, v5 v5Var, boolean z3, String str17) {
        this.a = (i & 1) == 0 ? y7.UNKNOWN : y7Var;
        if ((i & 2) == 0) {
            this.b = w7.UNKNOWN;
        } else {
            this.b = w7Var;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = false;
        } else {
            this.e = z;
        }
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = -1;
        } else {
            this.g = i3;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            this.h = -1;
        } else {
            this.h = i4;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            this.i = -1;
        } else {
            this.i = i5;
        }
        if ((i & 512) == 0) {
            this.j = -1;
        } else {
            this.j = i6;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            this.k = -1;
        } else {
            this.k = i7;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            this.l = g6.UNKNOWN;
        } else {
            this.l = g6Var;
        }
        if ((i & 4096) == 0) {
            this.m = "";
        } else {
            this.m = str4;
        }
        if ((i & 8192) == 0) {
            this.n = "";
        } else {
            this.n = str5;
        }
        if ((i & 16384) == 0) {
            this.o = "";
        } else {
            this.o = str6;
        }
        if ((32768 & i) == 0) {
            this.p = "";
        } else {
            this.p = str7;
        }
        if ((65536 & i) == 0) {
            this.q = "";
        } else {
            this.q = str8;
        }
        if ((131072 & i) == 0) {
            this.r = "";
        } else {
            this.r = str9;
        }
        if ((262144 & i) == 0) {
            this.s = "";
        } else {
            this.s = str10;
        }
        if ((524288 & i) == 0) {
            this.t = "";
        } else {
            this.t = str11;
        }
        this.u = (1048576 & i) == 0 ? n2.UNKNOWN : n2Var;
        if ((2097152 & i) == 0) {
            this.v = "";
        } else {
            this.v = str12;
        }
        if ((4194304 & i) == 0) {
            this.w = -1;
        } else {
            this.w = i8;
        }
        if ((8388608 & i) == 0) {
            this.x = "";
        } else {
            this.x = str13;
        }
        if ((16777216 & i) == 0) {
            this.y = "";
        } else {
            this.y = str14;
        }
        if ((33554432 & i) == 0) {
            this.z = -1;
        } else {
            this.z = i9;
        }
        this.A = (67108864 & i) == 0 ? o7.MANUAL : o7Var;
        if ((134217728 & i) == 0) {
            this.B = "";
        } else {
            this.B = str15;
        }
        if ((268435456 & i) == 0) {
            this.C = -1;
        } else {
            this.C = i10;
        }
        if ((536870912 & i) == 0) {
            this.D = false;
        } else {
            this.D = z2;
        }
        if ((1073741824 & i) == 0) {
            this.E = "";
        } else {
            this.E = str16;
        }
        this.F = (i & Integer.MIN_VALUE) == 0 ? v5.OPP : v5Var;
        if ((i2 & 1) == 0) {
            this.G = false;
        } else {
            this.G = z3;
        }
        if ((i2 & 2) == 0) {
            this.H = "";
        } else {
            this.H = str17;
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
        if (!(obj instanceof StatusAction)) {
            return false;
        }
        StatusAction statusAction = (StatusAction) obj;
        return this.a == statusAction.a && this.b == statusAction.b && kotlin.jvm.internal.n.d(this.c, statusAction.c) && kotlin.jvm.internal.n.d(this.d, statusAction.d) && this.e == statusAction.e && kotlin.jvm.internal.n.d(this.f, statusAction.f) && this.g == statusAction.g && this.h == statusAction.h && this.i == statusAction.i && this.j == statusAction.j && this.k == statusAction.k && this.l == statusAction.l && kotlin.jvm.internal.n.d(this.m, statusAction.m) && kotlin.jvm.internal.n.d(this.n, statusAction.n) && kotlin.jvm.internal.n.d(this.o, statusAction.o) && kotlin.jvm.internal.n.d(this.p, statusAction.p) && kotlin.jvm.internal.n.d(this.q, statusAction.q) && kotlin.jvm.internal.n.d(this.r, statusAction.r) && kotlin.jvm.internal.n.d(this.s, statusAction.s) && kotlin.jvm.internal.n.d(this.t, statusAction.t) && this.u == statusAction.u && kotlin.jvm.internal.n.d(this.v, statusAction.v) && this.w == statusAction.w && kotlin.jvm.internal.n.d(this.x, statusAction.x) && kotlin.jvm.internal.n.d(this.y, statusAction.y) && this.z == statusAction.z && this.A == statusAction.A && kotlin.jvm.internal.n.d(this.B, statusAction.B) && this.C == statusAction.C && this.D == statusAction.D && kotlin.jvm.internal.n.d(this.E, statusAction.E) && this.F == statusAction.F && this.G == statusAction.G && kotlin.jvm.internal.n.d(this.H, statusAction.H);
    }

    public final int hashCode() {
        return this.H.hashCode() + androidx.appcompat.app.s.e((this.F.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.C, androidx.camera.camera2.pipe.g1.c((this.A.hashCode() + androidx.appcompat.app.s.c(this.z, androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.c(this.w, androidx.camera.camera2.pipe.g1.c((this.u.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c((this.l.hashCode() + androidx.appcompat.app.s.c(this.k, androidx.appcompat.app.s.c(this.j, androidx.appcompat.app.s.c(this.i, androidx.appcompat.app.s.c(this.h, androidx.appcompat.app.s.c(this.g, androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.e(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31), 31), 31), 31), 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t)) * 31, 31, this.v), 31), 31, this.x), 31, this.y), 31)) * 31, 31, this.B), 31), 31, this.D), 31, this.E)) * 31, 31, this.G);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StatusAction(actionType=");
        sb.append(this.a);
        sb.append(", variant=");
        sb.append(this.b);
        sb.append(", offerId=");
        androidx.compose.material.c.A(sb, this.c, ", negotiationId=", this.d, ", showOnboardingInformation=");
        com.adyen.checkout.components.core.internal.data.model.i.v(", verificationState=", this.f, ", sellerTotalInEuroCent=", sb, this.e);
        androidx.compose.material.c.v(sb, this.g, ", buyerFeeInEuroCent=", this.h, ", buyerTotalInEuroCent=");
        androidx.compose.material.c.v(sb, this.i, ", shippingCostInEuroCent=", this.j, ", itemPriceInEuroCent=");
        sb.append(this.k);
        sb.append(", shippingType=");
        sb.append(this.l);
        sb.append(", carrierId=");
        androidx.compose.material.c.A(sb, this.m, ", carrierName=", this.n, ", trackingNumber=");
        androidx.compose.material.c.A(sb, this.o, ", shippingOptionName=", this.p, ", shippingOptionDescription=");
        androidx.compose.material.c.A(sb, this.q, ", oppTermsAndConditionsVersion=", this.r, ", termsAndConditionsChangeInfo=");
        androidx.compose.material.c.A(sb, this.s, ", redirectUrl=", this.t, ", paymentMethod=");
        sb.append(this.u);
        sb.append(", ticketUrl=");
        sb.append(this.v);
        sb.append(", adPriceInEuroCent=");
        com.adyen.checkout.components.core.internal.data.model.i.w(sb, this.w, ", paymentState=", this.x, ", qrCodeUrl=");
        androidx.compose.material.c.w(sb, this.z, this.y, ", liabilityLimitInEuroCent=", ", shippingPaymentFlow=");
        sb.append(this.A);
        sb.append(", ctaText=");
        sb.append(this.B);
        sb.append(", buyNowExpirationPeriodInHours=");
        com.adyen.checkout.components.core.internal.data.model.i.x(sb, this.C, ", counterOfferEnabled=", this.D, ", transactionId=");
        sb.append(this.E);
        sb.append(", paymentServiceProviderType=");
        sb.append(this.F);
        sb.append(", hasBeenProvidedToOtherPsp=");
        sb.append(this.G);
        sb.append(", disputeId=");
        sb.append(this.H);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeString(this.a.name());
        parcel.writeString(this.b.name());
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e ? 1 : 0);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeString(this.l.name());
        parcel.writeString(this.m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.t);
        parcel.writeString(this.u.name());
        parcel.writeString(this.v);
        parcel.writeInt(this.w);
        parcel.writeString(this.x);
        parcel.writeString(this.y);
        parcel.writeInt(this.z);
        parcel.writeString(this.A.name());
        parcel.writeString(this.B);
        parcel.writeInt(this.C);
        parcel.writeInt(this.D ? 1 : 0);
        parcel.writeString(this.E);
        parcel.writeString(this.F.name());
        parcel.writeInt(this.G ? 1 : 0);
        parcel.writeString(this.H);
    }

    public StatusAction(y7 y7Var, w7 w7Var, String str, String str2, boolean z, String str3, int i, int i2, int i3, int i4, int i5, g6 g6Var, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, n2 n2Var, String str12, int i6, String str13, String str14, int i7, o7 o7Var, String str15, int i8, boolean z2, String str16, v5 v5Var, boolean z3, String str17) {
        y7Var.getClass();
        w7Var.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        g6Var.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        n2Var.getClass();
        str12.getClass();
        str13.getClass();
        str14.getClass();
        o7Var.getClass();
        str15.getClass();
        str16.getClass();
        v5Var.getClass();
        str17.getClass();
        this.a = y7Var;
        this.b = w7Var;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = str3;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = i5;
        this.l = g6Var;
        this.m = str4;
        this.n = str5;
        this.o = str6;
        this.p = str7;
        this.q = str8;
        this.r = str9;
        this.s = str10;
        this.t = str11;
        this.u = n2Var;
        this.v = str12;
        this.w = i6;
        this.x = str13;
        this.y = str14;
        this.z = i7;
        this.A = o7Var;
        this.B = str15;
        this.C = i8;
        this.D = z2;
        this.E = str16;
        this.F = v5Var;
        this.G = z3;
        this.H = str17;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StatusAction(y7 y7Var, w7 w7Var, g6 g6Var, String str, String str2, n2 n2Var, String str3, int i) {
        String str4;
        y7 y7Var2 = (i & 1) != 0 ? y7.UNKNOWN : y7Var;
        String str5 = (i & 4) != 0 ? "" : "-1";
        String str6 = (i & 32) != 0 ? "" : "UNVERIFIED";
        int i2 = (i & 64) != 0 ? -1 : 1900;
        int i3 = (i & 512) != 0 ? -1 : 900;
        g6 g6Var2 = (i & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? g6.UNKNOWN : g6Var;
        String str7 = (i & 4096) != 0 ? "" : str;
        if ((i & 8192) != 0) {
            str4 = "";
        } else {
            str4 = "DHL";
        }
        this(y7Var2, w7Var, str5, "", false, str6, i2, -1, -1, i3, -1, g6Var2, str7, str4, (i & 16384) != 0 ? "" : "1234", (32768 & i) != 0 ? "" : "Large 5 kg", (65536 & i) != 0 ? "" : "Paket 2kg 12x34x56", "", "", (524288 & i) != 0 ? "" : str2, (1048576 & i) != 0 ? n2.UNKNOWN : n2Var, (2097152 & i) != 0 ? "" : str3, (4194304 & i) != 0 ? -1 : 1900, "", "", (i & 33554432) == 0 ? 500 : -1, o7.MANUAL, "", -1, false, "", v5.OPP, false, "");
    }
}
