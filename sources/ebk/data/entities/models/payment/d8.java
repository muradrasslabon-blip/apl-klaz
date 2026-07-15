package ebk.data.entities.models.payment;

import com.adjust.sdk.plugin.AdjustSociomantic;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d8 implements kotlinx.serialization.internal.b0 {
    public static final d8 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d8 d8Var = new d8();
        a = d8Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.Transaction", d8Var, 6);
        b1Var.k("conversationId", true);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("status", true);
        b1Var.k("amountInEuroCent", true);
        b1Var.k(AdjustSociomantic.SCMTimestamp, true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = Transaction.g;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, hVarArr[3].getValue(), o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = Transaction.g;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        TransactionStatus transactionStatus = null;
        String strM4 = null;
        String strM5 = null;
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
                    transactionStatus = (TransactionStatus) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), transactionStatus);
                    i |= 8;
                    break;
                case 4:
                    strM4 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM5 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new Transaction(i, strM, strM2, strM3, transactionStatus, strM4, strM5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Transaction transaction = (Transaction) obj;
        transaction.getClass();
        String str = transaction.f;
        String str2 = transaction.e;
        TransactionStatus transactionStatus = transaction.d;
        String str3 = transaction.c;
        String str4 = transaction.b;
        String str5 = transaction.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = Transaction.g;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 0, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 1, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 2, str3);
        }
        if (bVarB.q(eVar) || transactionStatus != TransactionStatus.UNKNOWN) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), transactionStatus);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 4, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 5, str);
        }
        bVarB.c(eVar);
    }
}
