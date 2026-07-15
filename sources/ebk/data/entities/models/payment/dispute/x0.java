package ebk.data.entities.models.payment.dispute;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x0 implements kotlinx.serialization.internal.b0 {
    public static final x0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x0 x0Var = new x0();
        a = x0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.DrcDisputeTimelineResponse.DrcTimelineAdInfo", x0Var, 2);
        b1Var.k("adTitle", true);
        b1Var.k("images", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a, c1.c[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = c1.c;
        boolean z = true;
        int i = 0;
        String strM = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new c1(strM, i, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c1 c1Var = (c1) obj;
        c1Var.getClass();
        List list = c1Var.b;
        String str = c1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = c1.c;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 0, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
