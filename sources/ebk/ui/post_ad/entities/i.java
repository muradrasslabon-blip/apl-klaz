package ebk.ui.post_ad.entities;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements kotlinx.serialization.internal.b0 {
    public static final i a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i iVar = new i();
        a = iVar;
        b1 b1Var = new b1("ebk.ui.post_ad.entities.PostAdUserBehavior", iVar, 15);
        b1Var.k("userSelectedCategoryExplicitly", true);
        b1Var.k("userSelectedPriceTypeExplicitly", true);
        b1Var.k("userSelectedShippingOptionsExplicitly", true);
        b1Var.k("manuallySelectedAttributeIds", true);
        b1Var.k("userReOrderedImages", true);
        b1Var.k("userSelectedAttributeExplicitly", true);
        b1Var.k("recommendedPackageSize", true);
        b1Var.k("userExplicitBuyNowSelection", true);
        b1Var.k("zeroImagesHintSeen", true);
        b1Var.k("userDismissedImprintDialog", true);
        b1Var.k("userClickedSubmitWithInvalidImprint", true);
        b1Var.k("hasCanceledPayment", true);
        b1Var.k("userPostedAdWithShippingWhileStatingOtherwise", true);
        b1Var.k("userCompletedBundleSelection", true);
        b1Var.k("zeroOnSiteFeaturesHintSeen", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = k.p;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{gVar, gVar, gVar, hVarArr[3].getValue(), gVar, gVar, o1Var, io.ktor.utils.io.charsets.b.d(gVar), gVar, gVar, gVar, gVar, io.ktor.utils.io.charsets.b.d(o1Var), gVar, gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = k.p;
        String str = null;
        boolean z = true;
        Boolean bool = null;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        List list = null;
        boolean zX4 = false;
        boolean zX5 = false;
        String strM = null;
        boolean zX6 = false;
        boolean zX7 = false;
        boolean zX8 = false;
        boolean zX9 = false;
        boolean zX10 = false;
        boolean zX11 = false;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    zX = aVarB.x(eVar, 0);
                    i |= 1;
                    break;
                case 1:
                    zX2 = aVarB.x(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    zX3 = aVarB.x(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    list = (List) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list);
                    i |= 8;
                    break;
                case 4:
                    zX4 = aVarB.x(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    zX5 = aVarB.x(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    bool = (Boolean) aVarB.A(eVar, 7, kotlinx.serialization.internal.g.a, bool);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    zX6 = aVarB.x(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    zX7 = aVarB.x(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    zX8 = aVarB.x(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    zX9 = aVarB.x(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                case 12:
                    str = (String) aVarB.A(eVar, 12, o1.a, str);
                    i |= 4096;
                    break;
                case 13:
                    zX10 = aVarB.x(eVar, 13);
                    i |= 8192;
                    break;
                case 14:
                    zX11 = aVarB.x(eVar, 14);
                    i |= 16384;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new k(i, zX, zX2, zX3, list, zX4, zX5, strM, bool, zX6, zX7, zX8, zX9, str, zX10, zX11);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        boolean z;
        k kVar = (k) obj;
        kVar.getClass();
        boolean z2 = kVar.o;
        boolean z3 = kVar.n;
        String str = kVar.m;
        boolean z4 = kVar.l;
        boolean z5 = kVar.k;
        boolean z6 = kVar.j;
        boolean z7 = kVar.i;
        Boolean bool = kVar.h;
        String str2 = kVar.g;
        boolean z8 = kVar.f;
        boolean z9 = kVar.e;
        List list = kVar.d;
        boolean z10 = kVar.c;
        boolean z11 = kVar.b;
        boolean z12 = kVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = k.p;
        if (bVarB.q(eVar) || z12) {
            z = z3;
            bVarB.z(eVar, 0, z12);
        } else {
            z = z3;
        }
        if (bVarB.q(eVar) || z11) {
            bVarB.z(eVar, 1, z11);
        }
        if (bVarB.q(eVar) || z10) {
            bVarB.z(eVar, 2, z10);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0.a)) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), list);
        }
        if (bVarB.q(eVar) || z9) {
            bVarB.z(eVar, 4, z9);
        }
        if (bVarB.q(eVar) || z8) {
            bVarB.z(eVar, 5, z8);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 6, str2);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 7, kotlinx.serialization.internal.g.a, bool);
        }
        if (bVarB.q(eVar) || z7) {
            bVarB.z(eVar, 8, z7);
        }
        if (bVarB.q(eVar) || z6) {
            bVarB.z(eVar, 9, z6);
        }
        if (bVarB.q(eVar) || z5) {
            bVarB.z(eVar, 10, z5);
        }
        if (bVarB.q(eVar) || z4) {
            bVarB.z(eVar, 11, z4);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 12, o1.a, str);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 13, z);
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 14, z2);
        }
        bVarB.c(eVar);
    }
}
