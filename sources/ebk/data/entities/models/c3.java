package ebk.data.entities.models;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c3 implements kotlinx.serialization.internal.b0 {
    public static final c3 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c3 c3Var = new c3();
        a = c3Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.TrackMobileDeRequestBody", c3Var, 2);
        b1Var.k("adId", false);
        b1Var.k("type", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new e3(i, strM, strM2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        e3 e3Var = (e3) obj;
        e3Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = e3Var.a;
        String str2 = e3Var.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "vip")) {
            bVarB.B(eVar, 1, str2);
        }
        bVarB.c(eVar);
    }
}
