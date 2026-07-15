package ebk.data.entities.models.post_ad_ai;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements b0 {
    public static final p a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        p pVar = new p();
        a = pVar;
        b1 b1Var = new b1("ebk.data.entities.models.post_ad_ai.PostAdAIGenerationResponse", pVar, 4);
        b1Var.k("title", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k(AdjustSociomantic.SCMCategory, false);
        b1Var.k("abTestGroup", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j.a), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        l lVar = null;
        String str3 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                str2 = (String) aVarB.A(eVar, 1, o1.a, str2);
                i |= 2;
            } else if (iN == 2) {
                lVar = (l) aVarB.A(eVar, 2, j.a, lVar);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                str3 = (String) aVarB.A(eVar, 3, o1.a, str3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new r(i, str, str2, lVar, str3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        r rVar = (r) obj;
        rVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        o1 o1Var = o1.a;
        bVarB.k(eVar, 0, o1Var, rVar.a);
        bVarB.k(eVar, 1, o1Var, rVar.b);
        bVarB.k(eVar, 2, j.a, rVar.c);
        bVarB.k(eVar, 3, o1Var, rVar.d);
        bVarB.c(eVar);
    }
}
