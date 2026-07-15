package ebk.ui.post_ad.drafts;

import kotlinx.serialization.internal.b1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s implements kotlinx.serialization.internal.b0 {
    public static final s a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        s sVar = new s();
        a = sVar;
        b1 b1Var = new b1("ebk.ui.post_ad.drafts.DraftsApiFallback", sVar, 2);
        b1Var.k("fallbackKey", true);
        b1Var.k("fallbackDisplayInfo", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{u.c[0].getValue(), v.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = u.c;
        boolean z = true;
        int i = 0;
        k kVar = null;
        FallbackDisplayInfo fallbackDisplayInfo = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                kVar = (k) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), kVar);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                fallbackDisplayInfo = (FallbackDisplayInfo) aVarB.D(eVar, 1, v.a, fallbackDisplayInfo);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new u(i, kVar, fallbackDisplayInfo);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        u uVar = (u) obj;
        uVar.getClass();
        k kVar = uVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = u.c;
        if (bVarB.q(eVar) || kVar != k.NONE) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), kVar);
        }
        bVarB.g(eVar, 1, v.a, uVar.b);
        bVarB.c(eVar);
    }
}
