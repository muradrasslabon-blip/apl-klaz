package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c4 implements kotlinx.serialization.internal.b0 {
    public static final c4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c4 c4Var = new c4();
        a = c4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentOverviewPaymentMethod", c4Var, 2);
        b1Var.k("key", true);
        b1Var.k("displayName", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{PaymentOverviewPaymentMethod.c[0].getValue(), kotlinx.serialization.internal.o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = PaymentOverviewPaymentMethod.c;
        boolean z = true;
        int i = 0;
        n2 n2Var = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                n2Var = (n2) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), n2Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new PaymentOverviewPaymentMethod(i, n2Var, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentOverviewPaymentMethod paymentOverviewPaymentMethod = (PaymentOverviewPaymentMethod) obj;
        paymentOverviewPaymentMethod.getClass();
        String str = paymentOverviewPaymentMethod.b;
        n2 n2Var = paymentOverviewPaymentMethod.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = PaymentOverviewPaymentMethod.c;
        if (bVarB.q(eVar) || n2Var != n2.UNKNOWN) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), n2Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        bVarB.c(eVar);
    }
}
