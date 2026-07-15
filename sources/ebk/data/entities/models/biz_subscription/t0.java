package ebk.data.entities.models.biz_subscription;

import java.util.List;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t0 implements kotlinx.serialization.internal.b0 {
    public static final t0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t0 t0Var = new t0();
        a = t0Var;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.TierProduct", t0Var, 2);
        b1Var.k("tier", true);
        b1Var.k("adQuotaPrices", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = v0.c;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[0].getValue()), hVarArr[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = v0.c;
        boolean z = true;
        int i = 0;
        s0 s0Var = null;
        List list = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                s0Var = (s0) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), s0Var);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new v0(i, s0Var, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        v0 v0Var = (v0) obj;
        v0Var.getClass();
        List list = v0Var.b;
        s0 s0Var = v0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = v0.c;
        if (bVarB.q(eVar) || s0Var != null) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), s0Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, kotlin.collections.g0.a)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
        }
        bVarB.c(eVar);
    }
}
