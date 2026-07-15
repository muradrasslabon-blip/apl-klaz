package ebk.data.entities.models.tab_content;

import ebk.data.entities.models.tag.Tag;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l0 implements kotlinx.serialization.internal.b0 {
    public static final l0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l0 l0Var = new l0();
        a = l0Var;
        b1 b1Var = new b1("ebk.data.entities.models.tab_content.SearchEntry", l0Var, 5);
        b1Var.k("localizedLabel", true);
        b1Var.k("categoryId", true);
        b1Var.k("filterOptions", true);
        b1Var.k("tag", true);
        b1Var.k("children", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = SearchEntry.f;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[2].getValue(), io.ktor.utils.io.charsets.b.d(ebk.data.entities.models.tag.a.a), io.ktor.utils.io.charsets.b.d(n0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = SearchEntry.f;
        boolean z = true;
        int i = 0;
        String strM = null;
        String str = null;
        List list = null;
        Tag tag = null;
        SearchEntryChildren searchEntryChildren = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                str = (String) aVarB.A(eVar, 1, o1.a, str);
                i |= 2;
            } else if (iN == 2) {
                list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                i |= 4;
            } else if (iN == 3) {
                tag = (Tag) aVarB.A(eVar, 3, ebk.data.entities.models.tag.a.a, tag);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                searchEntryChildren = (SearchEntryChildren) aVarB.A(eVar, 4, n0.a, searchEntryChildren);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new SearchEntry(i, strM, str, list, tag, searchEntryChildren);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        SearchEntry searchEntry = (SearchEntry) obj;
        searchEntry.getClass();
        SearchEntryChildren searchEntryChildren = searchEntry.e;
        Tag tag = searchEntry.d;
        List list = searchEntry.c;
        String str = searchEntry.b;
        String str2 = searchEntry.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = SearchEntry.f;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 0, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 1, o1.a, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
        }
        if (bVarB.q(eVar) || tag != null) {
            bVarB.k(eVar, 3, ebk.data.entities.models.tag.a.a, tag);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(searchEntryChildren, new SearchEntryChildren())) {
            bVarB.k(eVar, 4, n0.a, searchEntryChildren);
        }
        bVarB.c(eVar);
    }
}
