package de.kleinanzeigen.liberty.bing;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.collections.g0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements b0 {
    public static final m a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        m mVar = new m();
        a = mVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.bing.BingSettings", mVar, 16);
        b1Var.k("usePrefetching", true);
        b1Var.k("isFullWidth", true);
        b1Var.k("isHideOnFailedLoad", true);
        b1Var.k("refreshOnImages", true);
        b1Var.k("loadBefore", true);
        b1Var.k("layoutName", true);
        b1Var.k("adUnitId", true);
        b1Var.k("mkt", true);
        b1Var.k("textFormat", true);
        b1Var.k("textDecorations", true);
        b1Var.k("templateId", true);
        b1Var.k("numberOfAds", true);
        b1Var.k("useAdp", true);
        b1Var.k("supportedProductAdExtensions", true);
        b1Var.k("prioritizedKeywordStrategies", true);
        b1Var.k("prefetchPriority", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = o.q;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        j0 j0Var = j0.a;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{gVar, gVar, gVar, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(de.kleinanzeigen.liberty.utils.serializers.b.a), j0Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), gVar, io.ktor.utils.io.charsets.b.d(o1Var), j0Var, gVar, io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[13].getValue()), hVarArr[14].getValue(), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Integer num;
        int i;
        String str;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = o.q;
        List list = null;
        List list2 = null;
        String str2 = null;
        String str3 = null;
        Integer num2 = null;
        int i2 = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        Integer num3 = null;
        Integer num4 = null;
        de.kleinanzeigen.liberty.model.f fVar = null;
        int iK = 0;
        String strM = null;
        boolean zX4 = false;
        int iK2 = 0;
        boolean zX5 = false;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    i = iK;
                    z = false;
                    iK = i;
                    break;
                case 0:
                    i = iK;
                    zX = aVarB.x(eVar, 0);
                    i2 |= 1;
                    iK = i;
                    break;
                case 1:
                    i = iK;
                    i2 |= 2;
                    zX2 = aVarB.x(eVar, 1);
                    iK = i;
                    break;
                case 2:
                    zX3 = aVarB.x(eVar, 2);
                    i2 |= 4;
                    break;
                case 3:
                    i = iK;
                    str = strM;
                    num3 = (Integer) aVarB.A(eVar, 3, j0.a, num3);
                    i2 |= 8;
                    strM = str;
                    iK = i;
                    break;
                case 4:
                    i = iK;
                    str = strM;
                    num4 = (Integer) aVarB.A(eVar, 4, j0.a, num4);
                    i2 |= 16;
                    strM = str;
                    iK = i;
                    break;
                case 5:
                    i = iK;
                    str = strM;
                    fVar = (de.kleinanzeigen.liberty.model.f) aVarB.A(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
                    i2 |= 32;
                    strM = str;
                    iK = i;
                    break;
                case 6:
                    iK = aVarB.k(eVar, 6);
                    i2 |= 64;
                    break;
                case 7:
                    i = iK;
                    strM = aVarB.m(eVar, 7);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    iK = i;
                    break;
                case 8:
                    i = iK;
                    str = strM;
                    str3 = (String) aVarB.A(eVar, 8, o1.a, str3);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    strM = str;
                    iK = i;
                    break;
                case 9:
                    i = iK;
                    zX4 = aVarB.x(eVar, 9);
                    i2 |= 512;
                    iK = i;
                    break;
                case 10:
                    i = iK;
                    str = strM;
                    str2 = (String) aVarB.A(eVar, 10, o1.a, str2);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    strM = str;
                    iK = i;
                    break;
                case 11:
                    i = iK;
                    iK2 = aVarB.k(eVar, 11);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    iK = i;
                    break;
                case 12:
                    i = iK;
                    zX5 = aVarB.x(eVar, 12);
                    i2 |= 4096;
                    iK = i;
                    break;
                case 13:
                    i = iK;
                    str = strM;
                    list2 = (List) aVarB.A(eVar, 13, (kotlinx.serialization.b) hVarArr[13].getValue(), list2);
                    i2 |= 8192;
                    strM = str;
                    iK = i;
                    break;
                case 14:
                    i = iK;
                    str = strM;
                    list = (List) aVarB.D(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), list);
                    i2 |= 16384;
                    strM = str;
                    iK = i;
                    break;
                case 15:
                    str = strM;
                    i = iK;
                    num2 = (Integer) aVarB.A(eVar, 15, j0.a, num2);
                    i2 |= 32768;
                    strM = str;
                    iK = i;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        int i3 = iK;
        String str4 = strM;
        aVarB.c(eVar);
        o oVar = new o();
        if ((i2 & 1) == 0) {
            oVar.a = false;
        } else {
            oVar.a = zX;
        }
        if ((i2 & 2) == 0) {
            oVar.b = false;
        } else {
            oVar.b = zX2;
        }
        if ((i2 & 4) == 0) {
            oVar.c = false;
        } else {
            oVar.c = zX3;
        }
        if ((i2 & 8) == 0) {
            num = null;
            oVar.d = null;
        } else {
            num = null;
            oVar.d = num3;
        }
        if ((i2 & 16) == 0) {
            oVar.e = num;
        } else {
            oVar.e = num4;
        }
        if ((i2 & 32) == 0) {
            oVar.f = de.kleinanzeigen.liberty.model.f.DEFAULT;
        } else {
            oVar.f = fVar;
        }
        oVar.g = (i2 & 64) == 0 ? 0 : i3;
        if ((i2 & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            oVar.h = "";
        } else {
            oVar.h = str4;
        }
        if ((i2 & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            oVar.i = null;
        } else {
            oVar.i = str3;
        }
        if ((i2 & 512) == 0) {
            oVar.j = false;
        } else {
            oVar.j = zX4;
        }
        if ((i2 & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            oVar.k = null;
        } else {
            oVar.k = str2;
        }
        if ((i2 & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            oVar.l = 1;
        } else {
            oVar.l = iK2;
        }
        if ((i2 & 4096) == 0) {
            oVar.m = false;
        } else {
            oVar.m = zX5;
        }
        if ((i2 & 8192) == 0) {
            oVar.n = null;
        } else {
            oVar.n = list2;
        }
        if ((i2 & 16384) == 0) {
            oVar.o = g0.a;
        } else {
            oVar.o = list;
        }
        if ((i2 & 32768) == 0) {
            oVar.p = null;
            return oVar;
        }
        oVar.p = num2;
        return oVar;
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x013c  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r19, java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de.kleinanzeigen.liberty.bing.m.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
