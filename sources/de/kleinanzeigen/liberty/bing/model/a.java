package de.kleinanzeigen.liberty.bing.model;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.v0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements b0 {
    public static final a a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        a aVar = new a();
        a = aVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.bing.model.BingAdData", aVar, 19);
        b1Var.k("productInfoURL", true);
        b1Var.k("imageURL", true);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMSalePrice, true);
        b1Var.k(AdjustSociomantic.SCMCurrency, true);
        b1Var.k("advertiserName", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("originalPrice", true);
        b1Var.k("shipmentCost", true);
        b1Var.k("shipmentCostValue", true);
        b1Var.k("pricePerUnit", true);
        b1Var.k("energeticClass", true);
        b1Var.k("impressionToken", true);
        b1Var.k("visibilityFeedbackURL", true);
        b1Var.k("dsaAdvertiserName", true);
        b1Var.k("pageLoadPingURL", true);
        b1Var.k("clickPingURL", true);
        b1Var.k("adType", true);
        b1Var.k("data", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = BingAdData.t;
        o1 o1Var = o1.a;
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, j0Var, o1Var, o1Var, o1Var, j0Var, o1Var, j0Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, hVarArr[17].getValue(), io.ktor.utils.io.charsets.b.d(v0.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        int i;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = BingAdData.t;
        Void r5 = null;
        boolean z = true;
        de.kleinanzeigen.liberty.model.a aVar = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        int iK = 0;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        int iK2 = 0;
        String strM7 = null;
        int iK3 = 0;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        String strM11 = null;
        String strM12 = null;
        String strM13 = null;
        String strM14 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strM = aVarB.m(eVar, 0);
                    i2 |= 1;
                    continue;
                case 1:
                    strM2 = aVarB.m(eVar, 1);
                    i2 |= 2;
                    continue;
                case 2:
                    strM3 = aVarB.m(eVar, 2);
                    i2 |= 4;
                    continue;
                case 3:
                    iK = aVarB.k(eVar, 3);
                    i2 |= 8;
                    continue;
                case 4:
                    strM4 = aVarB.m(eVar, 4);
                    i2 |= 16;
                    continue;
                case 5:
                    strM5 = aVarB.m(eVar, 5);
                    i2 |= 32;
                    continue;
                case 6:
                    strM6 = aVarB.m(eVar, 6);
                    i2 |= 64;
                    continue;
                case 7:
                    iK2 = aVarB.k(eVar, 7);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    continue;
                case 8:
                    strM7 = aVarB.m(eVar, 8);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    continue;
                case 9:
                    iK3 = aVarB.k(eVar, 9);
                    i2 |= 512;
                    continue;
                case 10:
                    strM8 = aVarB.m(eVar, 10);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    continue;
                case 11:
                    strM9 = aVarB.m(eVar, 11);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    continue;
                case 12:
                    strM10 = aVarB.m(eVar, 12);
                    i2 |= 4096;
                    continue;
                case 13:
                    strM11 = aVarB.m(eVar, 13);
                    i2 |= 8192;
                    continue;
                case 14:
                    strM12 = aVarB.m(eVar, 14);
                    i2 |= 16384;
                    continue;
                case 15:
                    strM13 = aVarB.m(eVar, 15);
                    i = 32768;
                    break;
                case 16:
                    strM14 = aVarB.m(eVar, 16);
                    i = 65536;
                    break;
                case 17:
                    aVar = (de.kleinanzeigen.liberty.model.a) aVarB.D(eVar, 17, (kotlinx.serialization.b) hVarArr[17].getValue(), aVar);
                    i = 131072;
                    break;
                case 18:
                    r5 = (Void) aVarB.A(eVar, 18, v0.a, r5);
                    i = 262144;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
            i2 |= i;
        }
        aVarB.c(eVar);
        return new BingAdData(i2, strM, strM2, strM3, iK, strM4, strM5, strM6, iK2, strM7, iK3, strM8, strM9, strM10, strM11, strM12, strM13, strM14, aVar, r5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01a3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015d  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de.kleinanzeigen.liberty.bing.model.a.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
