package de.kleinanzeigen.liberty.unified_auction;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.collections.g0;
import kotlin.collections.v;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements b0 {
    public static final l a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l lVar = new l();
        a = lVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.unified_auction.UnifiedAuctionSettings", lVar, 32);
        b1Var.k("usePrefetching", true);
        b1Var.k("isFullWidth", true);
        b1Var.k("isHideOnFailedLoad", true);
        b1Var.k("refreshOnImages", true);
        b1Var.k("loadBefore", true);
        b1Var.k("layoutName", true);
        b1Var.k("adUnitIdAndroid", true);
        b1Var.k("templateId", true);
        b1Var.k("templateHeadlineKey", true);
        b1Var.k("templateBodyKey", true);
        b1Var.k("templateImageKey", true);
        b1Var.k("templateContentKey", true);
        b1Var.k("size", true);
        b1Var.k("prebidConfigId", true);
        b1Var.k("amazonPublisherId", true);
        b1Var.k("amazonSize", true);
        b1Var.k("placeholderSize", true);
        b1Var.k("timeout", true);
        b1Var.k("amazonUuid", true);
        b1Var.k("page", true);
        b1Var.k("onlyBanner", true);
        b1Var.k("onlyCustomRendering", true);
        b1Var.k("onlyNativeWithTemplateId", true);
        b1Var.k("isInterstitial", true);
        b1Var.k("interstitialMinWidthPerc", true);
        b1Var.k("interstitialMinHeightPerc", true);
        b1Var.k("prebidFormat", true);
        b1Var.k("amazonFormat", true);
        b1Var.k("isPrebidNative", true);
        b1Var.k("collapsible", true);
        b1Var.k("showInterstitialOnEvent", true);
        b1Var.k("prefetchPriority", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = n.G;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        j0 j0Var = j0.a;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{gVar, gVar, gVar, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(de.kleinanzeigen.liberty.utils.serializers.b.a), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, hVarArr[12].getValue(), o1Var, o1Var, de.kleinanzeigen.liberty.utils.serializers.a.a, o1Var, io.ktor.utils.io.charsets.b.d(j0Var), o1Var, o1Var, gVar, gVar, gVar, gVar, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[26].getValue()), hVarArr[27].getValue(), gVar, gVar, hVarArr[30].getValue(), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        boolean z;
        Integer num;
        boolean z2;
        Integer num2;
        boolean z3;
        boolean zX;
        Integer num3;
        Integer num4;
        Integer num5;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = n.G;
        Integer num6 = null;
        Integer num7 = null;
        AdSize adSize = null;
        List list = null;
        Integer num8 = null;
        int i = 0;
        boolean z4 = false;
        Integer num9 = null;
        List list2 = null;
        Integer num10 = null;
        Integer num11 = null;
        de.kleinanzeigen.liberty.model.f fVar = null;
        List list3 = null;
        List list4 = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        boolean z5 = true;
        String strM8 = null;
        boolean zX2 = false;
        boolean zX3 = false;
        boolean zX4 = false;
        boolean zX5 = false;
        String strM9 = null;
        String str = null;
        String strM10 = null;
        boolean zX6 = false;
        boolean zX7 = false;
        boolean zX8 = false;
        boolean zX9 = false;
        while (z5) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    zX = z4;
                    num9 = num9;
                    z5 = false;
                    z4 = zX;
                    break;
                case 0:
                    num3 = num9;
                    i |= 1;
                    num10 = num10;
                    zX = aVarB.x(eVar, 0);
                    num9 = num3;
                    z4 = zX;
                    break;
                case 1:
                    zX = z4;
                    num3 = num9;
                    i |= 2;
                    zX9 = aVarB.x(eVar, 1);
                    num10 = num10;
                    num9 = num3;
                    z4 = zX;
                    break;
                case 2:
                    zX = z4;
                    num4 = num9;
                    i |= 4;
                    zX8 = aVarB.x(eVar, 2);
                    num9 = num4;
                    z4 = zX;
                    break;
                case 3:
                    zX = z4;
                    num4 = num9;
                    num10 = (Integer) aVarB.A(eVar, 3, j0.a, num10);
                    i |= 8;
                    num9 = num4;
                    z4 = zX;
                    break;
                case 4:
                    zX = z4;
                    num5 = num10;
                    num11 = (Integer) aVarB.A(eVar, 4, j0.a, num11);
                    i |= 16;
                    num10 = num5;
                    z4 = zX;
                    break;
                case 5:
                    zX = z4;
                    num5 = num10;
                    fVar = (de.kleinanzeigen.liberty.model.f) aVarB.A(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
                    i |= 32;
                    num10 = num5;
                    z4 = zX;
                    break;
                case 6:
                    zX = z4;
                    i |= 64;
                    strM10 = aVarB.m(eVar, 6);
                    z4 = zX;
                    break;
                case 7:
                    zX = z4;
                    String strM11 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    str = strM11;
                    z4 = zX;
                    break;
                case 8:
                    zX = z4;
                    strM = aVarB.m(eVar, 8);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    z4 = zX;
                    break;
                case 9:
                    zX = z4;
                    strM2 = aVarB.m(eVar, 9);
                    i |= 512;
                    z4 = zX;
                    break;
                case 10:
                    zX = z4;
                    strM3 = aVarB.m(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    z4 = zX;
                    break;
                case 11:
                    zX = z4;
                    strM4 = aVarB.m(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    z4 = zX;
                    break;
                case 12:
                    zX = z4;
                    num5 = num10;
                    list = (List) aVarB.D(eVar, 12, (kotlinx.serialization.b) hVarArr[12].getValue(), list);
                    i |= 4096;
                    num10 = num5;
                    z4 = zX;
                    break;
                case 13:
                    zX = z4;
                    i |= 8192;
                    strM5 = aVarB.m(eVar, 13);
                    z4 = zX;
                    break;
                case 14:
                    zX = z4;
                    i |= 16384;
                    strM6 = aVarB.m(eVar, 14);
                    z4 = zX;
                    break;
                case 15:
                    zX = z4;
                    num5 = num10;
                    adSize = (AdSize) aVarB.D(eVar, 15, de.kleinanzeigen.liberty.utils.serializers.a.a, adSize);
                    i |= 32768;
                    num10 = num5;
                    z4 = zX;
                    break;
                case 16:
                    zX = z4;
                    i |= 65536;
                    strM7 = aVarB.m(eVar, 16);
                    z4 = zX;
                    break;
                case 17:
                    zX = z4;
                    num5 = num10;
                    num7 = (Integer) aVarB.A(eVar, 17, j0.a, num7);
                    i |= 131072;
                    num10 = num5;
                    z4 = zX;
                    break;
                case 18:
                    zX = z4;
                    i |= 262144;
                    strM9 = aVarB.m(eVar, 18);
                    z4 = zX;
                    break;
                case 19:
                    zX = z4;
                    i |= 524288;
                    strM8 = aVarB.m(eVar, 19);
                    z4 = zX;
                    break;
                case 20:
                    zX = z4;
                    i |= 1048576;
                    zX2 = aVarB.x(eVar, 20);
                    z4 = zX;
                    break;
                case 21:
                    zX = z4;
                    i |= 2097152;
                    zX3 = aVarB.x(eVar, 21);
                    z4 = zX;
                    break;
                case 22:
                    zX = z4;
                    i |= 4194304;
                    zX4 = aVarB.x(eVar, 22);
                    z4 = zX;
                    break;
                case 23:
                    zX = z4;
                    i |= 8388608;
                    zX5 = aVarB.x(eVar, 23);
                    z4 = zX;
                    break;
                case 24:
                    zX = z4;
                    num5 = num10;
                    num8 = (Integer) aVarB.A(eVar, 24, j0.a, num8);
                    i |= 16777216;
                    num10 = num5;
                    z4 = zX;
                    break;
                case 25:
                    zX = z4;
                    num5 = num10;
                    num6 = (Integer) aVarB.A(eVar, 25, j0.a, num6);
                    i |= 33554432;
                    num10 = num5;
                    z4 = zX;
                    break;
                case 26:
                    zX = z4;
                    num5 = num10;
                    i |= 67108864;
                    list4 = (List) aVarB.A(eVar, 26, (kotlinx.serialization.b) hVarArr[26].getValue(), list4);
                    num10 = num5;
                    z4 = zX;
                    break;
                case 27:
                    zX = z4;
                    num5 = num10;
                    i |= 134217728;
                    list3 = (List) aVarB.D(eVar, 27, (kotlinx.serialization.b) hVarArr[27].getValue(), list3);
                    num10 = num5;
                    z4 = zX;
                    break;
                case 28:
                    zX = z4;
                    i |= 268435456;
                    zX6 = aVarB.x(eVar, 28);
                    z4 = zX;
                    break;
                case 29:
                    zX = z4;
                    i |= 536870912;
                    zX7 = aVarB.x(eVar, 29);
                    z4 = zX;
                    break;
                case 30:
                    zX = z4;
                    num5 = num10;
                    i |= 1073741824;
                    list2 = (List) aVarB.D(eVar, 30, (kotlinx.serialization.b) hVarArr[30].getValue(), list2);
                    num10 = num5;
                    z4 = zX;
                    break;
                case 31:
                    zX = z4;
                    num5 = num10;
                    i |= Integer.MIN_VALUE;
                    num9 = (Integer) aVarB.A(eVar, 31, j0.a, num9);
                    num10 = num5;
                    z4 = zX;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        boolean z6 = z4;
        Integer num12 = num9;
        Integer num13 = num10;
        aVarB.c(eVar);
        n nVar = new n();
        if ((i & 1) == 0) {
            z = false;
            nVar.a = false;
        } else {
            z = false;
            nVar.a = z6;
        }
        if ((i & 2) == 0) {
            nVar.b = z;
        } else {
            nVar.b = zX9;
        }
        if ((i & 4) == 0) {
            nVar.c = z;
        } else {
            nVar.c = zX8;
        }
        if ((i & 8) == 0) {
            num = null;
            nVar.d = null;
        } else {
            num = null;
            nVar.d = num13;
        }
        if ((i & 16) == 0) {
            nVar.e = num;
        } else {
            nVar.e = num11;
        }
        if ((i & 32) == 0) {
            nVar.f = de.kleinanzeigen.liberty.model.f.DEFAULT;
        } else {
            nVar.f = fVar;
        }
        if ((i & 64) == 0) {
            nVar.g = "";
        } else {
            nVar.g = strM10;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            nVar.h = "";
        } else {
            nVar.h = str;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            nVar.i = "";
        } else {
            nVar.i = strM;
        }
        if ((i & 512) == 0) {
            nVar.j = "";
        } else {
            nVar.j = strM2;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            nVar.k = "";
        } else {
            nVar.k = strM3;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            nVar.l = "";
        } else {
            nVar.l = strM4;
        }
        int i2 = i & 4096;
        g0 g0Var = g0.a;
        if (i2 == 0) {
            nVar.m = g0Var;
        } else {
            nVar.m = list;
        }
        if ((i & 8192) == 0) {
            nVar.n = "";
        } else {
            nVar.n = strM5;
        }
        if ((i & 16384) == 0) {
            nVar.o = "";
        } else {
            nVar.o = strM6;
        }
        if ((i & 32768) == 0) {
            AdSize adSize2 = AdSize.BANNER;
            adSize2.getClass();
            nVar.p = adSize2;
        } else {
            nVar.p = adSize;
        }
        if ((i & 65536) == 0) {
            nVar.q = "";
        } else {
            nVar.q = strM7;
        }
        if ((i & 131072) == 0) {
            nVar.r = null;
        } else {
            nVar.r = num7;
        }
        if ((i & 262144) == 0) {
            nVar.s = "";
        } else {
            nVar.s = strM9;
        }
        if ((i & 524288) == 0) {
            nVar.t = "";
        } else {
            nVar.t = strM8;
        }
        if ((i & 1048576) == 0) {
            z2 = false;
            nVar.u = false;
        } else {
            z2 = false;
            nVar.u = zX2;
        }
        if ((i & 2097152) == 0) {
            nVar.v = z2;
        } else {
            nVar.v = zX3;
        }
        if ((i & 4194304) == 0) {
            nVar.w = z2;
        } else {
            nVar.w = zX4;
        }
        if ((i & 8388608) == 0) {
            nVar.x = z2;
        } else {
            nVar.x = zX5;
        }
        if ((i & 16777216) == 0) {
            num2 = null;
            nVar.y = null;
        } else {
            num2 = null;
            nVar.y = num8;
        }
        if ((i & 33554432) == 0) {
            nVar.z = num2;
        } else {
            nVar.z = num6;
        }
        if ((i & 67108864) == 0) {
            nVar.A = g0Var;
        } else {
            nVar.A = list4;
        }
        if ((i & 134217728) == 0) {
            nVar.B = v.c(de.kleinanzeigen.liberty.unified_auction.amazon.f.BANNER);
        } else {
            nVar.B = list3;
        }
        if ((i & 268435456) == 0) {
            z3 = false;
            nVar.C = false;
        } else {
            z3 = false;
            nVar.C = zX6;
        }
        if ((i & 536870912) == 0) {
            nVar.D = z3;
        } else {
            nVar.D = zX7;
        }
        if ((i & 1073741824) == 0) {
            nVar.E = g0Var;
        } else {
            nVar.E = list2;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            nVar.F = null;
            return nVar;
        }
        nVar.F = num12;
        return nVar;
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x021f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x023f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0251 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ad  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r35, java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 754
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de.kleinanzeigen.liberty.unified_auction.l.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
