package ebk.ui.post_ad.entities;

import androidx.transition.l0;
import ebk.data.entities.models.Category;
import java.util.List;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements kotlinx.serialization.internal.b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.ui.post_ad.entities.CategoryPath", aVar, 3);
        b1Var.k("categoryL1", false);
        b1Var.k("categoryL2", false);
        b1Var.k("attributes", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = CategoryPath.d;
        ebk.data.entities.serializers.c cVar = ebk.data.entities.serializers.c.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(cVar), io.ktor.utils.io.charsets.b.d(cVar), hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = CategoryPath.d;
        boolean z = true;
        int i = 0;
        Category category = null;
        Category category2 = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                category = (Category) aVarB.A(eVar, 0, ebk.data.entities.serializers.c.a, category);
                i |= 1;
            } else if (iN == 1) {
                category2 = (Category) aVarB.A(eVar, 1, ebk.data.entities.serializers.c.a, category2);
                i |= 2;
            } else {
                if (iN != 2) {
                    l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new CategoryPath(i, category, category2, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        CategoryPath categoryPath = (CategoryPath) obj;
        categoryPath.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = CategoryPath.d;
        ebk.data.entities.serializers.c cVar = ebk.data.entities.serializers.c.a;
        bVarB.k(eVar, 0, cVar, categoryPath.a);
        bVarB.k(eVar, 1, cVar, categoryPath.b);
        bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), categoryPath.c);
        bVarB.c(eVar);
    }
}
