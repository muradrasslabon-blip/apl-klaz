package ebk.data.entities.models;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.ad.k7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g1 {
    public static final f1 Companion = new f1();
    public static final kotlin.h[] m = {null, null, null, null, null, null, null, null, kotlin.j.e(kotlin.k.PUBLICATION, new ebk.core.service_locator.j(28)), null, null, null};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final k7 i;
    public final boolean j;
    public final String k;
    public final int l;

    public /* synthetic */ g1(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, k7 k7Var, boolean z, String str9, int i2) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str4;
        }
        if ((i & 16) == 0) {
            this.e = "";
        } else {
            this.e = str5;
        }
        if ((i & 32) == 0) {
            this.f = "";
        } else {
            this.f = str6;
        }
        if ((i & 64) == 0) {
            this.g = "";
        } else {
            this.g = str7;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            this.h = "";
        } else {
            this.h = str8;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            this.i = k7.PRIVATE;
        } else {
            this.i = k7Var;
        }
        if ((i & 512) == 0) {
            this.j = false;
        } else {
            this.j = z;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            this.k = "";
        } else {
            this.k = str9;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            this.l = 0;
        } else {
            this.l = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return kotlin.jvm.internal.n.d(this.a, g1Var.a) && kotlin.jvm.internal.n.d(this.b, g1Var.b) && kotlin.jvm.internal.n.d(this.c, g1Var.c) && kotlin.jvm.internal.n.d(this.d, g1Var.d) && kotlin.jvm.internal.n.d(this.e, g1Var.e) && kotlin.jvm.internal.n.d(this.f, g1Var.f) && kotlin.jvm.internal.n.d(this.g, g1Var.g) && kotlin.jvm.internal.n.d(this.h, g1Var.h) && this.i == g1Var.i && this.j == g1Var.j && kotlin.jvm.internal.n.d(this.k, g1Var.k) && this.l == g1Var.l;
    }

    public final int hashCode() {
        return Integer.hashCode(this.l) + androidx.camera.camera2.pipe.g1.c(androidx.appcompat.app.s.e((this.i.hashCode() + androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(androidx.camera.camera2.pipe.g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31, 31, this.j), 31, this.k);
    }

    public final String toString() {
        StringBuilder sbW = androidx.camera.camera2.pipe.g1.w("FollowedUser(userId=", this.a, ", contactName=", this.b, ", contactNameInitials=");
        androidx.compose.material.c.A(sbW, this.c, ", locationName=", this.d, ", storeId=");
        androidx.compose.material.c.A(sbW, this.e, ", storeName=", this.f, ", storeLogoUrl=");
        androidx.compose.material.c.A(sbW, this.g, ", userSinceDateTime=", this.h, ", posterType=");
        sbW.append(this.i);
        sbW.append(", visited=");
        sbW.append(this.j);
        sbW.append(", lastVisitDate=");
        sbW.append(this.k);
        sbW.append(", adsCount=");
        sbW.append(this.l);
        sbW.append(")");
        return sbW.toString();
    }

    public g1(String str, String str2, int i, int i2) {
        k7 k7Var = k7.PRIVATE;
        str.getClass();
        str2.getClass();
        k7Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = k7Var;
        this.j = false;
        this.k = "";
        this.l = i;
    }
}
