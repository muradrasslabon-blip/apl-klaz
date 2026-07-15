package ebk.data.entities.models.bundle;

import com.adjust.sdk.plugin.AdjustSociomantic;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o0 implements kotlinx.serialization.internal.b0 {
    public static final o0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        o0 o0Var = new o0();
        a = o0Var;
        b1 b1Var = new b1("ebk.data.entities.models.bundle.BundlePriceDomain", o0Var, 2);
        b1Var.k(AdjustSociomantic.SCMAmount, false);
        b1Var.k("periodicityDescription", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{p.a, o1.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        AmountDomain amountDomain = null;
        String strM = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                amountDomain = (AmountDomain) aVarB.D(eVar, 0, p.a, amountDomain);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                strM = aVarB.m(eVar, 1);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new BundlePriceDomain(i, amountDomain, strM);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        BundlePriceDomain bundlePriceDomain = (BundlePriceDomain) obj;
        bundlePriceDomain.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.g(eVar, 0, p.a, bundlePriceDomain.a);
        bVarB.B(eVar, 1, bundlePriceDomain.b);
        bVarB.c(eVar);
    }
}
