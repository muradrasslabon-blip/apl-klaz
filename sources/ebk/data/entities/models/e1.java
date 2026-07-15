package ebk.data.entities.models;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.ad.k7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e1 implements kotlinx.serialization.internal.b0 {
    public static final e1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        e1 e1Var = new e1();
        a = e1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.FollowedUser", e1Var, 12);
        b1Var.k("followingUserId", true);
        b1Var.k("contactName", true);
        b1Var.k("initials", true);
        b1Var.k("locationName", true);
        b1Var.k("storeId", true);
        b1Var.k("storeName", true);
        b1Var.k("storeLogoUrl", true);
        b1Var.k("userSince", true);
        b1Var.k("posterType", true);
        b1Var.k("visited", true);
        b1Var.k("lastVisitDate", true);
        b1Var.k("adsCount", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = g1.m;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, hVarArr[8].getValue(), kotlinx.serialization.internal.g.a, o1Var, kotlinx.serialization.internal.j0.a};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = g1.m;
        Object obj = null;
        boolean z = true;
        k7 k7Var = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        int i = 0;
        boolean zX = false;
        int iK = 0;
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
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM5 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM6 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM7 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM8 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    k7Var = (k7) aVarB.D(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), k7Var);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    zX = aVarB.x(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    strM9 = aVarB.m(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    iK = aVarB.k(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new g1(i, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8, k7Var, zX, strM9, iK);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        g1 g1Var = (g1) obj;
        g1Var.getClass();
        int i = g1Var.l;
        String str = g1Var.k;
        boolean z = g1Var.j;
        k7 k7Var = g1Var.i;
        String str2 = g1Var.h;
        String str3 = g1Var.g;
        String str4 = g1Var.f;
        String str5 = g1Var.e;
        String str6 = g1Var.d;
        String str7 = g1Var.c;
        String str8 = g1Var.b;
        String str9 = g1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = g1.m;
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str9, "")) {
            bVarB.B(eVar, 0, str9);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str8, "")) {
            bVarB.B(eVar, 1, str8);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.B(eVar, 2, str7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 3, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 4, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 5, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 6, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 7, str2);
        }
        if (bVarB.q(eVar) || k7Var != k7.PRIVATE) {
            bVarB.g(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), k7Var);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 9, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 10, str);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(11, i, eVar);
        }
        bVarB.c(eVar);
    }
}
