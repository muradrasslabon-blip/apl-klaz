package ebk.ui.payment.kyc.kyc_identity.composables;

import android.net.Uri;
import androidx.appcompat.app.s;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o {
    public final String a;
    public final Uri b;
    public final ebk.ui.payment.kyc.bottom_sheet.composables.c c;
    public final int d;
    public final int e;

    public o(String str, Uri uri, ebk.ui.payment.kyc.bottom_sheet.composables.c cVar, int i, int i2) {
        uri.getClass();
        cVar.getClass();
        this.a = str;
        this.b = uri;
        this.c = cVar;
        this.d = i;
        this.e = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.a.equals(oVar.a) && kotlin.jvm.internal.n.d(this.b, oVar.b) && this.c == oVar.c && this.d == oVar.d && this.e == oVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + s.c(this.d, (this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UploadableImage(label=");
        sb.append(this.a);
        sb.append(", imageUri=");
        sb.append(this.b);
        sb.append(", imageType=");
        sb.append(this.c);
        sb.append(", index=");
        sb.append(this.d);
        sb.append(", count=");
        return s.n(this.e, ")", sb);
    }
}
