package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c8 implements kotlinx.serialization.internal.b0 {
    public static final c8 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        c8 c8Var = new c8();
        a = c8Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.RangeJson", c8Var, 3);
        b1Var.k("min", true);
        b1Var.k("max", true);
        b1Var.k("localized-label", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = e8.d;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[0].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.o1.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = e8.d;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.o4 o4Var = null;
        ebk.data.entities.models.o4 o4Var2 = null;
        String str = null;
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
                str = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new e8(i, o4Var, o4Var2, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        e8 e8Var = (e8) obj;
        e8Var.getClass();
        String str = e8Var.c;
        ebk.data.entities.models.o4 o4Var = e8Var.b;
        ebk.data.entities.models.o4 o4Var2 = e8Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = e8.d;
        if (bVarB.q(eVar) || o4Var2 != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var2);
        }
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
