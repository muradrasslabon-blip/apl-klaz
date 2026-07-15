package androidx.compose.animation.core;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {
    public final Float a;
    public v b;

    public i0(Float f, v vVar) {
        this.a = f;
        this.b = vVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return i0Var.a.equals(this.a) && kotlin.jvm.internal.n.d(i0Var.b, this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + androidx.appcompat.app.s.c(0, this.a.hashCode() * 31, 31);
    }
}
