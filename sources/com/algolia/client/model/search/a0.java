package com.algolia.client.model.search;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements kotlinx.serialization.internal.b0 {
    public static final a0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a0 a0Var = new a0();
        a = a0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("com.algolia.client.model.search.BannerImageUrl", a0Var, 1);
        b1Var.k("url", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new c0(i, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c0 c0Var = (c0) obj;
        c0Var.getClass();
        String str = c0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
