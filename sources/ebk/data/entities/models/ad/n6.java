package ebk.data.entities.models.ad;

import com.adjust.sdk.plugin.AdjustSociomantic;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n6 implements kotlinx.serialization.internal.b0 {
    public static final n6 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n6 n6Var = new n6();
        a = n6Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.ParentJson", n6Var, 6);
        b1Var.k("id", true);
        b1Var.k("title", true);
        b1Var.k("address", true);
        b1Var.k(AdjustSociomantic.SCMSalePrice, true);
        b1Var.k("pictures", true);
        b1Var.k("attributes", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = p6.g;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.o1.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(h.a), io.ktor.utils.io.charsets.b.d(n7.a), io.ktor.utils.io.charsets.b.d(e7.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[5].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = p6.g;
        boolean z = true;
        int i = 0;
        ebk.data.entities.models.o4 o4Var = null;
        j jVar = null;
        g7 g7Var = null;
        p7 p7Var = null;
        String str = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    o4Var = (ebk.data.entities.models.o4) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var);
                    i |= 2;
                    break;
                case 2:
                    jVar = (j) aVarB.A(eVar, 2, h.a, jVar);
                    i |= 4;
                    break;
                case 3:
                    p7Var = (p7) aVarB.A(eVar, 3, n7.a, p7Var);
                    i |= 8;
                    break;
                case 4:
                    g7Var = (g7) aVarB.A(eVar, 4, e7.a, g7Var);
                    i |= 16;
                    break;
                case 5:
                    list = (List) aVarB.A(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new p6(i, o4Var, jVar, g7Var, p7Var, str, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        p6 p6Var = (p6) obj;
        p6Var.getClass();
        List list = p6Var.f;
        g7 g7Var = p6Var.e;
        p7 p7Var = p6Var.d;
        j jVar = p6Var.c;
        ebk.data.entities.models.o4 o4Var = p6Var.b;
        String str = p6Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = p6.g;
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str);
        }
        if (bVarB.q(eVar) || o4Var != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), o4Var);
        }
        if (bVarB.q(eVar) || jVar != null) {
            bVarB.k(eVar, 2, h.a, jVar);
        }
        if (bVarB.q(eVar) || p7Var != null) {
            bVarB.k(eVar, 3, n7.a, p7Var);
        }
        if (bVarB.q(eVar) || g7Var != null) {
            bVarB.k(eVar, 4, e7.a, g7Var);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
