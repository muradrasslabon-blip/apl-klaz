package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c1 implements kotlinx.serialization.internal.b0 {
    public static final c1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c1 c1Var = new c1();
        a = c1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentClientLogRequestBody", c1Var, 3);
        b1Var.k("level", false);
        b1Var.k("transactionId", false);
        b1Var.k("message", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{e1.d[0].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = e1.d;
        boolean z = true;
        int i = 0;
        i2 i2Var = null;
        String str = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                i2Var = (i2) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), i2Var);
                i |= 1;
            } else if (iN == 1) {
                str = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new e1(i, i2Var, str, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        e1 e1Var = (e1) obj;
        e1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, (kotlinx.serialization.b) e1.d[0].getValue(), e1Var.a);
        bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, e1Var.b);
        bVarB.B(eVar, 2, e1Var.c);
        bVarB.c(eVar);
    }
}
