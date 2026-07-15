package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z5 implements kotlinx.serialization.internal.b0 {
    public static final z5 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z5 z5Var = new z5();
        a = z5Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.PagedListAdsResponse", z5Var, 3);
        b1Var.k("{http://www.ebayclassifiedsgroup.com/schema/ad/v1}ads", false);
        b1Var.k("correlationId", true);
        b1Var.k("searchOptions", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{b6.a, io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.o1.a), io.ktor.utils.io.charsets.b.d(e6.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        d6 d6Var = null;
        String str = null;
        g6 g6Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                d6Var = (d6) aVarB.D(eVar, 0, b6.a, d6Var);
                i |= 1;
            } else if (iN == 1) {
                str = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                g6Var = (g6) aVarB.A(eVar, 2, e6.a, g6Var);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new h6(i, d6Var, str, g6Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        h6 h6Var = (h6) obj;
        h6Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        b6 b6Var = b6.a;
        d6 d6Var = h6Var.a;
        g6 g6Var = h6Var.c;
        String str = h6Var.b;
        bVarB.g(eVar, 0, b6Var, d6Var);
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str);
        }
        if (bVarB.q(eVar) || g6Var != null) {
            bVarB.k(eVar, 2, e6.a, g6Var);
        }
        bVarB.c(eVar);
    }
}
