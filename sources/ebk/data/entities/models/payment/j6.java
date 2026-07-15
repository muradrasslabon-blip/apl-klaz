package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j6 implements kotlinx.serialization.internal.b0 {
    public static final j6 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j6 j6Var = new j6();
        a = j6Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentStateDetails", j6Var, 3);
        b1Var.k("paymentStateTitle", true);
        b1Var.k("paymentStateIconType", true);
        b1Var.k("priceInEuroCent", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iK = aVarB.k(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new PaymentStateDetails(i, iK, strM, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentStateDetails paymentStateDetails = (PaymentStateDetails) obj;
        paymentStateDetails.getClass();
        int i = paymentStateDetails.c;
        String str = paymentStateDetails.b;
        String str2 = paymentStateDetails.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || i != -1) {
            bVarB.w(2, i, eVar);
        }
        bVarB.c(eVar);
    }
}
