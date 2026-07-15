package ebk.data.entities.models.gdpr2;

import androidx.camera.camera2.pipe.g1;
import com.amazon.device.ads.DtbConstants;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c {
    public static final b Companion = new b();
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public /* synthetic */ c(String str, String str2, String str3, String str4, int i) {
        if (15 != (i & 15)) {
            z0.j(i, 15, a.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.n.d(this.a, cVar.a) && kotlin.jvm.internal.n.d(this.b, cVar.b) && kotlin.jvm.internal.n.d(this.c, cVar.c) && kotlin.jvm.internal.n.d(this.d, cVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + g1.c(g1.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return androidx.compose.material.c.l(g1.w("Gdpr2ArchiveConsentString(encodedConsentString=", this.a, ", encodedGoogleConsentString=", this.b, ", domain="), this.c, ", device=", this.d, ")");
    }

    public c(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = DtbConstants.NATIVE_OS_NAME;
        this.d = str3;
    }
}
