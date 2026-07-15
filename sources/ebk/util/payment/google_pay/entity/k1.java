package ebk.util.payment.google_pay.entity;

import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k1 implements kotlinx.serialization.internal.b0 {
    public static final k1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k1 k1Var = new k1();
        a = k1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.util.payment.google_pay.entity.TransactionInfo", k1Var, 7);
        b1Var.k("currencyCode", false);
        b1Var.k("countryCode", false);
        b1Var.k("totalPriceStatus", false);
        b1Var.k("totalPrice", false);
        b1Var.k("totalPriceLabel", true);
        b1Var.k("transactionId", true);
        b1Var.k("checkoutOption", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = TransactionInfo.h;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, hVarArr[2].getValue(), o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[6].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = TransactionInfo.h;
        Object obj = null;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        j1 j1Var = null;
        String strM3 = null;
        String str = null;
        String str2 = null;
        n nVar = null;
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
                    j1Var = (j1) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), j1Var);
                    i |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    str = (String) aVarB.A(eVar, 4, o1.a, str);
                    i |= 16;
                    break;
                case 5:
                    str2 = (String) aVarB.A(eVar, 5, o1.a, str2);
                    i |= 32;
                    break;
                case 6:
                    nVar = (n) aVarB.A(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), nVar);
                    i |= 64;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new TransactionInfo(i, strM, strM2, j1Var, strM3, str, str2, nVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        TransactionInfo transactionInfo = (TransactionInfo) obj;
        transactionInfo.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = TransactionInfo.h;
        String str = transactionInfo.a;
        n nVar = transactionInfo.g;
        String str2 = transactionInfo.f;
        String str3 = transactionInfo.e;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, transactionInfo.b);
        bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), transactionInfo.c);
        bVarB.B(eVar, 3, transactionInfo.d);
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 4, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 5, o1.a, str2);
        }
        if (bVarB.q(eVar) || nVar != null) {
            bVarB.k(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), nVar);
        }
        bVarB.c(eVar);
    }
}
