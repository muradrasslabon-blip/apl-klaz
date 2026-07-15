package ebk.data.mobile_health_metrics;

import android.os.Build;
import androidx.appcompat.app.s;
import androidx.camera.camera2.pipe.g1;
import kotlin.jvm.internal.n;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@g
public final class c {
    public static final b Companion = new b();
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final boolean e;
    public final String f;

    public /* synthetic */ c(String str, String str2, String str3, int i, String str4, int i2, boolean z) {
        if (63 != (i & 63)) {
            z0.j(i, 63, a.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i2;
        this.e = z;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return n.d(this.a, cVar.a) && n.d(this.b, cVar.b) && n.d(this.c, cVar.c) && this.d == cVar.d && this.e == cVar.e && n.d(this.f, cVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + s.e(s.c(this.d, g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("HealthPingStartupRequest(appVersion=", this.a, ", deviceType=", this.b, ", deviceBrand=");
        androidx.compose.material.c.w(sbW, this.d, this.c, ", androidApiVersion=", ", isLoggedIn=");
        sbW.append(this.e);
        sbW.append(", consent=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }

    public c(int i, String str, String str2, String str3, boolean z) {
        String str4 = Build.MANUFACTURER;
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str4;
        this.d = i;
        this.e = z;
        this.f = str3;
    }
}
