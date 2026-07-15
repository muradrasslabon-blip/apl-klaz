package ebk.data.entities.models.ad;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e6 implements kotlinx.serialization.internal.b0 {
    public static final e6 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e6 e6Var = new e6();
        a = e6Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.PagedListAdsResponse.SearchOptionsJson", e6Var, 4);
        b1Var.k("q", true);
        b1Var.k("categoryId", true);
        b1Var.k("sortType", true);
        b1Var.k("adType", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = g6.e;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = g6.e;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                list = (List) aVarB.A(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            } else if (iN == 2) {
                str2 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str2);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str3 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str3);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new g6(i, str, str2, str3, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g6 g6Var = (g6) obj;
        g6Var.getClass();
        String str = g6Var.d;
        String str2 = g6Var.c;
        List list = g6Var.b;
        String str3 = g6Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = g6.e;
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 0, kotlinx.serialization.internal.o1.a, str3);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.o1.a, str);
        }
        bVarB.c(eVar);
    }
}
