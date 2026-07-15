package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 extends s {
    public org.bouncycastle.jcajce.util.a a;
    public long b = 9205357640488583168L;

    @Override // androidx.compose.ui.graphics.s
    public final void a(float f, long j, androidx.camera.camera2.pipe.graph.x xVar) {
        Paint paint = (Paint) xVar.d;
        org.bouncycastle.jcajce.util.a aVar = this.a;
        if (aVar == null || !androidx.compose.ui.geometry.e.a(this.b, j)) {
            if (androidx.compose.ui.geometry.e.e(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                aVar = null;
            } else {
                aVar = this.a;
                if (aVar == null) {
                    aVar = new org.bouncycastle.jcajce.util.a(7, false);
                    this.a = aVar;
                }
                aVar.b = b(j);
                this.a = aVar;
                this.b = j;
            }
        }
        long jC = d0.c(paint.getColor());
        long j2 = w.b;
        if (!w.c(jC, j2)) {
            xVar.R(j2);
        }
        if (!kotlin.jvm.internal.n.d((Shader) xVar.e, aVar != null ? (Shader) aVar.b : null)) {
            xVar.V(aVar != null ? (Shader) aVar.b : null);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        xVar.P(f);
    }

    public abstract Shader b(long j);
}
