package ebk.ui.payment.shipping_label.qr_code.state;

import androidx.camera.camera2.adapter.b0;
import androidx.camera.camera2.pipe.g1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public final byte[] a;
    public final String b;
    public final String c;

    public c(String str, byte[] bArr) {
        bArr.getClass();
        this.a = bArr;
        this.b = str;
        this.c = "application/pdf";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!c.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        c cVar = (c) obj;
        return Arrays.equals(this.a, cVar.a) && this.b.equals(cVar.b) && this.c.equals(cVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g1.c(Arrays.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return b0.d(this.c, ")", g1.w("QrCodeSavePdfData(pdfData=", Arrays.toString(this.a), ", displayName=", this.b, ", mimeType="));
    }
}
