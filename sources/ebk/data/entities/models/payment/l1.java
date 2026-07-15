package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l1 implements kotlinx.serialization.internal.b0 {
    public static final l1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l1 l1Var = new l1();
        a = l1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentCreateTransactionResponse", l1Var, 3);
        b1Var.k("redirectUrl", true);
        b1Var.k("paymentId", true);
        b1Var.k("conversationId", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var};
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
                strM3 = aVarB.m(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new n1(i, strM, strM2, strM3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n1 n1Var = (n1) obj;
        n1Var.getClass();
        String str = n1Var.c;
        String str2 = n1Var.b;
        String str3 = n1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 0, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 1, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 2, str);
        }
        bVarB.c(eVar);
    }
}
