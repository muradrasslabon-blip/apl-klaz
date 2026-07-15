package ebk.ui.post_ad.state.view;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m implements kotlinx.serialization.internal.b0 {
    public static final m a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m mVar = new m();
        a = mVar;
        b1 b1Var = new b1("ebk.ui.post_ad.state.view.BundleItemViewState", mVar, 8);
        b1Var.k("id", false);
        b1Var.k("title", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("isRecommended", true);
        b1Var.k("isFree", true);
        b1Var.k("hint", true);
        b1Var.k("durations", true);
        b1Var.k("details", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(j.a);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(d.a);
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, gVar, gVar, bVarD, bVarD2, bVarD3};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        Object obj = null;
        boolean z = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str = null;
        l lVar = null;
        f fVar = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    zX = aVarB.x(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    zX2 = aVarB.x(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    str = (String) aVarB.A(eVar, 5, o1.a, str);
                    i |= 32;
                    break;
                case 6:
                    lVar = (l) aVarB.A(eVar, 6, j.a, lVar);
                    i |= 64;
                    break;
                case 7:
                    fVar = (f) aVarB.A(eVar, 7, d.a, fVar);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new o(i, strM, strM2, strM3, zX, zX2, str, lVar, fVar);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        o oVar = (o) obj;
        oVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = oVar.a;
        f fVar = oVar.h;
        l lVar = oVar.g;
        String str2 = oVar.f;
        boolean z = oVar.e;
        boolean z2 = oVar.d;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, oVar.b);
        bVarB.B(eVar, 2, oVar.c);
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 3, z2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 4, z);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 5, o1.a, str2);
        }
        if (bVarB.q(eVar) || lVar != null) {
            bVarB.k(eVar, 6, j.a, lVar);
        }
        if (bVarB.q(eVar) || fVar != null) {
            bVarB.k(eVar, 7, d.a, fVar);
        }
        bVarB.c(eVar);
    }
}
