package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x1 implements kotlinx.serialization.internal.b0 {
    public static final x1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x1 x1Var = new x1();
        a = x1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Category", x1Var, 3);
        b1Var.k("id", false);
        b1Var.k("id-name", true);
        b1Var.k("localized-name", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = z1.d;
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.o1.a, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[2].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = z1.d;
        boolean z = true;
        int i = 0;
        String strM = null;
        ebk.data.entities.models.o4 o4Var = null;
        ebk.data.entities.models.o4 o4Var2 = null;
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
                o4Var2 = (ebk.data.entities.models.o4) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), o4Var2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new z1(i, o4Var, o4Var2, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        z1 z1Var = (z1) obj;
        z1Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = z1.d;
        String str = z1Var.a;
        ebk.data.entities.models.o4 o4Var = z1Var.c;
        ebk.data.entities.models.o4 o4Var2 = z1Var.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || o4Var2 != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var2);
        }
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), o4Var);
        }
        bVarB.c(eVar);
    }
}
