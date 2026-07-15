package ebk.data.entities.models;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k0 implements kotlinx.serialization.internal.b0 {
    public static final k0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k0 k0Var = new k0();
        a = k0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.ClickableOptionsMapWrapper", k0Var, 1);
        b1Var.k("clickableOptions", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) ClickableOptionsMapWrapper.b[0].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = ClickableOptionsMapWrapper.b;
        boolean z = true;
        int i = 0;
        Map map = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else {
                if (iN != 0) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                map = (Map) aVarB.A(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), map);
                i = 1;
            }
        }
        aVarB.c(eVar);
        return new ClickableOptionsMapWrapper(i, map);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        ClickableOptionsMapWrapper clickableOptionsMapWrapper = (ClickableOptionsMapWrapper) obj;
        clickableOptionsMapWrapper.getClass();
        Map map = clickableOptionsMapWrapper.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = ClickableOptionsMapWrapper.b;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, kotlin.collections.h0.a)) {
            bVarB.k(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), map);
        }
        bVarB.c(eVar);
    }
}
