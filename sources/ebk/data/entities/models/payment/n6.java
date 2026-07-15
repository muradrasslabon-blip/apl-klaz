package ebk.data.entities.models.payment;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n6 implements kotlinx.serialization.internal.b0 {
    public static final n6 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n6 n6Var = new n6();
        a = n6Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.PaymentStatusBar", n6Var, 4);
        b1Var.k("iconType", true);
        b1Var.k("iconColor", true);
        b1Var.k("title", true);
        b1Var.k("text", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{q6.c, q6.b, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        t6 t6Var = null;
        r6 r6Var = null;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                t6Var = (t6) aVarB.D(eVar, 0, q6.c, t6Var);
                i |= 1;
            } else if (iN == 1) {
                r6Var = (r6) aVarB.D(eVar, 1, q6.b, r6Var);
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
        return new PaymentStatusBar(i, t6Var, r6Var, strM, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        PaymentStatusBar paymentStatusBar = (PaymentStatusBar) obj;
        paymentStatusBar.getClass();
        String str = paymentStatusBar.d;
        String str2 = paymentStatusBar.c;
        r6 r6Var = paymentStatusBar.b;
        t6 t6Var = paymentStatusBar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || t6Var != t6.UNKNOWN) {
            bVarB.g(eVar, 0, q6.c, t6Var);
        }
        if (bVarB.q(eVar) || r6Var != r6.GRAY) {
            bVarB.g(eVar, 1, q6.b, r6Var);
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
