package ebk.data.entities.models.messagebox;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.payment.g6;
import ebk.data.entities.models.payment.n2;
import ebk.data.entities.models.payment.o7;
import ebk.data.entities.models.payment.v5;
import ebk.data.entities.models.payment.w7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s0 {
    public static final r0 Companion = new r0();
    public static final kotlin.h[] O;
    public final String A;
    public final String B;
    public final String C;
    public final o7 D;
    public final int E;
    public final boolean F;
    public final String G;
    public final int H;
    public final boolean I;
    public final String J;
    public final String K;
    public final String L;
    public final v5 M;
    public final boolean N;
    public final u0 a;
    public final w7 b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final boolean t;
    public final n2 u;
    public final int v;
    public final g6 w;
    public final String x;
    public final int y;
    public final boolean z;

    static {
        kotlin.k kVar = kotlin.k.PUBLICATION;
        O = new kotlin.h[]{kotlin.j.e(kVar, new a(8)), kotlin.j.e(kVar, new a(9)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, kotlin.j.e(kVar, new a(10)), null, kotlin.j.e(kVar, new a(11)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, kotlin.j.e(kVar, new a(12)), null};
    }

    public /* synthetic */ s0(int i, int i2, u0 u0Var, w7 w7Var, int i3, int i4, int i5, String str, String str2, int i6, int i7, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, n2 n2Var, int i8, g6 g6Var, String str13, int i9, boolean z2, String str14, String str15, String str16, o7 o7Var, int i10, boolean z3, String str17, int i11, boolean z4, String str18, String str19, String str20, v5 v5Var, boolean z5) {
        this.a = (i & 1) == 0 ? u0.UNKNOWN : u0Var;
        if ((i & 2) == 0) {
            this.b = w7.UNKNOWN;
        } else {
            this.b = w7Var;
        }
        if ((i & 4) == 0) {
            this.c = -1;
        } else {
            this.c = i3;
        }
        if ((i & 8) == 0) {
            this.d = -1;
        } else {
            this.d = i4;
        }
        if ((i & 16) == 0) {
            this.e = 0;
        } else {
            this.e = i5;
        }
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str;
        }
        if ((i & 64) == 0) {
            this.g = "";
        } else {
            this.g = str2;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            this.h = 0;
        } else {
            this.h = i6;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            this.i = 0;
        } else {
            this.i = i7;
        }
        if ((i & 512) == 0) {
            this.j = "";
        } else {
            this.j = str3;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            this.k = "";
        } else {
            this.k = str4;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            this.l = "";
        } else {
            this.l = str5;
        }
        if ((i & 4096) == 0) {
            this.m = "";
        } else {
            this.m = str6;
        }
        if ((i & 8192) == 0) {
            this.n = "";
        } else {
            this.n = str7;
        }
        if ((i & 16384) == 0) {
            this.o = "";
        } else {
            this.o = str8;
        }
        if ((32768 & i) == 0) {
            this.p = "";
        } else {
            this.p = str9;
        }
        if ((65536 & i) == 0) {
            this.q = "";
        } else {
            this.q = str10;
        }
        if ((131072 & i) == 0) {
            this.r = "";
        } else {
            this.r = str11;
        }
        if ((262144 & i) == 0) {
            this.s = "";
        } else {
            this.s = str12;
        }
        if ((524288 & i) == 0) {
            this.t = false;
        } else {
            this.t = z;
        }
        this.u = (1048576 & i) == 0 ? n2.UNKNOWN : n2Var;
        if ((2097152 & i) == 0) {
            this.v = -1;
        } else {
            this.v = i8;
        }
        this.w = (4194304 & i) == 0 ? g6.UNKNOWN : g6Var;
        if ((8388608 & i) == 0) {
            this.x = "";
        } else {
            this.x = str13;
        }
        if ((16777216 & i) == 0) {
            this.y = -1;
        } else {
            this.y = i9;
        }
        if ((33554432 & i) == 0) {
            this.z = false;
        } else {
            this.z = z2;
        }
        if ((67108864 & i) == 0) {
            this.A = "";
        } else {
            this.A = str14;
        }
        if ((134217728 & i) == 0) {
            this.B = "";
        } else {
            this.B = str15;
        }
        if ((268435456 & i) == 0) {
            this.C = "";
        } else {
            this.C = str16;
        }
        this.D = (536870912 & i) == 0 ? o7.MANUAL : o7Var;
        if ((1073741824 & i) == 0) {
            this.E = 0;
        } else {
            this.E = i10;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.F = false;
        } else {
            this.F = z3;
        }
        if ((i2 & 1) == 0) {
            this.G = "";
        } else {
            this.G = str17;
        }
        if ((i2 & 2) == 0) {
            this.H = 0;
        } else {
            this.H = i11;
        }
        if ((i2 & 4) == 0) {
            this.I = false;
        } else {
            this.I = z4;
        }
        if ((i2 & 8) == 0) {
            this.J = "";
        } else {
            this.J = str18;
        }
        if ((i2 & 16) == 0) {
            this.K = "";
        } else {
            this.K = str19;
        }
        if ((i2 & 32) == 0) {
            this.L = "";
        } else {
            this.L = str20;
        }
        this.M = (i2 & 64) == 0 ? v5.OPP : v5Var;
        if ((i2 & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            this.N = false;
        } else {
            this.N = z5;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.a == s0Var.a && this.b == s0Var.b && this.c == s0Var.c && this.d == s0Var.d && this.e == s0Var.e && kotlin.jvm.internal.n.d(this.f, s0Var.f) && kotlin.jvm.internal.n.d(this.g, s0Var.g) && this.h == s0Var.h && this.i == s0Var.i && kotlin.jvm.internal.n.d(this.j, s0Var.j) && kotlin.jvm.internal.n.d(this.k, s0Var.k) && kotlin.jvm.internal.n.d(this.l, s0Var.l) && kotlin.jvm.internal.n.d(this.m, s0Var.m) && kotlin.jvm.internal.n.d(this.n, s0Var.n) && kotlin.jvm.internal.n.d(this.o, s0Var.o) && kotlin.jvm.internal.n.d(this.p, s0Var.p) && kotlin.jvm.internal.n.d(this.q, s0Var.q) && kotlin.jvm.internal.n.d(this.r, s0Var.r) && kotlin.jvm.internal.n.d(this.s, s0Var.s) && this.t == s0Var.t && this.u == s0Var.u && this.v == s0Var.v && this.w == s0Var.w && kotlin.jvm.internal.n.d(this.x, s0Var.x) && this.y == s0Var.y && this.z == s0Var.z && kotlin.jvm.internal.n.d(this.A, s0Var.A) && kotlin.jvm.internal.n.d(this.B, s0Var.B) && kotlin.jvm.internal.n.d(this.C, s0Var.C) && this.D == s0Var.D && this.E == s0Var.E && this.F == s0Var.F && kotlin.jvm.internal.n.d(this.G, s0Var.G) && this.H == s0Var.H && this.I == s0Var.I && kotlin.jvm.internal.n.d(this.J, s0Var.J) && kotlin.jvm.internal.n.d(this.K, s0Var.K) && kotlin.jvm.internal.n.d(this.L, s0Var.L) && this.M == s0Var.M && this.N == s0Var.N;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.N) + ((this.M.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.H, androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.E, (this.D.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.y, androidx.camera.camera2.pipe.g1.c((this.w.hashCode() + androidx.appcompat.app.s.c(this.v, (this.u.hashCode() + androidx.appcompat.app.s.e(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.c(this.i, androidx.appcompat.app.s.c(this.h, androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.c(this.e, androidx.appcompat.app.s.c(this.d, androidx.appcompat.app.s.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31), 31, this.f), 31, this.g), 31), 31), 31, this.j), 31, this.k), 31, this.l), 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q), 31, this.r), 31, this.s), 31, this.t)) * 31, 31)) * 31, 31, this.x), 31), 31, this.z), 31, this.A), 31, this.B), 31, this.C)) * 31, 31), 31, this.F), 31, this.G), 31), 31, this.I), 31, this.J), 31, this.K), 31, this.L)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessageAction(actionType=");
        sb.append(this.a);
        sb.append(", variant=");
        sb.append(this.b);
        sb.append(", buyerFeeInEuroCent=");
        androidx.compose.material.c.v(sb, this.c, ", buyerTotalInEuroCent=", this.d, ", totalInEuroCent=");
        com.adyen.checkout.components.core.internal.data.model.i.w(sb, this.e, ", paymentId=", this.f, ", offerId=");
        androidx.compose.material.c.w(sb, this.h, this.g, ", offeredPriceInEuroCent=", ", itemPriceInEuroCent=");
        com.adyen.checkout.components.core.internal.data.model.i.w(sb, this.i, ", shippingAddressAsString=", this.j, ", carrierName=");
        androidx.compose.material.c.A(sb, this.k, ", trackingNumber=", this.l, ", verificationState=");
        androidx.compose.material.c.A(sb, this.m, ", ticketUrl=", this.n, ", redirectUrl=");
        androidx.compose.material.c.A(sb, this.o, ", oppTermsAndConditionsVersion=", this.p, ", termsAndConditionsChangeInfo=");
        androidx.compose.material.c.A(sb, this.q, ", ctaText=", this.r, ", surveyHint=");
        androidx.room.coroutines.f.z(this.s, ", importantSurvey=", ", paymentMethod=", sb, this.t);
        sb.append(this.u);
        sb.append(", shippingCostInEuroCent=");
        sb.append(this.v);
        sb.append(", shippingType=");
        sb.append(this.w);
        sb.append(", carrierId=");
        sb.append(this.x);
        sb.append(", sellerTotalInEuroCent=");
        com.adyen.checkout.components.core.internal.data.model.i.x(sb, this.y, ", labelGeneratingPossible=", this.z, ", qrCodeUrl=");
        androidx.compose.material.c.A(sb, this.A, ", shippingOptionName=", this.B, ", shippingOptionDescription=");
        sb.append(this.C);
        sb.append(", shippingPaymentFlow=");
        sb.append(this.D);
        sb.append(", liabilityLimitInEuroCent=");
        com.adyen.checkout.components.core.internal.data.model.i.x(sb, this.E, ", openInAppBrowser=", this.F, ", url=");
        androidx.compose.material.c.w(sb, this.H, this.G, ", buyNowExpirationPeriodInHours=", ", counterOfferEnabled=");
        com.adyen.checkout.components.core.internal.data.model.i.v(", transactionId=", this.J, ", negotiationId=", sb, this.I);
        androidx.compose.material.c.A(sb, this.K, ", disputeId=", this.L, ", paymentServiceProviderType=");
        sb.append(this.M);
        sb.append(", hasBeenProvidedToOtherPsp=");
        sb.append(this.N);
        sb.append(")");
        return sb.toString();
    }

    public s0(u0 u0Var) {
        w7 w7Var = w7.UNKNOWN;
        n2 n2Var = n2.UNKNOWN;
        g6 g6Var = g6.UNKNOWN;
        o7 o7Var = o7.MANUAL;
        v5 v5Var = v5.OPP;
        u0Var.getClass();
        w7Var.getClass();
        n2Var.getClass();
        g6Var.getClass();
        o7Var.getClass();
        v5Var.getClass();
        this.a = u0Var;
        this.b = w7Var;
        this.c = -1;
        this.d = -1;
        this.e = 0;
        this.f = "";
        this.g = "";
        this.h = 0;
        this.i = 0;
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.t = false;
        this.u = n2Var;
        this.v = -1;
        this.w = g6Var;
        this.x = "";
        this.y = -1;
        this.z = false;
        this.A = "";
        this.B = "";
        this.C = "";
        this.D = o7Var;
        this.E = 0;
        this.F = false;
        this.G = "";
        this.H = 0;
        this.I = false;
        this.J = "";
        this.K = "";
        this.L = "";
        this.M = v5Var;
        this.N = false;
    }
}
