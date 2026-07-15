package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.ActionButton", aVar, 4);
        b1Var.k("actionType", true);
        b1Var.k("variant", true);
        b1Var.k("ctaText", true);
        b1Var.k("verificationState", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = ActionButton.e;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = ActionButton.e;
        boolean z = true;
        int i = 0;
        TransactionActionType transactionActionType = null;
        w7 w7Var = null;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                transactionActionType = (TransactionActionType) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), transactionActionType);
                i |= 1;
            } else if (iN == 1) {
                w7Var = (w7) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), w7Var);
                i |= 2;
            } else if (iN == 2) {
                strM = aVarB.m(eVar, 2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM2 = aVarB.m(eVar, 3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new ActionButton(i, transactionActionType, w7Var, strM, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ActionButton actionButton = (ActionButton) obj;
        actionButton.getClass();
        String str = actionButton.d;
        String str2 = actionButton.c;
        w7 w7Var = actionButton.b;
        TransactionActionType transactionActionType = actionButton.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = ActionButton.e;
        if (bVarB.q(eVar) || transactionActionType != TransactionActionType.UNKNOWN) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), transactionActionType);
        }
        if (bVarB.q(eVar) || w7Var != w7.UNKNOWN) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), w7Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 2, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 3, str);
        }
        bVarB.c(eVar);
    }
}
