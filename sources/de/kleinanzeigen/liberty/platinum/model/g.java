package de.kleinanzeigen.liberty.platinum.model;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.v0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements kotlinx.serialization.internal.b0 {
    public static final g a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        g gVar = new g();
        a = gVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.platinum.model.PlatinumAdData", gVar, 26);
        b1Var.k("adId", false);
        b1Var.k("kaAdId", false);
        b1Var.k("title", false);
        b1Var.k("adURL", false);
        b1Var.k(AdjustSociomantic.SCMSalePrice, false);
        b1Var.k("mainImageUrl", false);
        b1Var.k("advertiserLogoURL", false);
        b1Var.k("advertiserDarkLogoURL", true);
        b1Var.k("dsaAdvertiserName", false);
        b1Var.k("dsaPayerName", false);
        b1Var.k("originalPrice", true);
        b1Var.k("pricePerUnit", true);
        b1Var.k("shippingCost", true);
        b1Var.k("energeticClass", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("condition", true);
        b1Var.k("installmentPayment", true);
        b1Var.k("advertiserURL", true);
        b1Var.k("advertiserCustomText", true);
        b1Var.k("vanityUrl", true);
        b1Var.k("voucherCode", true);
        b1Var.k("renderedImpressionURL", true);
        b1Var.k("viewableImpressionURL", true);
        b1Var.k("adpUrl", true);
        b1Var.k("adType", true);
        b1Var.k("data", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = PlatinumAdData.A;
        j0 j0Var = j0.a;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{j0Var, o1Var, o1Var, o1Var, j0Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), o1Var, o1Var, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[24].getValue(), io.ktor.utils.io.charsets.b.d(v0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String str;
        int i;
        int i2;
        Void r34;
        de.kleinanzeigen.liberty.model.a aVar;
        String str2;
        String str3;
        de.kleinanzeigen.liberty.model.a aVar2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = PlatinumAdData.A;
        String str4 = null;
        Void r3 = null;
        de.kleinanzeigen.liberty.model.a aVar3 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        int i3 = 0;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        String strM = null;
        String strM2 = null;
        boolean z = true;
        int iK = 0;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        int iK2 = 0;
        String strM6 = null;
        String strM7 = null;
        String str15 = null;
        Integer num = null;
        String str16 = null;
        String str17 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    r34 = r3;
                    aVar = aVar3;
                    z = false;
                    aVar3 = aVar;
                    r3 = r34;
                    break;
                case 0:
                    str2 = str4;
                    r34 = r3;
                    aVar = aVar3;
                    iK = aVarB.k(eVar, 0);
                    i3 |= 1;
                    str4 = str2;
                    aVar3 = aVar;
                    r3 = r34;
                    break;
                case 1:
                    str3 = str4;
                    aVar2 = aVar3;
                    strM3 = aVarB.m(eVar, 1);
                    i3 |= 2;
                    str4 = str3;
                    aVar3 = aVar2;
                    break;
                case 2:
                    str3 = str4;
                    aVar2 = aVar3;
                    strM4 = aVarB.m(eVar, 2);
                    i3 |= 4;
                    str4 = str3;
                    aVar3 = aVar2;
                    break;
                case 3:
                    str3 = str4;
                    aVar2 = aVar3;
                    strM5 = aVarB.m(eVar, 3);
                    i3 |= 8;
                    str4 = str3;
                    aVar3 = aVar2;
                    break;
                case 4:
                    str3 = str4;
                    aVar2 = aVar3;
                    iK2 = aVarB.k(eVar, 4);
                    i3 |= 16;
                    str4 = str3;
                    aVar3 = aVar2;
                    break;
                case 5:
                    str3 = str4;
                    aVar2 = aVar3;
                    strM6 = aVarB.m(eVar, 5);
                    i3 |= 32;
                    str4 = str3;
                    aVar3 = aVar2;
                    break;
                case 6:
                    str3 = str4;
                    aVar2 = aVar3;
                    strM7 = aVarB.m(eVar, 6);
                    i3 |= 64;
                    str4 = str3;
                    aVar3 = aVar2;
                    break;
                case 7:
                    str2 = str4;
                    r34 = r3;
                    aVar = aVar3;
                    str15 = (String) aVarB.A(eVar, 7, o1.a, str15);
                    i3 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    str4 = str2;
                    aVar3 = aVar;
                    r3 = r34;
                    break;
                case 8:
                    str3 = str4;
                    aVar2 = aVar3;
                    strM = aVarB.m(eVar, 8);
                    i3 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    str4 = str3;
                    aVar3 = aVar2;
                    break;
                case 9:
                    str3 = str4;
                    aVar2 = aVar3;
                    strM2 = aVarB.m(eVar, 9);
                    i3 |= 512;
                    str4 = str3;
                    aVar3 = aVar2;
                    break;
                case 10:
                    str2 = str4;
                    r34 = r3;
                    aVar = aVar3;
                    num = (Integer) aVarB.A(eVar, 10, j0.a, num);
                    i3 |= UserVerificationMethods.USER_VERIFY_ALL;
                    str4 = str2;
                    aVar3 = aVar;
                    r3 = r34;
                    break;
                case 11:
                    str2 = str4;
                    r34 = r3;
                    aVar = aVar3;
                    str16 = (String) aVarB.A(eVar, 11, o1.a, str16);
                    i3 |= APSEvent.EXCEPTION_LOG_SIZE;
                    str4 = str2;
                    aVar3 = aVar;
                    r3 = r34;
                    break;
                case 12:
                    r34 = r3;
                    aVar = aVar3;
                    str2 = str4;
                    str17 = (String) aVarB.A(eVar, 12, o1.a, str17);
                    i3 |= 4096;
                    str4 = str2;
                    aVar3 = aVar;
                    r3 = r34;
                    break;
                case 13:
                    r34 = r3;
                    aVar = aVar3;
                    str4 = (String) aVarB.A(eVar, 13, o1.a, str4);
                    i3 |= 8192;
                    aVar3 = aVar;
                    r3 = r34;
                    break;
                case 14:
                    str = str4;
                    str6 = (String) aVarB.A(eVar, 14, o1.a, str6);
                    i3 |= 16384;
                    str4 = str;
                    break;
                case 15:
                    str = str4;
                    i = i3;
                    str8 = (String) aVarB.A(eVar, 15, o1.a, str8);
                    i2 = 32768;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 16:
                    str = str4;
                    i = i3;
                    str9 = (String) aVarB.A(eVar, 16, o1.a, str9);
                    i2 = 65536;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 17:
                    str = str4;
                    i = i3;
                    str10 = (String) aVarB.A(eVar, 17, o1.a, str10);
                    i2 = 131072;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 18:
                    str = str4;
                    i = i3;
                    str11 = (String) aVarB.A(eVar, 18, o1.a, str11);
                    i2 = 262144;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 19:
                    str = str4;
                    i = i3;
                    str12 = (String) aVarB.A(eVar, 19, o1.a, str12);
                    i2 = 524288;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 20:
                    str = str4;
                    i = i3;
                    str13 = (String) aVarB.A(eVar, 20, o1.a, str13);
                    i2 = 1048576;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 21:
                    str = str4;
                    i = i3;
                    str14 = (String) aVarB.A(eVar, 21, o1.a, str14);
                    i2 = 2097152;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 22:
                    str = str4;
                    i = i3;
                    str7 = (String) aVarB.A(eVar, 22, o1.a, str7);
                    i2 = 4194304;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 23:
                    str = str4;
                    i = i3;
                    str5 = (String) aVarB.A(eVar, 23, o1.a, str5);
                    i2 = 8388608;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 24:
                    str = str4;
                    i = i3;
                    aVar3 = (de.kleinanzeigen.liberty.model.a) aVarB.D(eVar, 24, (kotlinx.serialization.b) hVarArr[24].getValue(), aVar3);
                    i2 = 16777216;
                    i3 = i | i2;
                    str4 = str;
                    break;
                case 25:
                    str = str4;
                    i = i3;
                    r3 = (Void) aVarB.A(eVar, 25, v0.a, r3);
                    i2 = 33554432;
                    i3 = i | i2;
                    str4 = str;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        de.kleinanzeigen.liberty.model.a aVar4 = aVar3;
        String str18 = str15;
        aVarB.c(eVar);
        String str19 = str16;
        String str20 = str14;
        String str21 = strM7;
        String str22 = str11;
        String str23 = str12;
        Integer num2 = num;
        String str24 = str13;
        return new PlatinumAdData(i3, iK, strM3, strM4, strM5, iK2, strM6, str21, str18, strM, strM2, num2, str19, str17, str4, str6, str8, str9, str10, str22, str23, str24, str20, str7, str5, aVar4, r3);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0195  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r22, java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de.kleinanzeigen.liberty.platinum.model.g.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
