package ebk.data.entities.models.ad;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t6 implements kotlinx.serialization.internal.b0 {
    public static final t6 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t6 t6Var = new t6();
        a = t6Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ad.Picture", t6Var, 4);
        b1Var.k("link", true);
        b1Var.k("viewport", true);
        b1Var.k("title", true);
        b1Var.k("tags", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{v6.e[0].getValue(), io.ktor.utils.io.charsets.b.d(h9.a), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.o1.a), b7.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = v6.e;
        boolean z = true;
        int i = 0;
        List list = null;
        j9 j9Var = null;
        String str = null;
        d7 d7Var = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else if (iN == 1) {
                j9Var = (j9) aVarB.A(eVar, 1, h9.a, j9Var);
                i |= 2;
            } else if (iN == 2) {
                str = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str);
                i |= 4;
            } else {
                if (iN != 3) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                d7Var = (d7) aVarB.D(eVar, 3, b7.a, d7Var);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new v6(i, list, j9Var, str, d7Var);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        v6 v6Var = (v6) obj;
        v6Var.getClass();
        d7 d7Var = v6Var.d;
        String str = v6Var.c;
        j9 j9Var = v6Var.b;
        List list = v6Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = v6.e;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
        }
        if (bVarB.q(eVar) || j9Var != null) {
            bVarB.k(eVar, 1, h9.a, j9Var);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, kotlinx.serialization.internal.o1.a, str);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(d7Var, new d7())) {
            bVarB.g(eVar, 3, b7.a, d7Var);
        }
        bVarB.c(eVar);
    }
}
