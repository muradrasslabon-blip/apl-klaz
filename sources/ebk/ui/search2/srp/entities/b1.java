package ebk.ui.search2.srp.entities;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b1 implements kotlinx.serialization.internal.b0 {
    public static final b1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b1 b1Var = new b1();
        a = b1Var;
        kotlinx.serialization.internal.b1 b1Var2 = new kotlinx.serialization.internal.b1("ebk.ui.search2.srp.entities.SRPSortTypeOption", b1Var, 2);
        b1Var2.k("type", false);
        b1Var2.k("titleResId", false);
        descriptor = b1Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{d1.c[0].getValue(), kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = d1.c;
        boolean z = true;
        int i = 0;
        int iK = 0;
        a1 a1Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                a1Var = (a1) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), a1Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iK = aVarB.k(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new d1(i, a1Var, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        d1 d1Var = (d1) obj;
        d1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, (kotlinx.serialization.b) d1.c[0].getValue(), d1Var.a);
        bVarB.w(1, d1Var.b, eVar);
        bVarB.c(eVar);
    }
}
