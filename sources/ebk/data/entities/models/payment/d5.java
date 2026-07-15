package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d5 implements kotlinx.serialization.internal.b0 {
    public static final d5 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d5 d5Var = new d5();
        a = d5Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentSellerInformationBaseItem.IbanItem", d5Var, 2);
        b1Var.k("iban", false);
        b1Var.k("type", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a, f5.d[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = f5.d;
        boolean z = true;
        int i = 0;
        String strM = null;
        g2 g2Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                g2Var = (g2) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), g2Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new f5(i, strM, g2Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f5 f5Var = (f5) obj;
        f5Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = f5.d;
        String str = f5Var.b;
        g2 g2Var = f5Var.c;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || g2Var != g2.BANK_ACCOUNT) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), g2Var);
        }
        bVarB.c(eVar);
    }
}
