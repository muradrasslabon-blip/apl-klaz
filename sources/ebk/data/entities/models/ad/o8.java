package ebk.data.entities.models.ad;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o8 implements kotlinx.serialization.internal.b0 {
    public static final o8 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        o8 o8Var = new o8();
        a = o8Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.SearchResultsMetadataJson", o8Var, 3);
        b1Var.k("title", true);
        b1Var.k("dominant-category-id", true);
        b1Var.k("overridden-by-semantic-search", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) q8.d[0].getValue()), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.o1.a), kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = q8.d;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        ebk.data.entities.models.o4 o4Var = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
                i |= 1;
            } else if (iN == 1) {
                str = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new q8(i, o4Var, str, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        q8 q8Var = (q8) obj;
        q8Var.getClass();
        boolean z = q8Var.c;
        String str = q8Var.b;
        ebk.data.entities.models.o4 o4Var = q8Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = q8.d;
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), o4Var);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.o1.a, str);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 2, z);
        }
        bVarB.c(eVar);
    }
}
