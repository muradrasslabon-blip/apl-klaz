package ebk.data.entities.models;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Date;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z1 implements kotlinx.serialization.internal.b0 {
    public static final z1 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        z1 z1Var = new z1();
        a = z1Var;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.InterstitialPromotion", z1Var, 19);
        b1Var.k("additionalButtons", true);
        b1Var.k("body", true);
        b1Var.k("campaignId", true);
        b1Var.k("campaignName", true);
        b1Var.k("couponCode", true);
        b1Var.k("footnote", true);
        b1Var.k("icon", true);
        b1Var.k("title", true);
        b1Var.k("frequencyInSeconds", true);
        b1Var.k("repetition", true);
        b1Var.k("campaignEndDateTime", true);
        b1Var.k("iconHeader", true);
        b1Var.k("iconTitle", true);
        b1Var.k("iconText", true);
        b1Var.k("backgroundColor", true);
        b1Var.k("animationName", true);
        b1Var.k("isOffboarding", true);
        b1Var.k("icNameTrackingIdentifier", true);
        b1Var.k("icContentTrackingIdentifier", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        return new kotlinx.serialization.b[]{InterstitialPromotion.t[0].getValue(), o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.j0.a, ebk.data.entities.serializers.d.a, o1Var, o1Var, o1Var, o1Var, o1Var, kotlinx.serialization.internal.g.a, o1Var, o1Var};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        int i;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = InterstitialPromotion.t;
        Object obj = null;
        int i2 = 0;
        int iK = 0;
        boolean zX = false;
        List list = null;
        String strM = null;
        String strM2 = null;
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
        String strM13 = null;
        String strM14 = null;
        long jG = 0;
        boolean z = true;
        Date date = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    break;
                case 0:
                    list = (List) aVarB.D(eVar, 0, (kotlinx.serialization.b) hVarArr[0].getValue(), list);
                    i2 |= 1;
                    obj = null;
                    break;
                case 1:
                    strM = aVarB.m(eVar, 1);
                    i2 |= 2;
                    obj = null;
                    break;
                case 2:
                    strM2 = aVarB.m(eVar, 2);
                    i2 |= 4;
                    obj = null;
                    break;
                case 3:
                    strM3 = aVarB.m(eVar, 3);
                    i2 |= 8;
                    obj = null;
                    break;
                case 4:
                    strM4 = aVarB.m(eVar, 4);
                    i2 |= 16;
                    obj = null;
                    break;
                case 5:
                    strM5 = aVarB.m(eVar, 5);
                    i2 |= 32;
                    obj = null;
                    break;
                case 6:
                    strM6 = aVarB.m(eVar, 6);
                    i2 |= 64;
                    obj = null;
                    break;
                case 7:
                    strM7 = aVarB.m(eVar, 7);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    obj = null;
                    break;
                case 8:
                    jG = aVarB.g(eVar, 8);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    obj = null;
                    break;
                case 9:
                    iK = aVarB.k(eVar, 9);
                    i2 |= 512;
                    obj = null;
                    break;
                case 10:
                    date = (Date) aVarB.D(eVar, 10, ebk.data.entities.serializers.d.a, date);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    obj = null;
                    break;
                case 11:
                    strM8 = aVarB.m(eVar, 11);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                case 12:
                    strM9 = aVarB.m(eVar, 12);
                    i2 |= 4096;
                    break;
                case 13:
                    strM10 = aVarB.m(eVar, 13);
                    i2 |= 8192;
                    break;
                case 14:
                    strM11 = aVarB.m(eVar, 14);
                    i2 |= 16384;
                    break;
                case 15:
                    strM12 = aVarB.m(eVar, 15);
                    i = 32768;
                    i2 |= i;
                    break;
                case 16:
                    zX = aVarB.x(eVar, 16);
                    i = 65536;
                    i2 |= i;
                    break;
                case 17:
                    strM13 = aVarB.m(eVar, 17);
                    i = 131072;
                    i2 |= i;
                    break;
                case 18:
                    strM14 = aVarB.m(eVar, 18);
                    i = 262144;
                    i2 |= i;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return obj;
            }
        }
        aVarB.c(eVar);
        return new InterstitialPromotion(i2, list, strM, strM2, strM3, strM4, strM5, strM6, strM7, jG, iK, date, strM8, strM9, strM10, strM11, strM12, zX, strM13, strM14);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0190 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017c  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r24, java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.z1.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
