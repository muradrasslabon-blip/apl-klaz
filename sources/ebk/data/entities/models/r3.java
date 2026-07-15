package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r3 implements kotlinx.serialization.internal.b0 {
    public static final r3 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r3 r3Var = new r3();
        a = r3Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.Voucher", r3Var, 4);
        b1Var.k("id", true);
        b1Var.k("campaignId", true);
        b1Var.k("displayOptions", true);
        b1Var.k("paymentAndShippingOptions", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, u3.a, a4.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        w3 w3Var = null;
        c4 c4Var = null;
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
            } else if (iN == 2) {
                w3Var = (w3) aVarB.D(eVar, 2, u3.a, w3Var);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                c4Var = (c4) aVarB.D(eVar, 3, a4.a, c4Var);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new t3(i, strM, strM2, w3Var, c4Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        t3 t3Var = (t3) obj;
        t3Var.getClass();
        c4 c4Var = t3Var.d;
        w3 w3Var = t3Var.c;
        String str = t3Var.b;
        String str2 = t3Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 1, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(w3Var, new w3(null, null, 15))) {
            bVarB.g(eVar, 2, u3.a, w3Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(c4Var, new c4())) {
            bVarB.g(eVar, 3, a4.a, c4Var);
        }
        bVarB.c(eVar);
    }
}
