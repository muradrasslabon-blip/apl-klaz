package ebk.data.entities.models.payment.dispute;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v0 implements kotlinx.serialization.internal.b0 {
    public static final v0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v0 v0Var = new v0();
        a = v0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.dispute.DrcDisputeTimelineResponse", v0Var, 6);
        b1Var.k("adId", true);
        b1Var.k("adInfo", true);
        b1Var.k("disputeId", true);
        b1Var.k("disputeInfo", true);
        b1Var.k("events", true);
        b1Var.k("role", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = p1.g;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, x0.a, o1Var, d1.a, hVarArr[4].getValue(), hVarArr[5].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = p1.g;
        boolean z = true;
        int i = 0;
        String strM = null;
        c1 c1Var = null;
        String strM2 = null;
        i1 i1Var = null;
        List list = null;
        t1 t1Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    c1Var = (c1) aVarB.D(eVar, 1, x0.a, c1Var);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    i1Var = (i1) aVarB.D(eVar, 3, d1.a, i1Var);
                    i |= 8;
                    break;
                case 4:
                    list = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
                    i |= 16;
                    break;
                case 5:
                    t1Var = (t1) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), t1Var);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new p1(i, strM, c1Var, strM2, i1Var, list, t1Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        p1 p1Var = (p1) obj;
        p1Var.getClass();
        t1 t1Var = p1Var.f;
        List list = p1Var.e;
        i1 i1Var = p1Var.d;
        String str = p1Var.c;
        c1 c1Var = p1Var.b;
        String str2 = p1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = p1.g;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(c1Var, new c1())) {
            bVarB.g(eVar, 1, x0.a, c1Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 2, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(i1Var, new i1())) {
            bVarB.g(eVar, 3, d1.a, i1Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
        }
        if (bVarB.q(eVar) || t1Var != t1.UNKNOWN) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), t1Var);
        }
        bVarB.c(eVar);
    }
}
