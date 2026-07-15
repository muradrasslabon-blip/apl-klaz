package androidx.camera.video;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final j0 a;
    public final a b;
    public final int c;

    public k(j0 j0Var, a aVar, int i) {
        j0Var.getClass();
        aVar.getClass();
        this.a = j0Var;
        this.b = aVar;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.n.d(this.a, kVar.a) && kotlin.jvm.internal.n.d(this.b, kVar.b) && this.c == kVar.c;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Integer.valueOf(this.c));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaSpec{videoSpec=");
        sb.append(this.a);
        sb.append(", audioSpec=");
        sb.append(this.b);
        sb.append(", outputFormat=");
        return androidx.appcompat.app.s.u(sb, this.c, '}');
    }
}
