package ebk.data.entities.models.payment;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f8 implements kotlinx.serialization.internal.b0 {
    public static final f8 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        f8 f8Var = new f8();
        a = f8Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.TransactionOverview", f8Var, 3);
        b1Var.k("timeFrame", true);
        b1Var.k("sales", true);
        b1Var.k("actions", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = TransactionOverview.d;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), i7.a, hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = TransactionOverview.d;
        boolean z = true;
        int i = 0;
        TransactionsOverviewTimeFrame transactionsOverviewTimeFrame = null;
        SalesTransaction salesTransaction = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                transactionsOverviewTimeFrame = (TransactionsOverviewTimeFrame) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), transactionsOverviewTimeFrame);
                i |= 1;
            } else if (iN == 1) {
                salesTransaction = (SalesTransaction) aVarB.D(eVar, 1, i7.a, salesTransaction);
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
        return new TransactionOverview(i, transactionsOverviewTimeFrame, salesTransaction, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        TransactionOverview transactionOverview = (TransactionOverview) obj;
        transactionOverview.getClass();
        List list = transactionOverview.c;
        SalesTransaction salesTransaction = transactionOverview.b;
        TransactionsOverviewTimeFrame transactionsOverviewTimeFrame = transactionOverview.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = TransactionOverview.d;
        if (bVarB.q(eVar) || transactionsOverviewTimeFrame != TransactionsOverviewTimeFrame.UNKNOWN) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), transactionsOverviewTimeFrame);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(salesTransaction, new SalesTransaction())) {
            bVarB.g(eVar, 1, i7.a, salesTransaction);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
