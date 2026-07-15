package ebk.data.entities.models.notification_center;

import androidx.camera.camera2.pipe.g1;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {
    public static final b Companion = new b();
    public final String a;
    public final String b;
    public final double c;
    public final boolean d;
    public final boolean e;
    public final b0 f;

    public /* synthetic */ c(int i, String str, String str2, double d, boolean z, boolean z2, b0 b0Var) {
        if (3 != (i & 3)) {
            z0.j(i, 3, a.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = 0.0d;
        } else {
            this.c = d;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
        if ((i & 16) == 0) {
            this.e = true;
        } else {
            this.e = z2;
        }
        if ((i & 32) == 0) {
            this.f = new b0();
        } else {
            this.f = b0Var;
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
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && kotlin.jvm.internal.n.d(this.b, cVar.b) && Double.compare(this.c, cVar.c) == 0 && this.d == cVar.d && this.e == cVar.e && kotlin.jvm.internal.n.d(this.f, cVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + androidx.appcompat.app.s.e(androidx.appcompat.app.s.e(androidx.compose.material.c.b(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = g1.w("Notification(id=", this.a, ", notificationType=", this.b, ", timestamp=");
        sbW.append(this.c);
        sbW.append(", read=");
        sbW.append(this.d);
        sbW.append(", seen=");
        sbW.append(this.e);
        sbW.append(", data=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }

    public c(String str, String str2, double d, boolean z, boolean z2, b0 b0Var) {
        str.getClass();
        str2.getClass();
        b0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = z;
        this.e = z2;
        this.f = b0Var;
    }
}
