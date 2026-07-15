package ebk.ui.search2.srp.entities;

import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c0 implements kotlinx.serialization.internal.b0 {
    public static final c0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c0 c0Var = new c0();
        a = c0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.search2.srp.entities.SRPPosterTypeOption", c0Var, 3);
        b1Var.k("type", false);
        b1Var.k("titleResId", false);
        b1Var.k("trackingValue", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{e0.d[0].getValue(), kotlinx.serialization.internal.j0.a, o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = e0.d;
        boolean z = true;
        int i = 0;
        int iK = 0;
        b0 b0Var = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                b0Var = (b0) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), b0Var);
                i |= 1;
            } else if (iN == 1) {
                iK = aVarB.k(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new e0(i, b0Var, iK, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        e0 e0Var = (e0) obj;
        e0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, (kotlinx.serialization.b) e0.d[0].getValue(), e0Var.a);
        bVarB.w(1, e0Var.b, eVar);
        bVarB.B(eVar, 2, e0Var.c);
        bVarB.c(eVar);
    }
}
