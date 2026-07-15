package ebk.data.entities.models.post_ad_ai;

import androidx.transition.l0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.post_ad_ai.PostAdAIGenerationAttribute", aVar, 3);
        b1Var.k("categoryId", false);
        b1Var.k("attributeInternalInfo", false);
        b1Var.k("attributeLocalizedInfo", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(j0.a), d.a, g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        Integer num = null;
        f fVar = null;
        i iVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                num = (Integer) aVarB.A(eVar, 0, j0.a, num);
                i |= 1;
            } else if (iN == 1) {
                fVar = (f) aVarB.D(eVar, 1, d.a, fVar);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                iVar = (i) aVarB.D(eVar, 2, g.a, iVar);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new c(i, num, fVar, iVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.k(eVar, 0, j0.a, cVar.a);
        bVarB.g(eVar, 1, d.a, cVar.b);
        bVarB.g(eVar, 2, g.a, cVar.c);
        bVarB.c(eVar);
    }
}
