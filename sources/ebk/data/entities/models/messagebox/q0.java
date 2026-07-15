package ebk.data.entities.models.messagebox;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.payment.g6;
import ebk.data.entities.models.payment.n2;
import ebk.data.entities.models.payment.o7;
import ebk.data.entities.models.payment.q6;
import ebk.data.entities.models.payment.v5;
import ebk.data.entities.models.payment.w7;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q0 implements kotlinx.serialization.internal.b0 {
    public static final q0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        q0 q0Var = new q0();
        a = q0Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.messagebox.MessageAction", q0Var, 40);
        b1Var.k("actionType", true);
        b1Var.k("variant", true);
        b1Var.k("buyerFeeInEuroCent", true);
        b1Var.k("buyerTotalInEuroCent", true);
        b1Var.k("totalInEuroCent", true);
        b1Var.k("paymentId", true);
        b1Var.k("offerId", true);
        b1Var.k("offeredPriceInEuroCent", true);
        b1Var.k("itemPriceInEuroCent", true);
        b1Var.k("shippingAddressAsString", true);
        b1Var.k("carrierName", true);
        b1Var.k("trackingNumber", true);
        b1Var.k("verificationState", true);
        b1Var.k("ticketUrl", true);
        b1Var.k("redirectUrl", true);
        b1Var.k("oppTermsAndConditionsVersion", true);
        b1Var.k("termsAndConditionsChangeInfo", true);
        b1Var.k("ctaText", true);
        b1Var.k("surveyHint", true);
        b1Var.k("importantSurvey", true);
        b1Var.k("paymentMethod", true);
        b1Var.k("shippingCostInEuroCent", true);
        b1Var.k("shippingType", true);
        b1Var.k("carrierId", true);
        b1Var.k("sellerTotalInEuroCent", true);
        b1Var.k("labelGeneratingPossible", true);
        b1Var.k("qrCodeUrl", true);
        b1Var.k("shippingOptionName", true);
        b1Var.k("shippingOptionDescription", true);
        b1Var.k("shippingPaymentFlow", true);
        b1Var.k("liabilityLimitInEuroCent", true);
        b1Var.k("openInAppBrowser", true);
        b1Var.k("url", true);
        b1Var.k("buyNowExpirationPeriodInHours", true);
        b1Var.k("counterOfferEnabled", true);
        b1Var.k("transactionId", true);
        b1Var.k("negotiationId", true);
        b1Var.k("disputeId", true);
        b1Var.k("paymentServiceProviderType", true);
        b1Var.k("hasBeenProvidedToOtherPsp", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = s0.O;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), j0Var, j0Var, j0Var, o1Var, o1Var, j0Var, j0Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, gVar, hVarArr[20].getValue(), j0Var, hVarArr[22].getValue(), o1Var, j0Var, gVar, o1Var, o1Var, o1Var, q6.e, j0Var, gVar, o1Var, j0Var, gVar, o1Var, o1Var, o1Var, hVarArr[38].getValue(), gVar};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        int i;
        kotlin.h[] hVarArr;
        int i2;
        int i3;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr2 = s0.O;
        int i4 = 0;
        v5 v5Var = null;
        o7 o7Var = null;
        g6 g6Var = null;
        int i5 = 1;
        n2 n2Var = null;
        int i6 = 0;
        int i7 = 0;
        u0 u0Var = null;
        w7 w7Var = null;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        String strM = null;
        String strM2 = null;
        int iK4 = 0;
        int iK5 = 0;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        String strM11 = null;
        String strM12 = null;
        boolean zX = false;
        int iK6 = 0;
        String strM13 = null;
        int iK7 = 0;
        boolean zX2 = false;
        String strM14 = null;
        String strM15 = null;
        String strM16 = null;
        int iK8 = 0;
        boolean zX3 = false;
        String strM17 = null;
        int iK9 = 0;
        boolean zX4 = false;
        String strM18 = null;
        String strM19 = null;
        String strM20 = null;
        boolean zX5 = false;
        while (i5 != 0) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    i = i4;
                    hVarArr = hVarArr2;
                    i2 = i;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 0:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    i = i4;
                    u0Var = (u0) aVarB.D(eVar, i, (kotlinx.serialization.b) hVarArr[i4].getValue(), u0Var);
                    i6 |= 1;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 1:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    w7Var = (w7) aVarB.D(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), w7Var);
                    i6 |= 2;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 2:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK = aVarB.k(eVar, 2);
                    i6 |= 4;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 3:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK2 = aVarB.k(eVar, 3);
                    i6 |= 8;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 4:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK3 = aVarB.k(eVar, 4);
                    i6 |= 16;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 5:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM = aVarB.m(eVar, 5);
                    i6 |= 32;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 6:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM2 = aVarB.m(eVar, 6);
                    i6 |= 64;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 7:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK4 = aVarB.k(eVar, 7);
                    i6 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 8:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK5 = aVarB.k(eVar, 8);
                    i6 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 9:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM3 = aVarB.m(eVar, 9);
                    i6 |= 512;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 10:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM4 = aVarB.m(eVar, 10);
                    i6 |= UserVerificationMethods.USER_VERIFY_ALL;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 11:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM5 = aVarB.m(eVar, 11);
                    i6 |= APSEvent.EXCEPTION_LOG_SIZE;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 12:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM6 = aVarB.m(eVar, 12);
                    i6 |= 4096;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 13:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM7 = aVarB.m(eVar, 13);
                    i6 |= 8192;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 14:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM8 = aVarB.m(eVar, 14);
                    i6 |= 16384;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 15:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM9 = aVarB.m(eVar, 15);
                    i3 = 32768;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 16:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM10 = aVarB.m(eVar, 16);
                    i3 = 65536;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 17:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM11 = aVarB.m(eVar, 17);
                    i3 = 131072;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 18:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM12 = aVarB.m(eVar, 18);
                    i3 = 262144;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 19:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    zX = aVarB.x(eVar, 19);
                    i3 = 524288;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 20:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    n2Var = (n2) aVarB.D(eVar, 20, (kotlinx.serialization.b) hVarArr[20].getValue(), n2Var);
                    i3 = 1048576;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 21:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK6 = aVarB.k(eVar, 21);
                    i3 = 2097152;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 22:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    g6Var = (g6) aVarB.D(eVar, 22, (kotlinx.serialization.b) hVarArr[22].getValue(), g6Var);
                    i3 = 4194304;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 23:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM13 = aVarB.m(eVar, 23);
                    i3 = 8388608;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 24:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK7 = aVarB.k(eVar, 24);
                    i3 = 16777216;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 25:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    zX2 = aVarB.x(eVar, 25);
                    i3 = 33554432;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 26:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM14 = aVarB.m(eVar, 26);
                    i3 = 67108864;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 27:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM15 = aVarB.m(eVar, 27);
                    i3 = 134217728;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 28:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM16 = aVarB.m(eVar, 28);
                    i3 = 268435456;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 29:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    o7Var = (o7) aVarB.D(eVar, 29, q6.e, o7Var);
                    i3 = 536870912;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 30:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK8 = aVarB.k(eVar, 30);
                    i3 = 1073741824;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 31:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    zX3 = aVarB.x(eVar, 31);
                    i3 = Integer.MIN_VALUE;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 32:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM17 = aVarB.m(eVar, 32);
                    i7 |= 1;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 33:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK9 = aVarB.k(eVar, 33);
                    i7 |= 2;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 34:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    zX4 = aVarB.x(eVar, 34);
                    i7 |= 4;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 35:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM18 = aVarB.m(eVar, 35);
                    i7 |= 8;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 36:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM19 = aVarB.m(eVar, 36);
                    i7 |= 16;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 37:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM20 = aVarB.m(eVar, 37);
                    i7 |= 32;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 38:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    v5Var = (v5) aVarB.D(eVar, 38, (kotlinx.serialization.b) hVarArr[38].getValue(), v5Var);
                    i7 |= 64;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 39:
                    hVarArr = hVarArr2;
                    zX5 = aVarB.x(eVar, 39);
                    i7 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    i2 = i5;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new s0(i6, i7, u0Var, w7Var, iK, iK2, iK3, strM, strM2, iK4, iK5, strM3, strM4, strM5, strM6, strM7, strM8, strM9, strM10, strM11, strM12, zX, n2Var, iK6, g6Var, strM13, iK7, zX2, strM14, strM15, strM16, o7Var, iK8, zX3, strM17, iK9, zX4, strM18, strM19, strM20, v5Var, zX5);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x020c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x028e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0306 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x032c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01cc  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r45, java.lang.Object r46) {
        /*
            Method dump skipped, instruction units count: 951
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.messagebox.q0.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
