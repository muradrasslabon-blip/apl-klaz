package ebk.data.entities.models.tab_content;

import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n0 implements kotlinx.serialization.internal.b0 {
    public static final n0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n0 n0Var = new n0();
        a = n0Var;
        b1 b1Var = new b1("ebk.data.entities.models.tab_content.SearchEntryChildren", n0Var, 3);
        b1Var.k("items", true);
        b1Var.k("localizedLabel", true);
        b1Var.k("selectedCategory", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{SearchEntryChildren.d[0].getValue(), io.ktor.utils.io.charsets.b.d(o1.a), kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = SearchEntryChildren.d;
        boolean z = true;
        int i = 0;
        int iK = 0;
        List list = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else if (iN == 1) {
                str = (String) aVarB.A(eVar, 1, o1.a, str);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iK = aVarB.k(eVar, 2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new SearchEntryChildren(list, i, str, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SearchEntryChildren searchEntryChildren = (SearchEntryChildren) obj;
        searchEntryChildren.getClass();
        int i = searchEntryChildren.c;
        String str = searchEntryChildren.b;
        List list = searchEntryChildren.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = SearchEntryChildren.d;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, o1.a, str);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(2, i, eVar);
        }
        bVarB.c(eVar);
    }
}
