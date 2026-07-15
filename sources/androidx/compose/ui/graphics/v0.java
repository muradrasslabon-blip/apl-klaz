package androidx.compose.ui.graphics;

import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends s {
    public final long a;

    public v0(long j) {
        this.a = j;
    }

    @Override // androidx.compose.ui.graphics.s
    public final void a(float f, long j, androidx.camera.camera2.pipe.graph.x xVar) {
        xVar.P(1.0f);
        long jB = this.a;
        if (f != 1.0f) {
            jB = w.b(jB, w.d(jB) * f);
        }
        xVar.R(jB);
        if (((Shader) xVar.e) != null) {
            xVar.V(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v0) {
            return w.c(this.a, ((v0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i = w.k;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) w.i(this.a)) + ')';
    }
}
