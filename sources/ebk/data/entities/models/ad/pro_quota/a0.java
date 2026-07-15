package ebk.data.entities.models.ad.pro_quota;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a0 implements kotlinx.serialization.internal.b0 {
    public static final a0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a0 a0Var = new a0();
        a = a0Var;
        b1 b1Var = new b1("ebk.data.entities.models.ad.pro_quota.UsageCategory", a0Var, 10);
        b1Var.k(AdjustSociomantic.SCMCategory, true);
        b1Var.k("liveAds", true);
        b1Var.k("newAds", true);
        b1Var.k("liveParentAds", true);
        b1Var.k("newParentAds", true);
        b1Var.k("liveChildAds", true);
        b1Var.k("newChildAds", true);
        b1Var.k("livePaidAds", true);
        b1Var.k("newPaidAds", true);
        b1Var.k("viewableAds", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1.a), j0Var, j0Var, j0Var, j0Var, j0Var, j0Var, j0Var, j0Var, j0Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        int iK6 = 0;
        int iK7 = 0;
        int iK8 = 0;
        int iK9 = 0;
        String str = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) aVarB.A(eVar, 0, o1.a, str);
                    i |= 1;
                    break;
                case 1:
                    iK = aVarB.k(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    iK2 = aVarB.k(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    iK3 = aVarB.k(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    iK4 = aVarB.k(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    iK5 = aVarB.k(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    iK6 = aVarB.k(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    iK7 = aVarB.k(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    iK8 = aVarB.k(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    iK9 = aVarB.k(eVar, 9);
                    i |= 512;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new c0(i, str, iK, iK2, iK3, iK4, iK5, iK6, iK7, iK8, iK9);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        c0 c0Var = (c0) obj;
        c0Var.getClass();
        int i = c0Var.j;
        int i2 = c0Var.i;
        int i3 = c0Var.h;
        int i4 = c0Var.g;
        int i5 = c0Var.f;
        int i6 = c0Var.e;
        int i7 = c0Var.d;
        int i8 = c0Var.c;
        int i9 = c0Var.b;
        String str = c0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 0, o1.a, str);
        }
        if (bVarB.q(eVar) || i9 != 0) {
            bVarB.w(1, i9, eVar);
        }
        if (bVarB.q(eVar) || i8 != 0) {
            bVarB.w(2, i8, eVar);
        }
        if (bVarB.q(eVar) || i7 != 0) {
            bVarB.w(3, i7, eVar);
        }
        if (bVarB.q(eVar) || i6 != 0) {
            bVarB.w(4, i6, eVar);
        }
        if (bVarB.q(eVar) || i5 != 0) {
            bVarB.w(5, i5, eVar);
        }
        if (bVarB.q(eVar) || i4 != 0) {
            bVarB.w(6, i4, eVar);
        }
        if (bVarB.q(eVar) || i3 != 0) {
            bVarB.w(7, i3, eVar);
        }
        if (bVarB.q(eVar) || i2 != 0) {
            bVarB.w(8, i2, eVar);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(9, i, eVar);
        }
        bVarB.c(eVar);
    }
}
