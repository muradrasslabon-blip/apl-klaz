package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.o2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {
    public final androidx.compose.runtime.collection.b a = new androidx.compose.runtime.collection.b(new f0[16], 0);
    public final androidx.compose.runtime.b1 b = androidx.compose.runtime.s.I(Boolean.FALSE);
    public long c = Long.MIN_VALUE;
    public final androidx.compose.runtime.b1 d = androidx.compose.runtime.s.I(Boolean.TRUE);

    public h0(String str) {
    }

    public final void a(Composer composer, int i) {
        androidx.compose.runtime.r rVar = (androidx.compose.runtime.r) composer;
        rVar.h0(-318043801);
        int i2 = (rVar.i(this) ? 4 : 2) | i;
        int i3 = 0;
        if (rVar.W(i2 & 1, (i2 & 3) != 2)) {
            Object objR = rVar.R();
            Continuation continuation = null;
            androidx.compose.runtime.g gVar = androidx.compose.runtime.m.a;
            if (objR == gVar) {
                objR = androidx.compose.runtime.s.I(null);
                rVar.p0(objR);
            }
            androidx.compose.runtime.b1 b1Var = (androidx.compose.runtime.b1) objR;
            if (((Boolean) ((o2) this.d).getValue()).booleanValue() || ((Boolean) ((o2) this.b).getValue()).booleanValue()) {
                rVar.f0(-144841960);
                boolean zI = rVar.i(this);
                Object objR2 = rVar.R();
                if (zI || objR2 == gVar) {
                    objR2 = new androidx.camera.camera2.impl.k0(b1Var, this, continuation, 6);
                    rVar.p0(objR2);
                }
                androidx.compose.runtime.s.f(rVar, this, (Function2) objR2);
            } else {
                rVar.f0(-151918981);
            }
            rVar.r(false);
        } else {
            rVar.Z();
        }
        androidx.compose.runtime.p1 p1VarV = rVar.v();
        if (p1VarV != null) {
            p1VarV.d = new e0(this, i, i3);
        }
    }
}
