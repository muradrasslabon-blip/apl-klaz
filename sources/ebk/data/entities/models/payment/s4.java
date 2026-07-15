package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s4 implements kotlinx.serialization.internal.b0 {
    public static final s4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        s4 s4Var = new s4();
        a = s4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ADDRESS", s4Var, 6);
        b1Var.k("addressSuffix", false);
        b1Var.k("streetName", false);
        b1Var.k("houseNumber", false);
        b1Var.k("zipCode", false);
        b1Var.k("city", false);
        b1Var.k("countryCode", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new u4(i, strM, strM2, strM3, strM4, strM5, strM6);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        u4 u4Var = (u4) obj;
        u4Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, u4Var.b);
        bVarB.B(eVar, 1, u4Var.c);
        bVarB.B(eVar, 2, u4Var.d);
        bVarB.B(eVar, 3, u4Var.e);
        bVarB.B(eVar, 4, u4Var.f);
        bVarB.B(eVar, 5, u4Var.g);
        bVarB.c(eVar);
    }
}
