package ebk.data.entities.models.gdpr2;

import java.util.Map;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements kotlinx.serialization.internal.b0 {
    public static final s a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        s sVar = new s();
        a = sVar;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2DataRetention", sVar, 3);
        b1Var.k("stdRetention", true);
        b1Var.k("purposes", true);
        b1Var.k("specialPurposes", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = u.d;
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.j0.a, hVarArr[1].getValue(), hVarArr[2].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = u.d;
        boolean z = true;
        int i = 0;
        int iK = 0;
        Map map = null;
        Map map2 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                iK = aVarB.k(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                map = (Map) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), map);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                map2 = (Map) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map2);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new u(i, iK, map, map2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        u uVar = (u) obj;
        uVar.getClass();
        Map map = uVar.c;
        Map map2 = uVar.b;
        int i = uVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = u.d;
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(0, i, eVar);
        }
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.h0 h0Var = kotlin.collections.h0.a;
        if (zQ || !kotlin.jvm.internal.n.d(map2, h0Var)) {
            bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), map2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, h0Var)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), map);
        }
        bVarB.c(eVar);
    }
}
