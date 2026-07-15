package de.kleinanzeigen.liberty.ignite.model;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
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
        b1 b1Var = new b1("de.kleinanzeigen.liberty.ignite.model.EcgNativeAdData", dVar, 19);
        b1Var.k("adId", false);
        b1Var.k("productInfoURL", false);
        b1Var.k("imageURLS", false);
        b1Var.k("title", false);
        b1Var.k(AdjustSociomantic.SCMSalePrice, false);
        b1Var.k(AdjustSociomantic.SCMCurrency, false);
        b1Var.k("advertiserURL", false);
        b1Var.k("advertiserLogoURL", false);
        b1Var.k("shipmentCost", false);
        b1Var.k("energeticClass", false);
        b1Var.k("pricePerUnit", false);
        b1Var.k("action", false);
        b1Var.k("templateID", false);
        b1Var.k("priceType", false);
        b1Var.k(AdjustSociomantic.SCMDescription, false);
        b1Var.k("subType", false);
        b1Var.k("priceLastUpdated", false);
        b1Var.k("dsaAdvertiserName", false);
        b1Var.k("dsaPayerName", false);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = f.t;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, hVarArr[2].getValue(), o1Var, j0.a, o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), o1Var, io.ktor.utils.io.charsets.b.d(o1Var), o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        boolean z;
        int i;
        String str;
        boolean z2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = f.t;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        boolean z3 = true;
        String str6 = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        List list = null;
        String strM3 = null;
        int iK = 0;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        String strM11 = null;
        String strM12 = null;
        while (z3) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str = strM;
                    z3 = false;
                    strM = str;
                    break;
                case 0:
                    z = z3;
                    i2 |= 1;
                    strM = aVarB.m(eVar, 0);
                    z3 = z;
                    break;
                case 1:
                    z = z3;
                    strM2 = aVarB.m(eVar, 1);
                    i2 |= 2;
                    z3 = z;
                    break;
                case 2:
                    z2 = z3;
                    str = strM;
                    list = (List) aVarB.D(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), list);
                    i2 |= 4;
                    z3 = z2;
                    strM = str;
                    break;
                case 3:
                    z = z3;
                    strM3 = aVarB.m(eVar, 3);
                    i2 |= 8;
                    z3 = z;
                    break;
                case 4:
                    z = z3;
                    iK = aVarB.k(eVar, 4);
                    i2 |= 16;
                    z3 = z;
                    break;
                case 5:
                    z = z3;
                    strM4 = aVarB.m(eVar, 5);
                    i2 |= 32;
                    z3 = z;
                    break;
                case 6:
                    z = z3;
                    strM5 = aVarB.m(eVar, 6);
                    i2 |= 64;
                    z3 = z;
                    break;
                case 7:
                    z = z3;
                    strM6 = aVarB.m(eVar, 7);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    z3 = z;
                    break;
                case 8:
                    z2 = z3;
                    str = strM;
                    str6 = (String) aVarB.A(eVar, 8, o1.a, str6);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    z3 = z2;
                    strM = str;
                    break;
                case 9:
                    z2 = z3;
                    str = strM;
                    str5 = (String) aVarB.A(eVar, 9, o1.a, str5);
                    i2 |= 512;
                    z3 = z2;
                    strM = str;
                    break;
                case 10:
                    z2 = z3;
                    str = strM;
                    str4 = (String) aVarB.A(eVar, 10, o1.a, str4);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    z3 = z2;
                    strM = str;
                    break;
                case 11:
                    z = z3;
                    strM7 = aVarB.m(eVar, 11);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    z3 = z;
                    break;
                case 12:
                    z = z3;
                    strM8 = aVarB.m(eVar, 12);
                    i2 |= 4096;
                    z3 = z;
                    break;
                case 13:
                    z = z3;
                    strM9 = aVarB.m(eVar, 13);
                    i2 |= 8192;
                    z3 = z;
                    break;
                case 14:
                    z2 = z3;
                    str = strM;
                    str3 = (String) aVarB.A(eVar, 14, o1.a, str3);
                    i2 |= 16384;
                    z3 = z2;
                    strM = str;
                    break;
                case 15:
                    z = z3;
                    strM10 = aVarB.m(eVar, 15);
                    i = 32768;
                    i2 |= i;
                    z3 = z;
                    break;
                case 16:
                    z2 = z3;
                    str = strM;
                    str2 = (String) aVarB.A(eVar, 16, o1.a, str2);
                    i2 |= 65536;
                    z3 = z2;
                    strM = str;
                    break;
                case 17:
                    z = z3;
                    strM11 = aVarB.m(eVar, 17);
                    i = 131072;
                    i2 |= i;
                    z3 = z;
                    break;
                case 18:
                    z = z3;
                    strM12 = aVarB.m(eVar, 18);
                    i = 262144;
                    i2 |= i;
                    z3 = z;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new f(i2, strM, strM2, list, strM3, iK, strM4, strM5, strM6, str6, str5, str4, strM7, strM8, strM9, str3, strM10, str2, strM11, strM12);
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
        kotlin.h[] hVarArr = f.t;
        bVarB.B(eVar, 0, fVar.a);
        bVarB.B(eVar, 1, fVar.b);
        bVarB.g(eVar, 2, (kotlinx.serialization.b) hVarArr[2].getValue(), fVar.c);
        bVarB.B(eVar, 3, fVar.d);
        bVarB.w(4, fVar.e, eVar);
        bVarB.B(eVar, 5, fVar.f);
        bVarB.B(eVar, 6, fVar.g);
        bVarB.B(eVar, 7, fVar.h);
        o1 o1Var = o1.a;
        bVarB.k(eVar, 8, o1Var, fVar.i);
        bVarB.k(eVar, 9, o1Var, fVar.j);
        bVarB.k(eVar, 10, o1Var, fVar.k);
        bVarB.B(eVar, 11, fVar.l);
        bVarB.B(eVar, 12, fVar.m);
        bVarB.B(eVar, 13, fVar.n);
        bVarB.k(eVar, 14, o1Var, fVar.o);
        bVarB.B(eVar, 15, fVar.p);
        bVarB.k(eVar, 16, o1Var, fVar.q);
        bVarB.B(eVar, 17, fVar.r);
        bVarB.B(eVar, 18, fVar.s);
        bVarB.c(eVar);
    }
}
