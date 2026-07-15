package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i1 implements kotlinx.serialization.internal.b0 {
    public static final i1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i1 i1Var = new i1();
        a = i1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentCreateTransactionRequestBody", i1Var, 7);
        b1Var.k("checkoutToken", false);
        b1Var.k("shippingAddressId", false);
        b1Var.k("paymentMethod", false);
        b1Var.k("returnUrlType", false);
        b1Var.k("invoiceAddressId", false);
        b1Var.k("klarnaTransactionInformation", true);
        b1Var.k("googlePayTransactionInformation", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(c2.a);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(g0.a);
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, bVarD, bVarD2};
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
        e2 e2Var = null;
        i0 i0Var = null;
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
                    e2Var = (e2) aVarB.A(eVar, 5, c2.a, e2Var);
                    i |= 32;
                    break;
                case 6:
                    i0Var = (i0) aVarB.A(eVar, 6, g0.a, i0Var);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new k1(i, strM, strM2, strM3, strM4, strM5, e2Var, i0Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        k1 k1Var = (k1) obj;
        k1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = k1Var.a;
        i0 i0Var = k1Var.g;
        e2 e2Var = k1Var.f;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, k1Var.b);
        bVarB.B(eVar, 2, k1Var.c);
        bVarB.B(eVar, 3, k1Var.d);
        bVarB.B(eVar, 4, k1Var.e);
        if (bVarB.q(eVar) || e2Var != null) {
            bVarB.k(eVar, 5, c2.a, e2Var);
        }
        if (bVarB.q(eVar) || i0Var != null) {
            bVarB.k(eVar, 6, g0.a, i0Var);
        }
        bVarB.c(eVar);
    }
}
