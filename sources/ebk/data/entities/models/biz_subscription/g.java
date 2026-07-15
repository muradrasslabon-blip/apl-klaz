package ebk.data.entities.models.biz_subscription;

import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements kotlinx.serialization.internal.b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("ebk.data.entities.models.biz_subscription.BizAccountResponse", gVar, 12);
        b1Var.k(Scopes.EMAIL, true);
        b1Var.k("salutation", true);
        b1Var.k("company", true);
        b1Var.k(EContextPaymentMethod.FIRST_NAME, true);
        b1Var.k(EContextPaymentMethod.LAST_NAME, true);
        b1Var.k("phoneNumber", true);
        b1Var.k("city", true);
        b1Var.k("street", true);
        b1Var.k("countryCode", true);
        b1Var.k("postalCode", true);
        b1Var.k("phoneNumberCountryCode", true);
        b1Var.k("localPhoneNumber", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        boolean z;
        String str;
        String str2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        String str3 = null;
        String str4 = null;
        String str5 = null;
        boolean z2 = true;
        String str6 = null;
        int i = 0;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str2 = str3;
                    z2 = false;
                    str3 = str2;
                    break;
                case 0:
                    str2 = str3;
                    str7 = (String) aVarB.A(eVar, 0, o1.a, str7);
                    i |= 1;
                    z2 = z2;
                    str3 = str2;
                    break;
                case 1:
                    z = z2;
                    str = str7;
                    str8 = (String) aVarB.A(eVar, 1, o1.a, str8);
                    i |= 2;
                    z2 = z;
                    str7 = str;
                    break;
                case 2:
                    z = z2;
                    str = str7;
                    str9 = (String) aVarB.A(eVar, 2, o1.a, str9);
                    i |= 4;
                    z2 = z;
                    str7 = str;
                    break;
                case 3:
                    z = z2;
                    str = str7;
                    str10 = (String) aVarB.A(eVar, 3, o1.a, str10);
                    i |= 8;
                    z2 = z;
                    str7 = str;
                    break;
                case 4:
                    z = z2;
                    str = str7;
                    str11 = (String) aVarB.A(eVar, 4, o1.a, str11);
                    i |= 16;
                    z2 = z;
                    str7 = str;
                    break;
                case 5:
                    z = z2;
                    str = str7;
                    str12 = (String) aVarB.A(eVar, 5, o1.a, str12);
                    i |= 32;
                    z2 = z;
                    str7 = str;
                    break;
                case 6:
                    z = z2;
                    str = str7;
                    str13 = (String) aVarB.A(eVar, 6, o1.a, str13);
                    i |= 64;
                    z2 = z;
                    str7 = str;
                    break;
                case 7:
                    z = z2;
                    str = str7;
                    str14 = (String) aVarB.A(eVar, 7, o1.a, str14);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    z2 = z;
                    str7 = str;
                    break;
                case 8:
                    z = z2;
                    str = str7;
                    str6 = (String) aVarB.A(eVar, 8, o1.a, str6);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    z2 = z;
                    str7 = str;
                    break;
                case 9:
                    z = z2;
                    str = str7;
                    str5 = (String) aVarB.A(eVar, 9, o1.a, str5);
                    i |= 512;
                    z2 = z;
                    str7 = str;
                    break;
                case 10:
                    z = z2;
                    str = str7;
                    str4 = (String) aVarB.A(eVar, 10, o1.a, str4);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    z2 = z;
                    str7 = str;
                    break;
                case 11:
                    z = z2;
                    str = str7;
                    str3 = (String) aVarB.A(eVar, 11, o1.a, str3);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    z2 = z;
                    str7 = str;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new i(i, str7, str8, str9, str10, str11, str12, str13, str14, str6, str5, str4, str3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        i iVar = (i) obj;
        iVar.getClass();
        String str = iVar.l;
        String str2 = iVar.k;
        String str3 = iVar.j;
        String str4 = iVar.i;
        String str5 = iVar.h;
        String str6 = iVar.g;
        String str7 = iVar.f;
        String str8 = iVar.e;
        String str9 = iVar.d;
        String str10 = iVar.c;
        String str11 = iVar.b;
        String str12 = iVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str12 != null) {
            bVarB.k(eVar, 0, o1.a, str12);
        }
        if (bVarB.q(eVar) || str11 != null) {
            bVarB.k(eVar, 1, o1.a, str11);
        }
        if (bVarB.q(eVar) || str10 != null) {
            bVarB.k(eVar, 2, o1.a, str10);
        }
        if (bVarB.q(eVar) || str9 != null) {
            bVarB.k(eVar, 3, o1.a, str9);
        }
        if (bVarB.q(eVar) || str8 != null) {
            bVarB.k(eVar, 4, o1.a, str8);
        }
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 5, o1.a, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 6, o1.a, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 7, o1.a, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 8, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 9, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 10, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 11, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
