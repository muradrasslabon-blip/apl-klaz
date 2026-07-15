package ebk.ui.post_ad.state.view;

import androidx.transition.l0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements kotlinx.serialization.internal.b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.ui.post_ad.state.view.BundleDurationItemViewState", gVar, 5);
        b1Var.k("id", false);
        b1Var.k("title", false);
        b1Var.k("priceAmount", false);
        b1Var.k("pricePeriod", false);
        b1Var.k("isDefaultSelected", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        boolean zX = false;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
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
            } else if (iN == 2) {
                strM3 = aVarB.m(eVar, 2);
                i |= 4;
            } else if (iN == 3) {
                strM4 = aVarB.m(eVar, 3);
                i |= 8;
            } else {
                if (iN != 4) {
                    l0.e(iN);
                    return null;
                }
                zX = aVarB.x(eVar, 4);
                i |= 16;
            }
        }
        aVarB.c(eVar);
        return new i(strM, strM2, strM3, strM4, zX, i);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = iVar.a;
        boolean z = iVar.e;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, iVar.b);
        bVarB.B(eVar, 2, iVar.c);
        bVarB.B(eVar, 3, iVar.d);
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 4, z);
        }
        bVarB.c(eVar);
    }
}
