package ebk.data.entities.models.bundle;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements kotlinx.serialization.internal.b0 {
    public static final u a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        u uVar = new u();
        a = uVar;
        b1 b1Var = new b1("ebk.data.entities.models.bundle.BundleDomain", uVar, 8);
        b1Var.k("id", false);
        b1Var.k("title", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("hint", false);
        b1Var.k("isRecommended", false);
        b1Var.k("isDefault", false);
        b1Var.k("options", false);
        b1Var.k("features", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(j0.a);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(z.a);
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, bVarD, gVar, gVar, bVarD2, bVarD3};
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
        BundleOptionsDomain bundleOptionsDomain = null;
        BundleFeaturesDomain bundleFeaturesDomain = null;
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
                    str = (String) aVarB.A(eVar, 3, o1.a, str);
                    i |= 8;
                    break;
                case 4:
                    zX = aVarB.x(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    zX2 = aVarB.x(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    bundleOptionsDomain = (BundleOptionsDomain) aVarB.A(eVar, 6, j0.a, bundleOptionsDomain);
                    i |= 64;
                    break;
                case 7:
                    bundleFeaturesDomain = (BundleFeaturesDomain) aVarB.A(eVar, 7, z.a, bundleFeaturesDomain);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new BundleDomain(i, strM, strM2, strM3, str, zX, zX2, bundleOptionsDomain, bundleFeaturesDomain);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        BundleDomain bundleDomain = (BundleDomain) obj;
        bundleDomain.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        bVarB.B(eVar, 0, bundleDomain.a);
        bVarB.B(eVar, 1, bundleDomain.b);
        bVarB.B(eVar, 2, bundleDomain.c);
        bVarB.k(eVar, 3, o1.a, bundleDomain.d);
        bVarB.z(eVar, 4, bundleDomain.e);
        bVarB.z(eVar, 5, bundleDomain.f);
        bVarB.k(eVar, 6, j0.a, bundleDomain.g);
        bVarB.k(eVar, 7, z.a, bundleDomain.h);
        bVarB.c(eVar);
    }
}
