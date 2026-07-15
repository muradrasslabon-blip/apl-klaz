package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v4 implements kotlinx.serialization.internal.b0 {
    public static final v4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v4 v4Var = new v4();
        a = v4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.RedirectRuleIndexMetadata", v4Var, 5);
        b1Var.k("source", false);
        b1Var.k("dest", false);
        b1Var.k("reason", false);
        b1Var.k("succeed", false);
        b1Var.k("data", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, s4.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        u4 u4Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else if (iN == 2) {
                strM3 = aVarB.m(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                zX = aVarB.x(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                u4Var = (u4) aVarB.D(eVar, 4, s4.a, u4Var);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new x4(i, strM, strM2, strM3, zX, u4Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        x4 x4Var = (x4) obj;
        x4Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, x4Var.a);
        bVarB.B(eVar, 1, x4Var.b);
        bVarB.B(eVar, 2, x4Var.c);
        bVarB.z(eVar, 3, x4Var.d);
        bVarB.g(eVar, 4, s4.a, x4Var.e);
        bVarB.c(eVar);
    }
}
