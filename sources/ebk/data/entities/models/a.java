package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.AccountDeletionError", aVar, 2);
        b1Var.k("status", true);
        b1Var.k("dac7ErrorMessage", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) AccountDeletionError.c[0].getValue()), io.ktor.utils.io.charsets.b.d(r0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = AccountDeletionError.c;
        boolean z = true;
        int i = 0;
        q0 q0Var = null;
        Dac7ErrorMessage dac7ErrorMessage = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                q0Var = (q0) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), q0Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                dac7ErrorMessage = (Dac7ErrorMessage) aVarB.A(eVar, 1, r0.a, dac7ErrorMessage);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new AccountDeletionError(i, q0Var, dac7ErrorMessage);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        AccountDeletionError accountDeletionError = (AccountDeletionError) obj;
        accountDeletionError.getClass();
        Dac7ErrorMessage dac7ErrorMessage = accountDeletionError.b;
        q0 q0Var = accountDeletionError.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = AccountDeletionError.c;
        if (bVarB.q(eVar) || q0Var != q0.UNKNOWN) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), q0Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(dac7ErrorMessage, new Dac7ErrorMessage())) {
            bVarB.k(eVar, 1, r0.a, dac7ErrorMessage);
        }
        bVarB.c(eVar);
    }
}
