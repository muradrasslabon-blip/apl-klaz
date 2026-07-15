package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l8 implements kotlinx.serialization.internal.b0 {
    public static final l8 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l8 l8Var = new l8();
        a = l8Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.SearchDistance", l8Var, 3);
        b1Var.k("distance", true);
        b1Var.k("distance-unit", true);
        b1Var.k("display-distance", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = n8.d;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[0].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[2].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = n8.d;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.o4 o4Var = null;
        ebk.data.entities.models.o4 o4Var2 = null;
        ebk.data.entities.models.o4 o4Var3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
                i |= 1;
            } else if (iN == 1) {
                o4Var2 = (ebk.data.entities.models.o4) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var2);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                o4Var3 = (ebk.data.entities.models.o4) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), o4Var3);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new n8(i, o4Var, o4Var2, o4Var3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        n8 n8Var = (n8) obj;
        n8Var.getClass();
        ebk.data.entities.models.o4 o4Var = n8Var.c;
        ebk.data.entities.models.o4 o4Var2 = n8Var.b;
        ebk.data.entities.models.o4 o4Var3 = n8Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = n8.d;
        if (bVarB.q(eVar) || o4Var3 != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var3);
        }
        if (bVarB.q(eVar) || o4Var2 != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var2);
        }
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), o4Var);
        }
        bVarB.c(eVar);
    }
}
