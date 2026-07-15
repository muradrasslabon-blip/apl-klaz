package ebk.data.entities.models.biz_subscription;

import com.adjust.sdk.plugin.AdjustSociomantic;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements kotlinx.serialization.internal.b0 {
    public static final r a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        r rVar = new r();
        a = rVar;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.CategoryAds", rVar, 2);
        b1Var.k(AdjustSociomantic.SCMCategory, true);
        b1Var.k("viewableAds", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                iK = aVarB.k(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new t(i, strM, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        t tVar = (t) obj;
        tVar.getClass();
        int i = tVar.b;
        String str = tVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 0, str);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(1, i, eVar);
        }
        bVarB.c(eVar);
    }
}
