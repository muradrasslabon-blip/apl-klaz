package ebk.data.entities.models;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements kotlinx.serialization.internal.b0 {
    public static final f0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        f0 f0Var = new f0();
        a = f0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.CategorySuggestion", f0Var, 5);
        b1Var.k("categoryId", false);
        b1Var.k("categoryLocalizedName", false);
        b1Var.k("title", false);
        b1Var.k("subtitle", false);
        b1Var.k("attributes", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = h0.f;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[4].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = h0.f;
        boolean z = true;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Map map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str);
                i |= 1;
            } else if (iN == 1) {
                str2 = (String) aVarB.A(eVar, 1, kotlinx.serialization.internal.o1.a, str2);
                i |= 2;
            } else if (iN == 2) {
                str3 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str3);
                i |= 4;
            } else if (iN == 3) {
                str4 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str4);
                i |= 8;
            } else {
                if (iN != 4) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                map = (Map) aVarB.A(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new h0(i, str, str2, str3, str4, map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        h0 h0Var = (h0) obj;
        h0Var.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = h0.f;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        bVarB.k(eVar, 0, o1Var, h0Var.a);
        bVarB.k(eVar, 1, o1Var, h0Var.b);
        bVarB.k(eVar, 2, o1Var, h0Var.c);
        bVarB.k(eVar, 3, o1Var, h0Var.d);
        bVarB.k(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), h0Var.e);
        bVarB.c(eVar);
    }
}
