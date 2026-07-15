package ebk.data.entities.models.bundle;

import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements kotlinx.serialization.internal.b0 {
    public static final j0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j0 j0Var = new j0();
        a = j0Var;
        b1 b1Var = new b1("ebk.data.entities.models.bundle.BundleOptionsDomain", j0Var, 2);
        b1Var.k("title", false);
        b1Var.k("optionsList", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{o1.a, BundleOptionsDomain.c[1].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = BundleOptionsDomain.c;
        boolean z = true;
        int i = 0;
        String strM = null;
        List list = null;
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
                list = (List) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), list);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new BundleOptionsDomain(strM, i, list);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        BundleOptionsDomain bundleOptionsDomain = (BundleOptionsDomain) obj;
        bundleOptionsDomain.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = BundleOptionsDomain.c;
        bVarB.B(eVar, 0, bundleOptionsDomain.a);
        bVarB.g(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), bundleOptionsDomain.b);
        bVarB.c(eVar);
    }
}
