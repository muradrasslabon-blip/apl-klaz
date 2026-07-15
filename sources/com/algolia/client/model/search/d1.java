package com.algolia.client.model.search;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements kotlinx.serialization.internal.b0 {
    public static final d1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d1 d1Var = new d1();
        a = d1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.FacetOrdering", d1Var, 2);
        b1Var.k("facets", true);
        b1Var.k("values", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(j1.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) f1.c[1].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = f1.c;
        boolean z = true;
        int i = 0;
        l1 l1Var = null;
        Map map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                l1Var = (l1) aVarB.A(eVar, 0, j1.a, l1Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                map = (Map) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), map);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new f1(i, l1Var, map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f1 f1Var = (f1) obj;
        f1Var.getClass();
        Map map = f1Var.b;
        l1 l1Var = f1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = f1.c;
        if (bVarB.q(eVar) || l1Var != null) {
            bVarB.k(eVar, 0, j1.a, l1Var);
        }
        if (bVarB.q(eVar) || map != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), map);
        }
        bVarB.c(eVar);
    }
}
