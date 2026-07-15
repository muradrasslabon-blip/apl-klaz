package ebk.ui.payment.status2.sections.status;

import androidx.appcompat.app.s;
import androidx.camera.camera2.adapter.b0;
import ebk.design.compose.components.icons.KdsIconography;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public final String a;
    public final KdsIconography.DrawableRes b;
    public final String c;

    public f(KdsIconography.DrawableRes drawableRes, String str, String str2) {
        str2.getClass();
        this.a = str;
        this.b = drawableRes;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.a.equals(fVar.a) && this.b.equals(fVar.b) && n.d(this.c, fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + s.c(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Heading(total=");
        sb.append(this.a);
        sb.append(", additionalInformationIcon=");
        sb.append(this.b);
        sb.append(", additionalInformation=");
        return b0.d(this.c, ")", sb);
    }
}
