package androidx.compose.animation;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class m1 {
    public final float a;
    public final long b;
    public final androidx.compose.animation.core.y c;

    public m1(float f, long j, androidx.compose.animation.core.y yVar) {
        this.a = f;
        this.b = j;
        this.c = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return Float.compare(this.a, m1Var.a) == 0 && androidx.compose.ui.graphics.w0.a(this.b, m1Var.b) && this.c.equals(m1Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        int i = androidx.compose.ui.graphics.w0.c;
        return this.c.hashCode() + androidx.camera.camera2.pipe.g1.a(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ((Object) androidx.compose.ui.graphics.w0.b(this.b)) + ", animationSpec=" + this.c + ')';
    }
}
