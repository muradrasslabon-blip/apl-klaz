package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l7 implements kotlinx.serialization.internal.b0 {
    public static final l7 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l7 l7Var = new l7();
        a = l7Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Price", l7Var, 4);
        b1Var.k("priceAmount", true);
        b1Var.k("priceType", true);
        b1Var.k("rangeAmount", true);
        b1Var.k("currencyIsoCode", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(q7.a);
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, ebk.data.entities.serializers.a.a, bVarD, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        a8 a8Var = null;
        PriceRange priceRange = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                a8Var = (a8) aVarB.D(eVar, 1, ebk.data.entities.serializers.a.a, a8Var);
                i |= 2;
            } else if (iN == 2) {
                priceRange = (PriceRange) aVarB.A(eVar, 2, q7.a, priceRange);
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
        return new Price(i, strM, a8Var, priceRange, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Price price = (Price) obj;
        price.getClass();
        String str = price.d;
        PriceRange priceRange = price.c;
        a8 a8Var = price.b;
        String str2 = price.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || a8Var != a8.UNDEFINED) {
            bVarB.g(eVar, 1, ebk.data.entities.serializers.a.a, a8Var);
        }
        if (bVarB.q(eVar) || priceRange != null) {
            bVarB.k(eVar, 2, q7.a, priceRange);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        bVarB.c(eVar);
    }
}
