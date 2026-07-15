package ebk.ui.post_ad.state.model;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.ad.k7;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m0 implements kotlinx.serialization.internal.b0 {
    public static final m0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m0 m0Var = new m0();
        a = m0Var;
        b1 b1Var = new b1("ebk.ui.post_ad.state.model.PostingAdUserPreferences", m0Var, 12);
        b1Var.k("posterType", true);
        b1Var.k("contactName", true);
        b1Var.k("contactNameInitials", true);
        b1Var.k("phoneNumber", true);
        b1Var.k(Scopes.EMAIL, true);
        b1Var.k("imprint", true);
        b1Var.k("locationId", true);
        b1Var.k("locationName", true);
        b1Var.k("addressStreetName", true);
        b1Var.k("addressZipCode", true);
        b1Var.k("addressLatitude", true);
        b1Var.k("addressLongitude", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o0.m[0].getValue(), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = o0.m;
        boolean z = true;
        int i = 0;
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
        String strM10 = null;
        String strM11 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    k7Var = (k7) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), k7Var);
                    i |= 1;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
                    i |= 2;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i |= 4;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
                    i |= 8;
                    break;
                case 4:
                    strM4 = aVarB.m(eVar, 4);
                    i |= 16;
                    break;
                case 5:
                    strM5 = aVarB.m(eVar, 5);
                    i |= 32;
                    break;
                case 6:
                    strM6 = aVarB.m(eVar, 6);
                    i |= 64;
                    break;
                case 7:
                    strM7 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    strM8 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    strM9 = aVarB.m(eVar, 9);
                    i |= 512;
                    break;
                case 10:
                    strM10 = aVarB.m(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    strM11 = aVarB.m(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new o0(i, k7Var, strM, strM2, strM3, strM4, strM5, strM6, strM7, strM8, strM9, strM10, strM11);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        o0 o0Var = (o0) obj;
        o0Var.getClass();
        String str = o0Var.l;
        String str2 = o0Var.k;
        String str3 = o0Var.j;
        String str4 = o0Var.i;
        String str5 = o0Var.h;
        String str6 = o0Var.g;
        String str7 = o0Var.f;
        String str8 = o0Var.e;
        String str9 = o0Var.d;
        String str10 = o0Var.c;
        String str11 = o0Var.b;
        k7 k7Var = o0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = o0.m;
        if (bVarB.q(eVar) || k7Var != k7.PRIVATE) {
            bVarB.g(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), k7Var);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str11, "")) {
            bVarB.B(eVar, 1, str11);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str10, "")) {
            bVarB.B(eVar, 2, str10);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str9, "")) {
            bVarB.B(eVar, 3, str9);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str8, "")) {
            bVarB.B(eVar, 4, str8);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str7, "")) {
            bVarB.B(eVar, 5, str7);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str6, "")) {
            bVarB.B(eVar, 6, str6);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str5, "")) {
            bVarB.B(eVar, 7, str5);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str4, "")) {
            bVarB.B(eVar, 8, str4);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str3, "")) {
            bVarB.B(eVar, 9, str3);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str2, "")) {
            bVarB.B(eVar, 10, str2);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(str, "")) {
            bVarB.B(eVar, 11, str);
        }
        bVarB.c(eVar);
    }
}
