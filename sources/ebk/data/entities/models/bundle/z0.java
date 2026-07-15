package ebk.data.entities.models.bundle;

import com.adjust.sdk.plugin.AdjustSociomantic;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z0 implements kotlinx.serialization.internal.b0 {
    public static final z0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z0 z0Var = new z0();
        a = z0Var;
        b1 b1Var = new b1("ebk.data.entities.models.bundle.FeatureItemDomain", z0Var, 3);
        b1Var.k("title", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("hint", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                strM = aVarB.m(eVar, 0);
                i |= 1;
            } else if (iN == 1) {
                strM2 = aVarB.m(eVar, 1);
                i |= 2;
            } else {
                if (iN != 2) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                str = (String) aVarB.A(eVar, 2, o1.a, str);
                i |= 4;
            }
        }
        aVarB.c(eVar);
        return new FeatureItemDomain(i, strM, strM2, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        FeatureItemDomain featureItemDomain = (FeatureItemDomain) obj;
        featureItemDomain.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, featureItemDomain.a);
        bVarB.B(eVar, 1, featureItemDomain.b);
        bVarB.k(eVar, 2, o1.a, featureItemDomain.c);
        bVarB.c(eVar);
    }
}
