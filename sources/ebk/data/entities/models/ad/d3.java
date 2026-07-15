package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d3 implements kotlinx.serialization.internal.b0 {
    public static final d3 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d3 d3Var = new d3();
        a = d3Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.EmbeddedJson", d3Var, 2);
        b1Var.k("parent", true);
        b1Var.k("children", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(n6.a), io.ktor.utils.io.charsets.b.d(h2.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        p6 p6Var = null;
        j2 j2Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                p6Var = (p6) aVarB.A(eVar, 0, n6.a, p6Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                j2Var = (j2) aVarB.A(eVar, 1, h2.a, j2Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new f3(i, p6Var, j2Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f3 f3Var = (f3) obj;
        f3Var.getClass();
        j2 j2Var = f3Var.b;
        p6 p6Var = f3Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || p6Var != null) {
            bVarB.k(eVar, 0, n6.a, p6Var);
        }
        if (bVarB.q(eVar) || j2Var != null) {
            bVarB.k(eVar, 1, h2.a, j2Var);
        }
        bVarB.c(eVar);
    }
}
