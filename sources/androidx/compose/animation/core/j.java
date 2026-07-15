package androidx.compose.animation.core;

import androidx.compose.runtime.o2;
import androidx.compose.runtime.y2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements y2 {
    public final t1 a;
    public final androidx.compose.runtime.b1 b;
    public o c;
    public long d;
    public long e;
    public boolean f;

    public j(t1 t1Var, Object obj, o oVar, long j, long j2, boolean z) {
        o oVarL;
        this.a = t1Var;
        this.b = androidx.compose.runtime.s.I(obj);
        if (oVar != null) {
            oVarL = c.l(oVar);
        } else {
            oVarL = (o) t1Var.a.invoke(obj);
            oVarL.d();
        }
        this.c = oVarL;
        this.d = j;
        this.e = j2;
        this.f = z;
    }

    public final Object b() {
        return this.a.b.invoke(this.c);
    }

    @Override // androidx.compose.runtime.y2
    public final Object getValue() {
        return ((o2) this.b).getValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationState(value=");
        sb.append(((o2) this.b).getValue());
        sb.append(", velocity=");
        sb.append(b());
        sb.append(", isRunning=");
        sb.append(this.f);
        sb.append(", lastFrameTimeNanos=");
        sb.append(this.d);
        sb.append(", finishedTimeNanos=");
        return androidx.camera.camera2.adapter.b0.e(sb, this.e, ')');
    }

    public /* synthetic */ j(t1 t1Var, Object obj, o oVar, int i) {
        this(t1Var, obj, (i & 4) != 0 ? null : oVar, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
