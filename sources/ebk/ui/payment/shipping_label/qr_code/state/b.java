package ebk.ui.payment.shipping_label.qr_code.state;

import android.graphics.Bitmap;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final Bitmap a;
    public final String b;

    public b(String str, Bitmap bitmap) {
        this.a = bitmap;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return n.d(this.a, bVar.a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return ((this.b.hashCode() + ((this.a == null ? 0 : r0.hashCode()) * 31)) * 31) - 1487394660;
    }

    public final String toString() {
        return "QrCodeSaveImageData(bitmap=" + this.a + ", displayName=" + this.b + ", mimeType=image/jpeg)";
    }
}
