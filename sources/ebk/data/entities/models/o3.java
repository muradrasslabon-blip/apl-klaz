package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o3 implements kotlinx.serialization.internal.b0 {
    public static final o3 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        o3 o3Var = new o3();
        a = o3Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ViewAdCounterDto", o3Var, 3);
        b1Var.k("userId", false);
        b1Var.k("correlationId", false);
        b1Var.k("dmhSource", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String str = null;
        String str2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                str = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str2 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new q3(i, strM, str, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        q3 q3Var = (q3) obj;
        q3Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, q3Var.a);
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        bVarB.k(eVar, 1, o1Var, q3Var.b);
        bVarB.k(eVar, 2, o1Var, q3Var.c);
        bVarB.c(eVar);
    }
}
