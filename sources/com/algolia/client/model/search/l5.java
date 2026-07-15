package com.algolia.client.model.search;

import com.adyen.checkout.components.core.action.RedirectAction;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l5 implements kotlinx.serialization.internal.b0 {
    public static final l5 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l5 l5Var = new l5();
        a = l5Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.RenderingContent", l5Var, 3);
        b1Var.k("facetOrdering", true);
        b1Var.k(RedirectAction.ACTION_TYPE, true);
        b1Var.k("widgets", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(d1.a), io.ktor.utils.io.charsets.b.d(y4.a), io.ktor.utils.io.charsets.b.d(k7.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        f1 f1Var = null;
        a5 a5Var = null;
        m7 m7Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                f1Var = (f1) aVarB.A(eVar, 0, d1.a, f1Var);
                i |= 1;
            } else if (iN == 1) {
                a5Var = (a5) aVarB.A(eVar, 1, y4.a, a5Var);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                m7Var = (m7) aVarB.A(eVar, 2, k7.a, m7Var);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new n5(i, f1Var, a5Var, m7Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n5 n5Var = (n5) obj;
        n5Var.getClass();
        m7 m7Var = n5Var.c;
        a5 a5Var = n5Var.b;
        f1 f1Var = n5Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || f1Var != null) {
            bVarB.k(eVar, 0, d1.a, f1Var);
        }
        if (bVarB.q(eVar) || a5Var != null) {
            bVarB.k(eVar, 1, y4.a, a5Var);
        }
        if (bVarB.q(eVar) || m7Var != null) {
            bVarB.k(eVar, 2, k7.a, m7Var);
        }
        bVarB.c(eVar);
    }
}
