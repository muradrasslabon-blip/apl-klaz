package com.adyen.checkout.components.core.internal.analytics;

import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements g {
    public final String a;
    public final long b;
    public final boolean c;
    public final String d;
    public final e e;
    public final String f;
    public final String g;
    public final String h;

    public f(String str, e eVar, String str2, String str3, String str4, int i) {
        String strK = androidx.room.coroutines.f.k();
        long time = new Date().getTime();
        str2 = (i & 32) != 0 ? null : str2;
        str3 = (i & 64) != 0 ? null : str3;
        str4 = (i & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0 ? null : str4;
        this.a = strK;
        this.b = time;
        this.c = true;
        this.d = str;
        this.e = eVar;
        this.f = str2;
        this.g = str3;
        this.h = str4;
    }

    @Override // com.adyen.checkout.components.core.internal.analytics.g
    public final boolean a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return kotlin.jvm.internal.n.d(this.a, fVar.a) && this.b == fVar.b && this.c == fVar.c && kotlin.jvm.internal.n.d(this.d, fVar.d) && this.e == fVar.e && kotlin.jvm.internal.n.d(this.f, fVar.f) && kotlin.jvm.internal.n.d(this.g, fVar.g) && kotlin.jvm.internal.n.d(this.h, fVar.h);
    }

    public final int hashCode() {
        int iC = g1.c(s.e(g1.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
        e eVar = this.e;
        int iHashCode = (iC + (eVar == null ? 0 : eVar.hashCode())) * 31;
        String str = this.f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 961;
        String str3 = this.h;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Log(id=");
        sb.append(this.a);
        sb.append(", timestamp=");
        sb.append(this.b);
        sb.append(", shouldForceSend=");
        sb.append(this.c);
        sb.append(", component=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", subType=");
        sb.append(this.f);
        androidx.compose.material.c.A(sb, ", result=", this.g, ", target=null, message=", this.h);
        sb.append(")");
        return sb.toString();
    }
}
