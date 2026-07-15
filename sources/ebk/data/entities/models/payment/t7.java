package ebk.data.entities.models.payment;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t7 implements kotlinx.serialization.internal.b0 {
    public static final t7 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        t7 t7Var = new t7();
        a = t7Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.payment.StatusAction", t7Var, 34);
        b1Var.k("actionType", true);
        b1Var.k("variant", true);
        b1Var.k("offerId", true);
        b1Var.k("negotiationId", true);
        b1Var.k("showOnboardingInformation", true);
        b1Var.k("verificationState", true);
        b1Var.k("sellerTotalInEuroCent", true);
        b1Var.k("buyerFeeInEuroCent", true);
        b1Var.k("buyerTotalInEuroCent", true);
        b1Var.k("shippingCostInEuroCent", true);
        b1Var.k("itemPriceInEuroCent", true);
        b1Var.k("shippingType", true);
        b1Var.k("carrierId", true);
        b1Var.k("carrierName", true);
        b1Var.k("trackingNumber", true);
        b1Var.k("shippingOptionName", true);
        b1Var.k("shippingOptionDescription", true);
        b1Var.k("oppTermsAndConditionsVersion", true);
        b1Var.k("termsAndConditionsChangeInfo", true);
        b1Var.k("redirectUrl", true);
        b1Var.k("paymentMethod", true);
        b1Var.k("ticketUrl", true);
        b1Var.k("adPriceInEuroCent", true);
        b1Var.k("paymentState", true);
        b1Var.k("qrCodeUrl", true);
        b1Var.k("liabilityLimitInEuroCent", true);
        b1Var.k("shippingPaymentFlow", true);
        b1Var.k("ctaText", true);
        b1Var.k("buyNowExpirationPeriodInHours", true);
        b1Var.k("counterOfferEnabled", true);
        b1Var.k("transactionId", true);
        b1Var.k("paymentServiceProviderType", true);
        b1Var.k("hasBeenProvidedToOtherPsp", true);
        b1Var.k("disputeId", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = StatusAction.I;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        kotlinx.serialization.internal.j0 j0Var = kotlinx.serialization.internal.j0.a;
        return new kotlinx.serialization.b[]{hVarArr[0].getValue(), hVarArr[1].getValue(), o1Var, o1Var, gVar, o1Var, j0Var, j0Var, j0Var, j0Var, j0Var, hVarArr[11].getValue(), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, hVarArr[20].getValue(), o1Var, j0Var, o1Var, o1Var, j0Var, q6.e, o1Var, j0Var, gVar, o1Var, hVarArr[31].getValue(), gVar, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        int i;
        kotlin.h[] hVarArr;
        int i2;
        int i3;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr2 = StatusAction.I;
        int i4 = 0;
        v5 v5Var = null;
        o7 o7Var = null;
        n2 n2Var = null;
        int i5 = 1;
        g6 g6Var = null;
        int i6 = 0;
        int i7 = 0;
        y7 y7Var = null;
        w7 w7Var = null;
        String strM = null;
        String strM2 = null;
        boolean zX = false;
        String strM3 = null;
        int iK = 0;
        int iK2 = 0;
        int iK3 = 0;
        int iK4 = 0;
        int iK5 = 0;
        String strM4 = null;
        String strM5 = null;
        String strM6 = null;
        String strM7 = null;
        String strM8 = null;
        String strM9 = null;
        String strM10 = null;
        String strM11 = null;
        String strM12 = null;
        int iK6 = 0;
        String strM13 = null;
        String strM14 = null;
        int iK7 = 0;
        String strM15 = null;
        int iK8 = 0;
        boolean zX2 = false;
        String strM16 = null;
        boolean zX3 = false;
        String strM17 = null;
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
                    y7Var = (y7) aVarB.D(eVar, i, (kotlinx.serialization.b) hVarArr[i4].getValue(), y7Var);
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
                    strM = aVarB.m(eVar, 2);
                    i6 |= 4;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 3:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM2 = aVarB.m(eVar, 3);
                    i6 |= 8;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 4:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    zX = aVarB.x(eVar, 4);
                    i6 |= 16;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 5:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM3 = aVarB.m(eVar, 5);
                    i6 |= 32;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 6:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK = aVarB.k(eVar, 6);
                    i6 |= 64;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 7:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK2 = aVarB.k(eVar, 7);
                    i6 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 8:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK3 = aVarB.k(eVar, 8);
                    i6 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 9:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK4 = aVarB.k(eVar, 9);
                    i6 |= 512;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 10:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    iK5 = aVarB.k(eVar, 10);
                    i6 |= UserVerificationMethods.USER_VERIFY_ALL;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 11:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    g6Var = (g6) aVarB.D(eVar, 11, (kotlinx.serialization.b) hVarArr[11].getValue(), g6Var);
                    i6 |= APSEvent.EXCEPTION_LOG_SIZE;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 12:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM4 = aVarB.m(eVar, 12);
                    i6 |= 4096;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 13:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM5 = aVarB.m(eVar, 13);
                    i6 |= 8192;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 14:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM6 = aVarB.m(eVar, 14);
                    i6 |= 16384;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 15:
                    hVarArr = hVarArr2;
                    i2 = i5;
                    strM7 = aVarB.m(eVar, 15);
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
                    strM8 = aVarB.m(eVar, 16);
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
                    strM9 = aVarB.m(eVar, 17);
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
                    strM10 = aVarB.m(eVar, 18);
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
                    strM11 = aVarB.m(eVar, 19);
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
                    strM12 = aVarB.m(eVar, 21);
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
                    iK6 = aVarB.k(eVar, 22);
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
                    strM14 = aVarB.m(eVar, 24);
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
                    iK7 = aVarB.k(eVar, 25);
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
                    o7Var = (o7) aVarB.D(eVar, 26, q6.e, o7Var);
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
                    iK8 = aVarB.k(eVar, 28);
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
                    zX2 = aVarB.x(eVar, 29);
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
                    strM16 = aVarB.m(eVar, 30);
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
                    v5Var = (v5) aVarB.D(eVar, 31, (kotlinx.serialization.b) hVarArr[31].getValue(), v5Var);
                    i3 = Integer.MIN_VALUE;
                    i6 |= i3;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 32:
                    hVarArr = hVarArr2;
                    zX3 = aVarB.x(eVar, 32);
                    i7 |= 1;
                    i2 = i5;
                    i = i4;
                    i4 = i;
                    hVarArr2 = hVarArr;
                    i5 = i2;
                    break;
                case 33:
                    hVarArr = hVarArr2;
                    strM17 = aVarB.m(eVar, 33);
                    i7 |= 2;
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
        return new StatusAction(i6, i7, y7Var, w7Var, strM, strM2, zX, strM3, iK, iK2, iK3, iK4, iK5, g6Var, strM4, strM5, strM6, strM7, strM8, strM9, strM10, strM11, n2Var, strM12, iK6, strM13, strM14, iK7, o7Var, strM15, iK8, zX2, strM16, v5Var, zX3, strM17);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02cc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x030e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b6  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r39, java.lang.Object r40) {
        /*
            Method dump skipped, instruction units count: 817
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.payment.t7.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
