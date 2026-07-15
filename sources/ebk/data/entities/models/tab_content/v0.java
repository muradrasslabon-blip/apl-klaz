package ebk.data.entities.models.tab_content;

import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v0 implements kotlinx.serialization.internal.b0 {
    public static final v0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        v0 v0Var = new v0();
        a = v0Var;
        b1 b1Var = new b1("ebk.data.entities.models.tab_content.TabPageContent", v0Var, 6);
        b1Var.k("id", true);
        b1Var.k("userId", true);
        b1Var.k("sections", true);
        b1Var.k("searchEntry", true);
        b1Var.k("preferences", true);
        b1Var.k("contentBlocks", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = x0.g;
        return new kotlinx.serialization.b[]{o1.a, kotlinx.serialization.internal.j0.a, hVarArr[2].getValue(), l0.a, i0.a, hVarArr[5].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = x0.g;
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        List list = null;
        SearchEntry searchEntry = null;
        k0 k0Var = null;
        List list2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    iK = aVarB.k(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                    i |= 4;
                    break;
                case 3:
                    searchEntry = (SearchEntry) aVarB.D(eVar, 3, l0.a, searchEntry);
                    i |= 8;
                    break;
                case 4:
                    k0Var = (k0) aVarB.D(eVar, 4, i0.a, k0Var);
                    i |= 16;
                    break;
                case 5:
                    list2 = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list2);
                    i |= 32;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new x0(i, strM, iK, list, searchEntry, k0Var, list2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        x0 x0Var = (x0) obj;
        x0Var.getClass();
        List list = x0Var.f;
        k0 k0Var = x0Var.e;
        SearchEntry searchEntry = x0Var.d;
        List list2 = x0Var.c;
        int i = x0Var.b;
        String str = x0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = x0.g;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 0, str);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(1, i, eVar);
        }
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(searchEntry, new SearchEntry())) {
            bVarB.g(eVar, 3, l0.a, searchEntry);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(k0Var, new k0())) {
            bVarB.g(eVar, 4, i0.a, k0Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
