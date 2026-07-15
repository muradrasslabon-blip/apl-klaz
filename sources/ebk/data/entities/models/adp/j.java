package ebk.data.entities.models.adp;

import androidx.transition.l0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements b0 {
    public static final j a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j jVar = new j();
        a = jVar;
        b1 b1Var = new b1("ebk.data.entities.models.adp.PlatinumAdvertiserInfo", jVar, 9);
        b1Var.k("id", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("domain", true);
        b1Var.k("logoUrl", true);
        b1Var.k("darkLogoUrl", true);
        b1Var.k("vanityUrl", true);
        b1Var.k("dsaName", true);
        b1Var.k("dsaPayerName", true);
        b1Var.k("customText", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        Object obj = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        int i = 0;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str2 = (String) aVarB.A(eVar, 0, o1.a, str2);
                    i |= 1;
                    break;
                case 1:
                    str3 = (String) aVarB.A(eVar, 1, o1.a, str3);
                    i |= 2;
                    break;
                case 2:
                    str4 = (String) aVarB.A(eVar, 2, o1.a, str4);
                    i |= 4;
                    break;
                case 3:
                    str5 = (String) aVarB.A(eVar, 3, o1.a, str5);
                    i |= 8;
                    break;
                case 4:
                    str6 = (String) aVarB.A(eVar, 4, o1.a, str6);
                    i |= 16;
                    break;
                case 5:
                    str7 = (String) aVarB.A(eVar, 5, o1.a, str7);
                    i |= 32;
                    break;
                case 6:
                    str8 = (String) aVarB.A(eVar, 6, o1.a, str8);
                    i |= 64;
                    break;
                case 7:
                    str9 = (String) aVarB.A(eVar, 7, o1.a, str9);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    str = (String) aVarB.A(eVar, 8, o1.a, str);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                default:
                    l0.e(iN);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(eVar);
        return new l(i, str2, str3, str4, str5, str6, str7, str8, str9, str);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        l lVar = (l) obj;
        lVar.getClass();
        String str = lVar.i;
        String str2 = lVar.h;
        String str3 = lVar.g;
        String str4 = lVar.f;
        String str5 = lVar.e;
        String str6 = lVar.d;
        String str7 = lVar.c;
        String str8 = lVar.b;
        String str9 = lVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        if (bVarB.q(eVar) || str9 != null) {
            bVarB.k(eVar, 0, o1.a, str9);
        }
        if (bVarB.q(eVar) || str8 != null) {
            bVarB.k(eVar, 1, o1.a, str8);
        }
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 2, o1.a, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 3, o1.a, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 4, o1.a, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 5, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 6, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 7, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 8, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
