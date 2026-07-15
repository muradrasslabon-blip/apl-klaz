package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z4 implements kotlinx.serialization.internal.b0 {
    public static final z4 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z4 z4Var = new z4();
        a = z4Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Location", z4Var, 3);
        b1Var.k("id", false);
        b1Var.k("localized-name", true);
        b1Var.k("regions", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) b5.d[1].getValue()), io.ktor.utils.io.charsets.b.d(i8.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = b5.d;
        boolean z = true;
        int i = 0;
        String strM = null;
        ebk.data.entities.models.o4 o4Var = null;
        k8 k8Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                k8Var = (k8) aVarB.A(eVar, 2, i8.a, k8Var);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new b5(i, strM, o4Var, k8Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        b5 b5Var = (b5) obj;
        b5Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = b5.d;
        String str = b5Var.a;
        k8 k8Var = b5Var.c;
        ebk.data.entities.models.o4 o4Var = b5Var.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var);
        }
        if (bVarB.q(eVar) || k8Var != null) {
            bVarB.k(eVar, 2, i8.a, k8Var);
        }
        bVarB.c(eVar);
    }
}
