package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o1 implements kotlinx.serialization.internal.b0 {
    public static final o1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        o1 o1Var = new o1();
        a = o1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentDetails", o1Var, 7);
        b1Var.k("accountName", true);
        b1Var.k("bic", true);
        b1Var.k("expiration", true);
        b1Var.k("iban", true);
        b1Var.k("paymentMethod", true);
        b1Var.k("reference", true);
        b1Var.k("totalInEuroCent", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = q1.h;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, hVarArr[4].getValue(), o1Var, kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = q1.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        n2 n2Var = null;
        String strM5 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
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
                    n2Var = (n2) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), n2Var);
                    i |= 16;
                    break;
                case 5:
                    strM5 = aVarB.m(eVar, 5);
                    i |= 32;
                    continue;
                case 6:
                    iK = aVarB.k(eVar, 6);
                    i |= 64;
                    continue;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new q1(i, strM, strM2, strM3, strM4, n2Var, strM5, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        q1 q1Var = (q1) obj;
        q1Var.getClass();
        int i = q1Var.g;
        String str = q1Var.f;
        n2 n2Var = q1Var.e;
        String str2 = q1Var.d;
        String str3 = q1Var.c;
        String str4 = q1Var.b;
        String str5 = q1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = q1.h;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 0, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 1, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 2, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 3, str2);
        }
        if (bVarB.q(eVar) || n2Var != n2.UNKNOWN) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), n2Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 5, str);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(6, i, eVar);
        }
        bVarB.c(eVar);
    }
}
