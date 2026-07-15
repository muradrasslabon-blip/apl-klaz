package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l9 implements kotlinx.serialization.internal.b0 {
    public static final l9 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l9 l9Var = new l9();
        a = l9Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.ZsrpEnrichmentJson", l9Var, 2);
        b1Var.k("locationZoomOut", true);
        b1Var.k("pureKeywordSearch", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h3 h3Var = h3.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(h3Var), io.ktor.utils.io.charsets.b.d(h3Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        j3 j3Var = null;
        j3 j3Var2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                j3Var = (j3) aVarB.A(eVar, 0, h3.a, j3Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                j3Var2 = (j3) aVarB.A(eVar, 1, h3.a, j3Var2);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new n9(i, j3Var, j3Var2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n9 n9Var = (n9) obj;
        n9Var.getClass();
        j3 j3Var = n9Var.b;
        j3 j3Var2 = n9Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || j3Var2 != null) {
            bVarB.k(eVar, 0, h3.a, j3Var2);
        }
        if (bVarB.q(eVar) || j3Var != null) {
            bVarB.k(eVar, 1, h3.a, j3Var);
        }
        bVarB.c(eVar);
    }
}
