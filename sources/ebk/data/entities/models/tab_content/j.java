package ebk.data.entities.models.tab_content;

import ebk.data.entities.models.tab_content.FilterOption;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements kotlinx.serialization.internal.b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        b1 b1Var = new b1("Chips", jVar, 5);
        b1Var.k("id", false);
        b1Var.k("localizedLabel", true);
        b1Var.k("options", false);
        b1Var.k("selectedValues", true);
        b1Var.k("isAttribute", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = FilterOption.Chips.g;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[2].getValue(), hVarArr[3].getValue(), kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = FilterOption.Chips.g;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        String strM = null;
        String str = null;
        List list = null;
        List list2 = null;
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
                list2 = (List) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list2);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new FilterOption.Chips(i, strM, str, list, list2, zX);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        FilterOption.Chips chips = (FilterOption.Chips) obj;
        chips.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = FilterOption.Chips.g;
        String str = chips.b;
        boolean z = chips.f;
        List list = chips.e;
        String str2 = chips.c;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 1, o1.a, str2);
        }
        bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), chips.d);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 4, z);
        }
        bVarB.c(eVar);
    }
}
