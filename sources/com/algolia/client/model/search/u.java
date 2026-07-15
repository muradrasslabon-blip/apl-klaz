package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements kotlinx.serialization.internal.b0 {
    public static final u a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        u uVar = new u();
        a = uVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.Banner", uVar, 2);
        b1Var.k("image", true);
        b1Var.k("link", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(x.a), io.ktor.utils.io.charsets.b.d(d0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        z zVar = null;
        f0 f0Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                zVar = (z) aVarB.A(eVar, 0, x.a, zVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                f0Var = (f0) aVarB.A(eVar, 1, d0.a, f0Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new w(i, zVar, f0Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        w wVar = (w) obj;
        wVar.getClass();
        f0 f0Var = wVar.b;
        z zVar = wVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || zVar != null) {
            bVarB.k(eVar, 0, x.a, zVar);
        }
        if (bVarB.q(eVar) || f0Var != null) {
            bVarB.k(eVar, 1, d0.a, f0Var);
        }
        bVarB.c(eVar);
    }
}
