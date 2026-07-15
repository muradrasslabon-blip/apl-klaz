package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b4 implements kotlinx.serialization.internal.b0 {
    public static final b4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        b4 b4Var = new b4();
        a = b4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.FinancingDetails", b4Var, 4);
        b1Var.k("provider", false);
        b1Var.k("priceRange", false);
        b1Var.k("defaultPrice", false);
        b1Var.k("loanTerm", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, w3.a, kotlinx.serialization.internal.j0.a, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        FinancePriceRange financePriceRange = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                financePriceRange = (FinancePriceRange) aVarB.D(eVar, 1, w3.a, financePriceRange);
                i |= 2;
            } else if (iN == 2) {
                iK = aVarB.k(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM2 = aVarB.m(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new FinancingDetails(i, strM, financePriceRange, iK, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        FinancingDetails financingDetails = (FinancingDetails) obj;
        financingDetails.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, financingDetails.a);
        bVarB.g(eVar, 1, w3.a, financingDetails.b);
        bVarB.w(2, financingDetails.c, eVar);
        bVarB.B(eVar, 3, financingDetails.d);
        bVarB.c(eVar);
    }
}
