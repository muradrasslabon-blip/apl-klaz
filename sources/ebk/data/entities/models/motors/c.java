package ebk.data.entities.models.motors;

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
    public final boolean c;

    public /* synthetic */ c(String str, int i, String str2, boolean z) {
        if (1 != (i & 1)) {
            z0.j(i, 1, a.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = "ANDROID";
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = true;
        } else {
            this.c = z;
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
        return n.d(this.a, cVar.a) && n.d(this.b, cVar.b) && this.c == cVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return s.y(g1.w("CallTrackingRequest(mobileDeAdId=", this.a, ", channel=", this.b, ", onClick="), this.c, ")");
    }

    public c(String str) {
        str.getClass();
        this.a = str;
        this.b = "ANDROID";
        this.c = true;
    }
}
