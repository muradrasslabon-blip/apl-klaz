package ebk.data.entities.models.probookingfunnel.api;

import androidx.transition.l0;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.ui.plp.state.j0;
import ebk.ui.plp.state.q0;
import java.util.Map;
import kotlin.h;
import kotlinx.serialization.descriptors.e;
import kotlinx.serialization.encoding.d;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("ebk.data.entities.models.probookingfunnel.api.RegisterProUserRequestBody", aVar, 15);
        b1Var.k("bankAccountHolderName", true);
        b1Var.k("bankAccountNumber", true);
        b1Var.k("bookedPackageId", true);
        b1Var.k("city", false);
        b1Var.k("companyName", false);
        b1Var.k("country", false);
        b1Var.k(EContextPaymentMethod.FIRST_NAME, false);
        b1Var.k(EContextPaymentMethod.LAST_NAME, false);
        b1Var.k("street", false);
        b1Var.k("paymentMethod", false);
        b1Var.k("phoneNumber", false);
        b1Var.k("postalCode", false);
        b1Var.k("salutation", true);
        b1Var.k("utmData", true);
        b1Var.k("icData", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = c.p;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, hVarArr[9].getValue(), o1Var, o1Var, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[12].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[13].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[14].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        h[] hVarArr;
        boolean z;
        h[] hVarArr2;
        e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr3 = c.p;
        Map map = null;
        Map map2 = null;
        q0 q0Var = null;
        boolean z2 = true;
        j0 j0Var = null;
        int i = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z2 = false;
                    break;
                case 0:
                    hVarArr = hVarArr3;
                    z = z2;
                    str = (String) aVarB.A(eVar, 0, o1.a, str);
                    i |= 1;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 1:
                    hVarArr = hVarArr3;
                    z = z2;
                    str2 = (String) aVarB.A(eVar, 1, o1.a, str2);
                    i |= 2;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 2:
                    hVarArr = hVarArr3;
                    z = z2;
                    str3 = (String) aVarB.A(eVar, 2, o1.a, str3);
                    i |= 4;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 3:
                    hVarArr2 = hVarArr3;
                    strM = aVarB.m(eVar, 3);
                    i |= 8;
                    hVarArr3 = hVarArr2;
                    break;
                case 4:
                    hVarArr2 = hVarArr3;
                    strM2 = aVarB.m(eVar, 4);
                    i |= 16;
                    hVarArr3 = hVarArr2;
                    break;
                case 5:
                    hVarArr2 = hVarArr3;
                    strM3 = aVarB.m(eVar, 5);
                    i |= 32;
                    hVarArr3 = hVarArr2;
                    break;
                case 6:
                    hVarArr2 = hVarArr3;
                    strM4 = aVarB.m(eVar, 6);
                    i |= 64;
                    hVarArr3 = hVarArr2;
                    break;
                case 7:
                    hVarArr2 = hVarArr3;
                    strM5 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    hVarArr3 = hVarArr2;
                    break;
                case 8:
                    hVarArr2 = hVarArr3;
                    strM6 = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    hVarArr3 = hVarArr2;
                    break;
                case 9:
                    hVarArr = hVarArr3;
                    z = z2;
                    j0Var = (j0) aVarB.D(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), j0Var);
                    i |= 512;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 10:
                    hVarArr2 = hVarArr3;
                    strM7 = aVarB.m(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    hVarArr3 = hVarArr2;
                    break;
                case 11:
                    hVarArr2 = hVarArr3;
                    strM8 = aVarB.m(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    hVarArr3 = hVarArr2;
                    break;
                case 12:
                    hVarArr = hVarArr3;
                    z = z2;
                    q0Var = (q0) aVarB.A(eVar, 12, (kotlinx.serialization.b) hVarArr[12].getValue(), q0Var);
                    i |= 4096;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 13:
                    hVarArr = hVarArr3;
                    z = z2;
                    map2 = (Map) aVarB.A(eVar, 13, (kotlinx.serialization.b) hVarArr[13].getValue(), map2);
                    i |= 8192;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 14:
                    hVarArr = hVarArr3;
                    z = z2;
                    map = (Map) aVarB.A(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), map);
                    i |= 16384;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new c(i, str, str2, str3, strM, strM2, strM3, strM4, strM5, strM6, j0Var, strM7, strM8, q0Var, map2, map);
    }

    @Override // kotlinx.serialization.b
    public final e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(d dVar, Object obj) {
        c cVar = (c) obj;
        cVar.getClass();
        String str = cVar.c;
        String str2 = cVar.b;
        String str3 = cVar.a;
        e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        h[] hVarArr = c.p;
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 0, o1.a, str3);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 1, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 2, o1.a, str);
        }
        String str4 = cVar.d;
        Map map = cVar.o;
        Map map2 = cVar.n;
        q0 q0Var = cVar.m;
        bVarB.B(eVar, 3, str4);
        bVarB.B(eVar, 4, cVar.e);
        bVarB.B(eVar, 5, cVar.f);
        bVarB.B(eVar, 6, cVar.g);
        bVarB.B(eVar, 7, cVar.h);
        bVarB.B(eVar, 8, cVar.i);
        bVarB.g(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), cVar.j);
        bVarB.B(eVar, 10, cVar.k);
        bVarB.B(eVar, 11, cVar.l);
        if (bVarB.q(eVar) || q0Var != null) {
            bVarB.k(eVar, 12, (kotlinx.serialization.b) hVarArr[12].getValue(), q0Var);
        }
        if (bVarB.q(eVar) || map2 != null) {
            bVarB.k(eVar, 13, (kotlinx.serialization.b) hVarArr[13].getValue(), map2);
        }
        if (bVarB.q(eVar) || map != null) {
            bVarB.k(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), map);
        }
        bVarB.c(eVar);
    }
}
