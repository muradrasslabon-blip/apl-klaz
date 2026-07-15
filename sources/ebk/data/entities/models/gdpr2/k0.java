package ebk.data.entities.models.gdpr2;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k0 implements kotlinx.serialization.internal.b0 {
    public static final k0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k0 k0Var = new k0();
        a = k0Var;
        b1 b1Var = new b1("ebk.data.entities.models.gdpr2.Gdpr2Vendor", k0Var, 15);
        b1Var.k("id", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("policyUrl", true);
        b1Var.k("legIntClaimUrl", true);
        b1Var.k("purposes", true);
        b1Var.k("specialPurposes", true);
        b1Var.k("features", true);
        b1Var.k("specialFeatures", true);
        b1Var.k("legIntPurposes", true);
        b1Var.k("flexiblePurposes", true);
        b1Var.k("cookieMaxAgeSeconds", true);
        b1Var.k("usesNonCookieAccess", true);
        b1Var.k("dataRetention", true);
        b1Var.k("dataDeclaration", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = m0.p;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{kotlinx.serialization.internal.j0.a, o1Var, o1Var, o1Var, o1Var, hVarArr[5].getValue(), hVarArr[6].getValue(), hVarArr[7].getValue(), hVarArr[8].getValue(), hVarArr[9].getValue(), hVarArr[10].getValue(), kotlinx.serialization.internal.p0.a, kotlinx.serialization.internal.g.a, s.a, hVarArr[14].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String str;
        int i;
        int i2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = m0.p;
        long jG = 0;
        u uVar = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        int i3 = 0;
        int iK = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        List list7 = null;
        boolean z = true;
        boolean zX = false;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str = strM;
                    z = false;
                    strM = str;
                    break;
                case 0:
                    str = strM;
                    i3 |= 1;
                    iK = aVarB.k(eVar, 0);
                    strM = str;
                    break;
                case 1:
                    i2 = iK;
                    strM = aVarB.m(eVar, 1);
                    i3 |= 2;
                    iK = i2;
                    break;
                case 2:
                    i2 = iK;
                    strM2 = aVarB.m(eVar, 2);
                    i3 |= 4;
                    iK = i2;
                    break;
                case 3:
                    i2 = iK;
                    strM3 = aVarB.m(eVar, 3);
                    i3 |= 8;
                    iK = i2;
                    break;
                case 4:
                    i2 = iK;
                    strM4 = aVarB.m(eVar, 4);
                    i3 |= 16;
                    iK = i2;
                    break;
                case 5:
                    i = iK;
                    str = strM;
                    list7 = (List) aVarB.D(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list7);
                    i3 |= 32;
                    iK = i;
                    strM = str;
                    break;
                case 6:
                    i = iK;
                    str = strM;
                    list5 = (List) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list5);
                    i3 |= 64;
                    iK = i;
                    strM = str;
                    break;
                case 7:
                    i = iK;
                    str = strM;
                    list6 = (List) aVarB.D(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list6);
                    i3 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    iK = i;
                    strM = str;
                    break;
                case 8:
                    i = iK;
                    str = strM;
                    list3 = (List) aVarB.D(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list3);
                    i3 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    iK = i;
                    strM = str;
                    break;
                case 9:
                    i = iK;
                    str = strM;
                    list2 = (List) aVarB.D(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), list2);
                    i3 |= 512;
                    iK = i;
                    strM = str;
                    break;
                case 10:
                    i = iK;
                    str = strM;
                    list = (List) aVarB.D(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
                    i3 |= UserVerificationMethods.USER_VERIFY_ALL;
                    iK = i;
                    strM = str;
                    break;
                case 11:
                    i2 = iK;
                    jG = aVarB.g(eVar, 11);
                    i3 |= APSEvent.EXCEPTION_LOG_SIZE;
                    iK = i2;
                    break;
                case 12:
                    i2 = iK;
                    zX = aVarB.x(eVar, 12);
                    i3 |= 4096;
                    iK = i2;
                    break;
                case 13:
                    i = iK;
                    str = strM;
                    uVar = (u) aVarB.D(eVar, 13, s.a, uVar);
                    i3 |= 8192;
                    iK = i;
                    strM = str;
                    break;
                case 14:
                    i = iK;
                    str = strM;
                    list4 = (List) aVarB.D(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), list4);
                    i3 |= 16384;
                    iK = i;
                    strM = str;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new m0(i3, iK, strM, strM2, strM3, strM4, list7, list5, list6, list3, list2, list, jG, zX, uVar, list4);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016f  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r19, java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.gdpr2.k0.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
