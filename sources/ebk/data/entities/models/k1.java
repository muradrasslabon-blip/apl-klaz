package ebk.data.entities.models;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k1 implements kotlinx.serialization.internal.b0 {
    public static final k1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k1 k1Var = new k1();
        a = k1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.FollowsUser", k1Var, 13);
        b1Var.k("userName", true);
        b1Var.k("initials", true);
        b1Var.k("logoUrl", true);
        b1Var.k("accountType", true);
        b1Var.k("creationDate", true);
        b1Var.k("lastVisitDate", true);
        b1Var.k("newAdsCount", true);
        b1Var.k("overallAdsCount", true);
        b1Var.k("userId", true);
        b1Var.k("locationName", true);
        b1Var.k("usersLinked", true);
        b1Var.k("bizBrandingId", true);
        b1Var.k("bizBrandingUrl", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = m1.n;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, hVarArr[3].getValue(), o1Var, o1Var, j0Var, j0Var, j0Var, o1Var, kotlinx.serialization.internal.g.a, j0Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = m1.n;
        Object obj = null;
        boolean z = true;
        int i = 0;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        boolean zX = false;
        int iK4 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        d dVar = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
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
                    dVar = (d) aVarB.D(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), dVar);
                    i |= 8;
                    break;
                case 4:
                    strM4 = aVarB.m(eVar, 4);
                    i |= 16;
                    continue;
                case 5:
                    strM5 = aVarB.m(eVar, 5);
                    i |= 32;
                    continue;
                case 6:
                    iK = aVarB.k(eVar, 6);
                    i |= 64;
                    continue;
                case 7:
                    iK2 = aVarB.k(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                case 8:
                    iK3 = aVarB.k(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                case 9:
                    strM6 = aVarB.m(eVar, 9);
                    i |= 512;
                    continue;
                case 10:
                    zX = aVarB.x(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    continue;
                case 11:
                    iK4 = aVarB.k(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    continue;
                case 12:
                    strM7 = aVarB.m(eVar, 12);
                    i |= 4096;
                    continue;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new m1(i, strM, strM2, strM3, dVar, strM4, strM5, iK, iK2, iK3, strM6, zX, iK4, strM7);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        String str;
        String str2;
        m1 m1Var = (m1) obj;
        m1Var.getClass();
        String str3 = m1Var.m;
        int i = m1Var.l;
        boolean z = m1Var.k;
        String str4 = m1Var.j;
        int i2 = m1Var.i;
        int i3 = m1Var.h;
        int i4 = m1Var.g;
        String str5 = m1Var.f;
        String str6 = m1Var.e;
        d dVar2 = m1Var.d;
        String str7 = m1Var.c;
        String str8 = m1Var.b;
        String str9 = m1Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = m1.n;
        if (!bVarB.q(eVar) && kotlin.jvm.internal.n.d(str9, "")) {
            str = str3;
        } else {
            str = str3;
            bVarB.B(eVar, 0, str9);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str8, "")) {
            bVarB.B(eVar, 1, str8);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.B(eVar, 2, str7);
        }
        if (bVarB.q(eVar) || dVar2 != d.PRIVATE) {
            bVarB.g(eVar, 3, (kotlinx.serialization.b) hVarArr[3].getValue(), dVar2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 4, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 5, str5);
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
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 9, str4);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 10, z);
        }
        if (bVarB.q(eVar) || i != 0) {
            bVarB.w(11, i, eVar);
        }
        if (!bVarB.q(eVar)) {
            str2 = str;
            if (!kotlin.jvm.internal.n.d(str2, "")) {
            }
            bVarB.c(eVar);
        }
        str2 = str;
        bVarB.B(eVar, 12, str2);
        bVarB.c(eVar);
    }
}
