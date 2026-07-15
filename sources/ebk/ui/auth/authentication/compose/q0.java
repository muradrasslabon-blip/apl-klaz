package ebk.ui.auth.authentication.compose;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 {
    public final int a;
    public final float b;
    public final float c;

    public q0(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.a == q0Var.a && Float.compare(this.b, q0Var.b) == 0 && androidx.compose.ui.unit.f.b(this.c, q0Var.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + androidx.appcompat.app.s.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String strC = androidx.compose.ui.unit.f.c(this.c);
        StringBuilder sb = new StringBuilder("TransitionPage(pageIndex=");
        sb.append(this.a);
        sb.append(", translationX=");
        sb.append(this.b);
        sb.append(", translationY=");
        return androidx.camera.camera2.adapter.b0.d(strC, ")", sb);
    }
}
