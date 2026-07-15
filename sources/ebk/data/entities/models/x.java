package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements kotlinx.serialization.internal.b0 {
    public static final x a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x xVar = new x();
        a = xVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.CallTrackingRequestBody", xVar, 4);
        b1Var.k("userId", false);
        b1Var.k("adId", false);
        b1Var.k("defaultPhoneNumber", false);
        b1Var.k("clientType", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.p0 p0Var = kotlinx.serialization.internal.p0.a;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{p0Var, p0Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        int i = 0;
        long jG = 0;
        long jG2 = 0;
        String strM = null;
        String strM2 = null;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                jG = aVarB.g(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                jG2 = aVarB.g(eVar, 1);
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
        return new z(i, jG, jG2, strM, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        z zVar = (z) obj;
        zVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        long j = zVar.a;
        String str = zVar.d;
        bVarB.E(eVar, 0, j);
        bVarB.E(eVar, 1, zVar.b);
        bVarB.B(eVar, 2, zVar.c);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "APP")) {
            bVarB.B(eVar, 3, str);
        }
        bVarB.c(eVar);
    }
}
