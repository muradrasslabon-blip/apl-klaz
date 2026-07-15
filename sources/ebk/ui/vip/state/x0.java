package ebk.ui.vip.state;

import androidx.camera.camera2.pipe.g1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x0 {
    public final String a;
    public final String b;
    public final String c;

    public x0(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.a.equals(x0Var.a) && this.b.equals(x0Var.b) && this.c.equals(x0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + g1.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.adapter.b0.d(this.c, ")", g1.w("VipReturnRevocationDocumentsViewState(url=", this.a, ", title=", this.b, ", size="));
    }
}
