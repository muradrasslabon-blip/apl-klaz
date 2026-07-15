package ebk.data.entities.models.advertising_feedback;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements b0 {
    public static final o a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        o oVar = new o();
        a = oVar;
        b1 b1Var = new b1("ebk.data.entities.models.advertising_feedback.AdvertisingMeta", oVar, 14);
        b1Var.k("adId", false);
        b1Var.k("kaAdId", true);
        b1Var.k("advertiserName", false);
        b1Var.k("platform", false);
        b1Var.k("libertyPageType", false);
        b1Var.k("pageStyle", true);
        b1Var.k("categoryL1Id", true);
        b1Var.k("categoryL2Id", true);
        b1Var.k("positionCode", false);
        b1Var.k("searchKeyword", true);
        b1Var.k("libertyGroup", false);
        b1Var.k("appVersion", true);
        b1Var.k("labsGroup", true);
        b1Var.k("adType", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, io.ktor.utils.io.charsets.b.d(o1Var), o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), o1Var, io.ktor.utils.io.charsets.b.d(o1Var), o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        boolean z;
        String str;
        boolean z2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        String str2 = null;
        String str3 = null;
        String str4 = null;
        boolean z3 = true;
        String str5 = null;
        int i = 0;
        String strM = null;
        String str6 = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String strM5 = null;
        String strM6 = null;
        while (z3) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    z2 = z3;
                    i |= 1;
                    strM = aVarB.m(eVar, 0);
                    z3 = z2;
                    break;
                case 1:
                    z = z3;
                    str = strM;
                    str6 = (String) aVarB.A(eVar, 1, o1.a, str6);
                    i |= 2;
                    z3 = z;
                    strM = str;
                    break;
                case 2:
                    z2 = z3;
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    z3 = z2;
                    break;
                case 3:
                    z2 = z3;
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    z3 = z2;
                    break;
                case 4:
                    z2 = z3;
                    strM4 = aVarB.m(eVar, 4);
                    i |= 16;
                    z3 = z2;
                    break;
                case 5:
                    z = z3;
                    str = strM;
                    str7 = (String) aVarB.A(eVar, 5, o1.a, str7);
                    i |= 32;
                    z3 = z;
                    strM = str;
                    break;
                case 6:
                    z = z3;
                    str = strM;
                    str8 = (String) aVarB.A(eVar, 6, o1.a, str8);
                    i |= 64;
                    z3 = z;
                    strM = str;
                    break;
                case 7:
                    z = z3;
                    str = strM;
                    str9 = (String) aVarB.A(eVar, 7, o1.a, str9);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    z3 = z;
                    strM = str;
                    break;
                case 8:
                    z2 = z3;
                    strM5 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    z3 = z2;
                    break;
                case 9:
                    z = z3;
                    str = strM;
                    str5 = (String) aVarB.A(eVar, 9, o1.a, str5);
                    i |= 512;
                    z3 = z;
                    strM = str;
                    break;
                case 10:
                    z2 = z3;
                    strM6 = aVarB.m(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    z3 = z2;
                    break;
                case 11:
                    z = z3;
                    str = strM;
                    str4 = (String) aVarB.A(eVar, 11, o1.a, str4);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    z3 = z;
                    strM = str;
                    break;
                case 12:
                    z = z3;
                    str = strM;
                    str3 = (String) aVarB.A(eVar, 12, o1.a, str3);
                    i |= 4096;
                    z3 = z;
                    strM = str;
                    break;
                case 13:
                    z = z3;
                    str = strM;
                    str2 = (String) aVarB.A(eVar, 13, o1.a, str2);
                    i |= 8192;
                    z3 = z;
                    strM = str;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new q(i, strM, str6, strM2, strM3, strM4, str7, str8, str9, strM5, str5, strM6, str4, str3, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        q qVar = (q) obj;
        qVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = qVar.a;
        String str2 = qVar.n;
        String str3 = qVar.m;
        String str4 = qVar.l;
        String str5 = qVar.j;
        String str6 = qVar.h;
        String str7 = qVar.g;
        String str8 = qVar.f;
        String str9 = qVar.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || str9 != null) {
            bVarB.k(eVar, 1, o1.a, str9);
        }
        bVarB.B(eVar, 2, qVar.c);
        bVarB.B(eVar, 3, qVar.d);
        bVarB.B(eVar, 4, qVar.e);
        if (bVarB.q(eVar) || str8 != null) {
            bVarB.k(eVar, 5, o1.a, str8);
        }
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 6, o1.a, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 7, o1.a, str6);
        }
        bVarB.B(eVar, 8, qVar.i);
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 9, o1.a, str5);
        }
        bVarB.B(eVar, 10, qVar.k);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 11, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 12, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 13, o1.a, str2);
        }
        bVarB.c(eVar);
    }
}
