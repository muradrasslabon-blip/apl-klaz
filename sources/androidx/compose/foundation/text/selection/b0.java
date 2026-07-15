package androidx.compose.foundation.text.selection;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {
    public final androidx.compose.ui.text.style.j a;
    public final int b;
    public final long c;

    public b0(androidx.compose.ui.text.style.j jVar, int i, long j) {
        this.a = jVar;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.a == b0Var.a && this.b == b0Var.b && this.c == b0Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + androidx.appcompat.app.s.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo(direction=");
        sb.append(this.a);
        sb.append(", offset=");
        sb.append(this.b);
        sb.append(", selectableId=");
        return androidx.camera.camera2.adapter.b0.e(sb, this.c, ')');
    }
}
