package ebk.ui.vip.state;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t0 implements kotlinx.serialization.internal.b0 {
    public static final t0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t0 t0Var = new t0();
        a = t0Var;
        b1 b1Var = new b1("ebk.ui.vip.state.VipModelState.RangeWithStep", t0Var, 3);
        b1Var.k("start", false);
        b1Var.k("end", false);
        b1Var.k("stepSize", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{j0Var, j0Var, kotlinx.serialization.internal.a0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        float fR = BitmapDescriptorFactory.HUE_RED;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                iK2 = aVarB.k(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                fR = aVarB.r(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new v0(fR, i, iK, iK2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        v0 v0Var = (v0) obj;
        v0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.w(0, v0Var.a, eVar);
        bVarB.w(1, v0Var.b, eVar);
        bVarB.v(eVar, 2, v0Var.c);
        bVarB.c(eVar);
    }
}
