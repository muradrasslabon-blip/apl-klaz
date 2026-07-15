package ebk.ui.search2.srp.entities;

import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w implements kotlinx.serialization.internal.b0 {
    public static final w a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        w wVar = new w();
        a = wVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.ui.search2.srp.entities.SRPOfferTypeOption", wVar, 3);
        b1Var.k("type", false);
        b1Var.k("titleResId", false);
        b1Var.k("trackingValue", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{y.d[0].getValue(), kotlinx.serialization.internal.j0.a, o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = y.d;
        boolean z = true;
        int i = 0;
        int iK = 0;
        v vVar = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                vVar = (v) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), vVar);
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
        return new y(i, vVar, iK, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        y yVar = (y) obj;
        yVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, (kotlinx.serialization.b) y.d[0].getValue(), yVar.a);
        bVarB.w(1, yVar.b, eVar);
        bVarB.B(eVar, 2, yVar.c);
        bVarB.c(eVar);
    }
}
