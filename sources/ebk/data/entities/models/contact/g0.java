package ebk.data.entities.models.contact;

import androidx.transition.l0;
import java.util.Map;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g0 implements kotlinx.serialization.internal.b0 {
    public static final g0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g0 g0Var = new g0();
        a = g0Var;
        b1 b1Var = new b1("ebk.data.entities.models.contact.LegalDisclaimerResponse", g0Var, 3);
        b1Var.k("text", true);
        b1Var.k("extension", true);
        b1Var.k("links", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1.a), io.ktor.utils.io.charsets.b.d(y.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) i0.d[2].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = i0.d;
        boolean z = true;
        int i = 0;
        String str = null;
        a0 a0Var = null;
        Map map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                a0Var = (a0) aVarB.A(eVar, 1, y.a, a0Var);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                map = (Map) aVarB.A(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new i0(i, str, a0Var, map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i0 i0Var = (i0) obj;
        i0Var.getClass();
        Map map = i0Var.c;
        a0 a0Var = i0Var.b;
        String str = i0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = i0.d;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.k(eVar, 0, o1.a, str);
        }
        if (bVarB.q(eVar) || a0Var != null) {
            bVarB.k(eVar, 1, y.a, a0Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, kotlin.collections.h0.a)) {
            bVarB.k(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map);
        }
        bVarB.c(eVar);
    }
}
