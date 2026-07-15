package com.algolia.client.model.search;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h7 implements kotlinx.serialization.internal.b0 {
    public static final h7 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        h7 h7Var = new h7();
        a = h7Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.Value", h7Var, 3);
        b1Var.k("order", true);
        b1Var.k("sortRemainingBy", true);
        b1Var.k("hide", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = j7.d;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[0].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[2].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = j7.d;
        boolean z = true;
        int i = 0;
        List list = null;
        p6 p6Var = null;
        List list2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else if (iN == 1) {
                p6Var = (p6) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), p6Var);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list2 = (List) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new j7(i, list, p6Var, list2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        j7 j7Var = (j7) obj;
        j7Var.getClass();
        List list = j7Var.c;
        p6 p6Var = j7Var.b;
        List list2 = j7Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = j7.d;
        if (bVarB.q(eVar) || list2 != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list2);
        }
        if (bVarB.q(eVar) || p6Var != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), p6Var);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
