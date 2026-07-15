package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i7 implements kotlinx.serialization.internal.b0 {
    public static final i7 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i7 i7Var = new i7();
        a = i7Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.SalesTransaction", i7Var, 2);
        b1Var.k("escrow", true);
        b1Var.k("completed", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{e0.a, r.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        EscrowTransaction escrowTransaction = null;
        CompletedTransaction completedTransaction = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                escrowTransaction = (EscrowTransaction) aVarB.D(eVar, 0, e0.a, escrowTransaction);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                completedTransaction = (CompletedTransaction) aVarB.D(eVar, 1, r.a, completedTransaction);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new SalesTransaction(i, escrowTransaction, completedTransaction);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SalesTransaction salesTransaction = (SalesTransaction) obj;
        salesTransaction.getClass();
        CompletedTransaction completedTransaction = salesTransaction.b;
        EscrowTransaction escrowTransaction = salesTransaction.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(escrowTransaction, new EscrowTransaction())) {
            bVarB.g(eVar, 0, e0.a, escrowTransaction);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(completedTransaction, new CompletedTransaction())) {
            bVarB.g(eVar, 1, r.a, completedTransaction);
        }
        bVarB.c(eVar);
    }
}
