package ebk.ui.post_ad.drafts;

import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q implements kotlinx.serialization.internal.b0 {
    public static final q a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q qVar = new q();
        a = qVar;
        b1 b1Var = new b1("ebk.ui.post_ad.drafts.DraftShippingOption", qVar, 2);
        b1Var.k("shippingOptionId", false);
        b1Var.k("priceInEuroCents", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1.a), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.j0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        String str = null;
        Integer num = null;
        while (z) {
            int iN = aVarB.n(eVar);
            if (iN == -1) {
                z = false;
            } else if (iN == 0) {
                str = (String) aVarB.A(eVar, 0, o1.a, str);
                i |= 1;
            } else {
                if (iN != 1) {
                    androidx.transition.l0.e(iN);
                    return null;
                }
                num = (Integer) aVarB.A(eVar, 1, kotlinx.serialization.internal.j0.a, num);
                i |= 2;
            }
        }
        aVarB.c(eVar);
        return new DraftShippingOption(str, i, num);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        DraftShippingOption draftShippingOption = (DraftShippingOption) obj;
        draftShippingOption.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        o1 o1Var = o1.a;
        String str = draftShippingOption.a;
        Integer num = draftShippingOption.b;
        bVarB.k(eVar, 0, o1Var, str);
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 1, kotlinx.serialization.internal.j0.a, num);
        }
        bVarB.c(eVar);
    }
}
