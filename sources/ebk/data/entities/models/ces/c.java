package ebk.data.entities.models.ces;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import com.amazon.device.ads.DtbConstants;
import kotlin.j;
import kotlin.jvm.internal.n;
import kotlin.k;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {
    public static final b Companion = new b();
    public static final kotlin.h[] h = {j.e(k.PUBLICATION, new ebk.data.entities.models.biz_subscription.k(23)), null, null, null, null, null, null};
    public final h a;
    public final String b;
    public final int c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ c(int i, h hVar, String str, int i2, int i3, String str2, String str3, String str4) {
        if (13 != (i & 13)) {
            z0.j(i, 13, a.a.getDescriptor());
            throw null;
        }
        this.a = hVar;
        if ((i & 2) == 0) {
            this.b = DtbConstants.NATIVE_OS_NAME;
        } else {
            this.b = str;
        }
        this.c = i2;
        this.d = i3;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && n.d(this.b, cVar.b) && this.c == cVar.c && this.d == cVar.d && n.d(this.e, cVar.e) && n.d(this.f, cVar.f) && n.d(this.g, cVar.g);
    }

    public final int hashCode() {
        int iC = s.c(this.d, s.c(this.c, g1.c(this.a.hashCode() * 31, 31, this.b), 31), 31);
        String str = this.e;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CESComment(touchpoint=");
        sb.append(this.a);
        sb.append(", platform=");
        sb.append(this.b);
        sb.append(", categoryId=");
        androidx.compose.material.c.v(sb, this.c, ", score=", this.d, ", text=");
        androidx.compose.material.c.A(sb, this.e, ", userType=", this.f, ", userDetails=");
        return b0.d(this.g, ")", sb);
    }

    public c(h hVar, int i, int i2, String str, String str2, String str3, int i3) {
        str2 = (i3 & 32) != 0 ? null : str2;
        str3 = (i3 & 64) != 0 ? null : str3;
        hVar.getClass();
        this.a = hVar;
        this.b = DtbConstants.NATIVE_OS_NAME;
        this.c = i;
        this.d = i2;
        this.e = str;
        this.f = str2;
        this.g = str3;
    }
}
