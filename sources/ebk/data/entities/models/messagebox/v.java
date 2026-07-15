package ebk.data.entities.models.messagebox;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.ad.a8;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class v {
    public final String A;
    public final boolean B;
    public final String C;
    public final String a;
    public final g0 b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final Date l;
    public final u m;
    public final boolean n;
    public final int o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final u1 s;
    public final String t;
    public final String u;
    public final String v;
    public final ebk.data.entities.models.ad.s0 w;
    public final n x;
    public final a8 y;
    public final String z;

    public v(String str, g0 g0Var, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Date date, u uVar, boolean z, int i, boolean z2, boolean z3, boolean z4, u1 u1Var, String str11, String str12, String str13, ebk.data.entities.models.ad.s0 s0Var, n nVar, a8 a8Var, String str14, String str15, boolean z5, String str16) {
        com.adyen.checkout.components.core.internal.data.model.i.u(str, str2, str3, str4, str5);
        com.adyen.checkout.components.core.internal.data.model.i.u(str6, str7, str8, str9, str10);
        date.getClass();
        uVar.getClass();
        str11.getClass();
        str12.getClass();
        str13.getClass();
        s0Var.getClass();
        nVar.getClass();
        a8Var.getClass();
        str14.getClass();
        str15.getClass();
        str16.getClass();
        this.a = str;
        this.b = g0Var;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = date;
        this.m = uVar;
        this.n = z;
        this.o = i;
        this.p = z2;
        this.q = z3;
        this.r = z4;
        this.s = u1Var;
        this.t = str11;
        this.u = str12;
        this.v = str13;
        this.w = s0Var;
        this.x = nVar;
        this.y = a8Var;
        this.z = str14;
        this.A = str15;
        this.B = z5;
        this.C = str16;
    }

    public static v a(v vVar, String str, Date date, boolean z, int i, int i2) {
        String str2 = vVar.a;
        g0 g0Var = vVar.b;
        String str3 = vVar.c;
        String str4 = vVar.d;
        String str5 = vVar.e;
        String str6 = vVar.f;
        String str7 = vVar.g;
        String str8 = vVar.h;
        String str9 = vVar.i;
        String str10 = vVar.j;
        String str11 = (i2 & UserVerificationMethods.USER_VERIFY_ALL) != 0 ? vVar.k : str;
        Date date2 = (i2 & APSEvent.EXCEPTION_LOG_SIZE) != 0 ? vVar.l : date;
        u uVar = vVar.m;
        int i3 = (i2 & 16384) != 0 ? vVar.o : i;
        boolean z2 = vVar.p;
        boolean z3 = vVar.q;
        boolean z4 = vVar.r;
        u1 u1Var = vVar.s;
        String str12 = vVar.t;
        String str13 = vVar.u;
        String str14 = vVar.v;
        ebk.data.entities.models.ad.s0 s0Var = vVar.w;
        n nVar = vVar.x;
        a8 a8Var = vVar.y;
        String str15 = vVar.z;
        String str16 = vVar.A;
        boolean z5 = vVar.B;
        String str17 = vVar.C;
        vVar.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        com.adyen.checkout.components.core.internal.data.model.i.u(str6, str7, str8, str9, str10);
        str11.getClass();
        date2.getClass();
        uVar.getClass();
        str12.getClass();
        str13.getClass();
        str14.getClass();
        s0Var.getClass();
        nVar.getClass();
        a8Var.getClass();
        str15.getClass();
        str16.getClass();
        str17.getClass();
        return new v(str2, g0Var, str3, str4, str5, str6, str7, str8, str9, str10, str11, date2, uVar, z, i3, z2, z3, z4, u1Var, str12, str13, str14, s0Var, nVar, a8Var, str15, str16, z5, str17);
    }

    public final String b() {
        return g0.Seller == this.b ? this.e : this.i;
    }

    public final String c() {
        return g0.Seller == this.b ? this.c : this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.n.d(this.a, vVar.a) && this.b == vVar.b && kotlin.jvm.internal.n.d(this.c, vVar.c) && kotlin.jvm.internal.n.d(this.d, vVar.d) && kotlin.jvm.internal.n.d(this.e, vVar.e) && kotlin.jvm.internal.n.d(this.f, vVar.f) && kotlin.jvm.internal.n.d(this.g, vVar.g) && kotlin.jvm.internal.n.d(this.h, vVar.h) && kotlin.jvm.internal.n.d(this.i, vVar.i) && kotlin.jvm.internal.n.d(this.j, vVar.j) && kotlin.jvm.internal.n.d(this.k, vVar.k) && kotlin.jvm.internal.n.d(this.l, vVar.l) && this.m == vVar.m && this.n == vVar.n && this.o == vVar.o && this.p == vVar.p && this.q == vVar.q && this.r == vVar.r && kotlin.jvm.internal.n.d(this.s, vVar.s) && kotlin.jvm.internal.n.d(this.t, vVar.t) && kotlin.jvm.internal.n.d(this.u, vVar.u) && kotlin.jvm.internal.n.d(this.v, vVar.v) && this.w == vVar.w && this.x == vVar.x && this.y == vVar.y && kotlin.jvm.internal.n.d(this.z, vVar.z) && kotlin.jvm.internal.n.d(this.A, vVar.A) && this.B == vVar.B && kotlin.jvm.internal.n.d(this.C, vVar.C);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        g0 g0Var = this.b;
        int iE = androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.appcompat.app.s.c(this.o, androidx.appcompat.app.s.e((this.m.hashCode() + ((this.l.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c((iHashCode + (g0Var == null ? 0 : g0Var.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k)) * 31)) * 31, 31, this.n), 31), 31, this.p), 31, this.q), 31, this.r);
        u1 u1Var = this.s;
        return this.C.hashCode() + androidx.appcompat.app.s.e(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c((this.y.hashCode() + ((this.x.hashCode() + ((this.w.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c((iE + (u1Var != null ? u1Var.hashCode() : 0)) * 31, 31, this.t), 31, this.u), 31, this.v)) * 31)) * 31)) * 31, 31, this.z), 31, this.A), 31, this.B);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConversationOverview(conversationId=");
        sb.append(this.a);
        sb.append(", role=");
        sb.append(this.b);
        sb.append(", buyerUserId=");
        androidx.compose.material.c.A(sb, this.c, ", buyerUserIdHash=", this.d, ", buyerName=");
        androidx.compose.material.c.A(sb, this.e, ", buyerInitials=", this.f, ", sellerUserId=");
        androidx.compose.material.c.A(sb, this.g, ", sellerUserIdHash=", this.h, ", sellerName=");
        androidx.compose.material.c.A(sb, this.i, ", sellerInitials=", this.j, ", textShortTrimmed=");
        sb.append(this.k);
        sb.append(", receivedDate=");
        sb.append(this.l);
        sb.append(", boundness=");
        sb.append(this.m);
        sb.append(", isUnread=");
        sb.append(this.n);
        sb.append(", unreadMessagesCount=");
        com.adyen.checkout.components.core.internal.data.model.i.x(sb, this.o, ", flaggingEnabled=", this.p, ", isRatingPossible=");
        com.adyen.checkout.components.core.internal.data.model.i.C(sb, this.q, ", isRatingTransactionPossible=", this.r, ", userReputation=");
        sb.append(this.s);
        sb.append(", adId=");
        sb.append(this.t);
        sb.append(", adTitle=");
        androidx.compose.material.c.A(sb, this.u, ", adImage=", this.v, ", adStatus=");
        sb.append(this.w);
        sb.append(", adType=");
        sb.append(this.x);
        sb.append(", adPriceType=");
        sb.append(this.y);
        sb.append(", adL1CategoryId=");
        sb.append(this.z);
        sb.append(", adL2CategoryId=");
        androidx.room.coroutines.f.z(this.A, ", userActionRequired=", ", actionPrefix=", sb, this.B);
        return androidx.camera.camera2.adapter.b0.d(this.C, ")", sb);
    }
}
