package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y0 implements kotlinx.serialization.internal.b0 {
    public static final y0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        y0 y0Var = new y0();
        a = y0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.DependentSupportedValueJson", y0Var, 2);
        b1Var.k("supported-value", true);
        b1Var.k("dependent-attribute", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(l3.a), io.ktor.utils.io.charsets.b.d(n.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        n3 n3Var = null;
        p pVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                n3Var = (n3) aVarB.A(eVar, 0, l3.a, n3Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                pVar = (p) aVarB.A(eVar, 1, n.a, pVar);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new a1(i, n3Var, pVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        a1 a1Var = (a1) obj;
        a1Var.getClass();
        p pVar = a1Var.b;
        n3 n3Var = a1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || n3Var != null) {
            bVarB.k(eVar, 0, l3.a, n3Var);
        }
        if (bVarB.q(eVar) || pVar != null) {
            bVarB.k(eVar, 1, n.a, pVar);
        }
        bVarB.c(eVar);
    }
}
