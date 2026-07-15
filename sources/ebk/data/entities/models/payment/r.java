package ebk.data.entities.models.payment;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements kotlinx.serialization.internal.b0 {
    public static final r a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r rVar = new r();
        a = rVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.CompletedTransaction", rVar, 3);
        b1Var.k("thisYearAmountInEuroCent", true);
        b1Var.k("thisYearNumberOfSales", true);
        b1Var.k("transactions", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = CompletedTransaction.d;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = CompletedTransaction.d;
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        List list = null;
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
                list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new CompletedTransaction(i, strM, strM2, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        CompletedTransaction completedTransaction = (CompletedTransaction) obj;
        completedTransaction.getClass();
        List list = completedTransaction.c;
        String str = completedTransaction.b;
        String str2 = completedTransaction.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = CompletedTransaction.d;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
