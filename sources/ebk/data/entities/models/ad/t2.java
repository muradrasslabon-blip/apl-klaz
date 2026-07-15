package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t2 implements kotlinx.serialization.internal.b0 {
    public static final t2 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t2 t2Var = new t2();
        a = t2Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Document", t2Var, 2);
        b1Var.k("title", true);
        b1Var.k("link", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) v2.c[0].getValue()), io.ktor.utils.io.charsets.b.d(w4.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = v2.c;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.o4 o4Var = null;
        y4 y4Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                y4Var = (y4) aVarB.A(eVar, 1, w4.a, y4Var);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new v2(i, o4Var, y4Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        v2 v2Var = (v2) obj;
        v2Var.getClass();
        y4 y4Var = v2Var.b;
        ebk.data.entities.models.o4 o4Var = v2Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = v2.c;
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
        }
        if (bVarB.q(eVar) || y4Var != null) {
            bVarB.k(eVar, 1, w4.a, y4Var);
        }
        bVarB.c(eVar);
    }
}
