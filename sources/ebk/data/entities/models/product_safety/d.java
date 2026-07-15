package ebk.data.entities.models.product_safety;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("ebk.data.entities.models.product_safety.Manufacturer", dVar, 12);
        b1Var.k("id", false);
        b1Var.k("companyName", false);
        b1Var.k("postalAddress", false);
        b1Var.k(Scopes.EMAIL, false);
        b1Var.k("isInsideEu", false);
        b1Var.k("euContactName", true);
        b1Var.k("euContactPostalAddress", true);
        b1Var.k("euContactEmail", true);
        b1Var.k("usageCount", true);
        b1Var.k("lastUsedAt", true);
        b1Var.k("createdAt", true);
        b1Var.k("updatedAt", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0.a), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String str;
        boolean z;
        boolean z2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        String str2 = null;
        String str3 = null;
        String str4 = null;
        boolean z3 = true;
        Integer num = null;
        int i = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        boolean zX = false;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        while (z3) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str = strM;
                    z3 = false;
                    strM = str;
                    break;
                case 0:
                    z2 = z3;
                    i |= 1;
                    strM = aVarB.m(eVar, 0);
                    z3 = z2;
                    break;
                case 1:
                    z2 = z3;
                    strM2 = aVarB.m(eVar, 1);
                    i |= 2;
                    z3 = z2;
                    break;
                case 2:
                    z2 = z3;
                    strM3 = aVarB.m(eVar, 2);
                    i |= 4;
                    z3 = z2;
                    break;
                case 3:
                    z2 = z3;
                    strM4 = aVarB.m(eVar, 3);
                    i |= 8;
                    z3 = z2;
                    break;
                case 4:
                    z2 = z3;
                    zX = aVarB.x(eVar, 4);
                    i |= 16;
                    z3 = z2;
                    break;
                case 5:
                    z = z3;
                    str = strM;
                    str5 = (String) aVarB.A(eVar, 5, o1.a, str5);
                    i |= 32;
                    z3 = z;
                    strM = str;
                    break;
                case 6:
                    z = z3;
                    str = strM;
                    str6 = (String) aVarB.A(eVar, 6, o1.a, str6);
                    i |= 64;
                    z3 = z;
                    strM = str;
                    break;
                case 7:
                    z = z3;
                    str = strM;
                    str7 = (String) aVarB.A(eVar, 7, o1.a, str7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    z3 = z;
                    strM = str;
                    break;
                case 8:
                    z = z3;
                    str = strM;
                    num = (Integer) aVarB.A(eVar, 8, j0.a, num);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    z3 = z;
                    strM = str;
                    break;
                case 9:
                    z = z3;
                    str = strM;
                    str4 = (String) aVarB.A(eVar, 9, o1.a, str4);
                    i |= 512;
                    z3 = z;
                    strM = str;
                    break;
                case 10:
                    z = z3;
                    str = strM;
                    str3 = (String) aVarB.A(eVar, 10, o1.a, str3);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    z3 = z;
                    strM = str;
                    break;
                case 11:
                    z = z3;
                    str = strM;
                    str2 = (String) aVarB.A(eVar, 11, o1.a, str2);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    z3 = z;
                    strM = str;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new f(i, strM, strM2, strM3, strM4, zX, str5, str6, str7, num, str4, str3, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        String str = fVar.a;
        String str2 = fVar.l;
        String str3 = fVar.k;
        String str4 = fVar.j;
        Integer num = fVar.i;
        String str5 = fVar.h;
        String str6 = fVar.g;
        String str7 = fVar.f;
        bVarB.B(eVar, 0, str);
        bVarB.B(eVar, 1, fVar.b);
        bVarB.B(eVar, 2, fVar.c);
        bVarB.B(eVar, 3, fVar.d);
        bVarB.z(eVar, 4, fVar.e);
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 5, o1.a, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 6, o1.a, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 7, o1.a, str5);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 8, j0.a, num);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 9, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 10, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 11, o1.a, str2);
        }
        bVarB.c(eVar);
    }
}
