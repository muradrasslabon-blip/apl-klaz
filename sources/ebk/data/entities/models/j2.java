package ebk.data.entities.models;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j2 implements kotlinx.serialization.internal.b0 {
    public static final j2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j2 j2Var = new j2();
        a = j2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.PromotionCommunication", j2Var, 5);
        b1Var.k("buyNow", true);
        b1Var.k("offer", true);
        b1Var.k("conversation", true);
        b1Var.k("interstitials", true);
        b1Var.k("conversationBanners", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = l2.f;
        n0 n0Var = n0.a;
        return new kotlinx.serialization.b[]{n0Var, n0Var, n0Var, hVarArr[3].getValue(), hVarArr[4].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = l2.f;
        boolean z = true;
        int i = 0;
        p0 p0Var = null;
        p0 p0Var2 = null;
        p0 p0Var3 = null;
        List list = null;
        List list2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                p0Var = (p0) aVarB.D(eVar, 0, n0.a, p0Var);
                i |= 1;
            } else if (iN == 1) {
                p0Var2 = (p0) aVarB.D(eVar, 1, n0.a, p0Var2);
                i |= 2;
            } else if (iN == 2) {
                p0Var3 = (p0) aVarB.D(eVar, 2, n0.a, p0Var3);
                i |= 4;
            } else if (iN == 3) {
                list = (List) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list2 = (List) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list2);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new l2(i, p0Var, p0Var2, p0Var3, list, list2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l2 l2Var = (l2) obj;
        l2Var.getClass();
        List list = l2Var.e;
        List list2 = l2Var.d;
        p0 p0Var = l2Var.c;
        p0 p0Var2 = l2Var.b;
        p0 p0Var3 = l2Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = l2.f;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(p0Var3, new p0())) {
            bVarB.g(eVar, 0, n0.a, p0Var3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(p0Var2, new p0())) {
            bVarB.g(eVar, 1, n0.a, p0Var2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(p0Var, new p0())) {
            bVarB.g(eVar, 2, n0.a, p0Var);
        }
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
