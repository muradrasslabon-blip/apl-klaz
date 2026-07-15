package de.kleinanzeigen.liberty.platinum.model;

import androidx.transition.l0;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements kotlinx.serialization.internal.b0 {
    public static final x a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x xVar = new x();
        a = xVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.platinum.model.TrackingValues", xVar, 4);
        b1Var.k("libertyAttributionCodeApp", false);
        b1Var.k("labsTest", false);
        b1Var.k("platinumTestVariant", true);
        b1Var.k("trackingKeys", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = z.e;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), hVarArr[2].getValue(), hVarArr[3].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = z.e;
        boolean z = true;
        int i = 0;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                i |= 1;
            } else if (iN == 1) {
                list2 = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list2);
                i |= 2;
            } else if (iN == 2) {
                list3 = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list3);
                i |= 4;
            } else {
                if (iN != 3) {
                    l0.e(iN);
                    return null;
                }
                list4 = (List) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list4);
                i |= 8;
            }
        }
        aVarB.c(eVar);
        return new z(i, list, list2, list3, list4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        z zVar = (z) obj;
        zVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = z.e;
        kotlinx.serialization.b bVar = (kotlinx.serialization.b) hVarArr[0].getValue();
        List list = zVar.a;
        List list2 = zVar.d;
        List list3 = zVar.c;
        bVarB.g(eVar, 0, bVar, list);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), zVar.b);
        boolean zQ = bVarB.q(eVar);
        g0 g0Var = g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list3, g0Var)) {
            bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list2);
        }
        bVarB.c(eVar);
    }
}
