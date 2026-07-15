package ebk.data.entities.models;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements kotlinx.serialization.internal.b0 {
    public static final n a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        n nVar = new n();
        a = nVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.AttributeMetadataJson", nVar, 19);
        b1Var.k("search-param", true);
        b1Var.k("type", true);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, true);
        b1Var.k("localized-label", true);
        b1Var.k("write", true);
        b1Var.k("unit", true);
        b1Var.k("precision", true);
        b1Var.k("increment", true);
        b1Var.k("min-value", true);
        b1Var.k("max-value", true);
        b1Var.k("fake-sub-category", true);
        b1Var.k("group-name", true);
        b1Var.k("group-localized-label", true);
        b1Var.k("supported-value", true);
        b1Var.k("suggested-value", true);
        b1Var.k("search-multi-select", true);
        b1Var.k("date-type", true);
        b1Var.k("dependent-supported-value", true);
        b1Var.k("parent-name", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = p.t;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), gVar, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[13].getValue(), hVarArr[14].getValue(), gVar, io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[17].getValue(), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String str;
        String str2;
        int i;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = p.t;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        List list = null;
        String str12 = null;
        int i2 = 0;
        List list2 = null;
        String str13 = null;
        List list3 = null;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        String str17 = null;
        boolean z = true;
        boolean zX = false;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str18 = null;
        boolean zX2 = false;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str3 = str8;
                    str4 = str16;
                    z = false;
                    str16 = str4;
                    str8 = str3;
                    break;
                case 0:
                    str3 = str8;
                    str5 = str15;
                    str4 = str16;
                    strM = aVarB.m(eVar, 0);
                    i2 |= 1;
                    str15 = str5;
                    str16 = str4;
                    str8 = str3;
                    break;
                case 1:
                    str3 = str8;
                    str6 = str15;
                    strM2 = aVarB.m(eVar, 1);
                    i2 |= 2;
                    str15 = str6;
                    str8 = str3;
                    break;
                case 2:
                    str3 = str8;
                    str6 = str15;
                    strM3 = aVarB.m(eVar, 2);
                    i2 |= 4;
                    str15 = str6;
                    str8 = str3;
                    break;
                case 3:
                    str3 = str8;
                    str4 = str16;
                    str5 = str15;
                    str18 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str18);
                    i2 |= 8;
                    str15 = str5;
                    str16 = str4;
                    str8 = str3;
                    break;
                case 4:
                    str3 = str8;
                    str4 = str16;
                    str15 = (String) aVarB.A(eVar, 4, kotlinx.serialization.internal.o1.a, str15);
                    i2 |= 16;
                    str16 = str4;
                    str8 = str3;
                    break;
                case 5:
                    str6 = str15;
                    str3 = str8;
                    str16 = (String) aVarB.A(eVar, 5, kotlinx.serialization.internal.o1.a, str16);
                    i2 |= 32;
                    str15 = str6;
                    str8 = str3;
                    break;
                case 6:
                    str = str15;
                    str2 = str16;
                    str17 = (String) aVarB.A(eVar, 6, kotlinx.serialization.internal.o1.a, str17);
                    i2 |= 64;
                    str15 = str;
                    str16 = str2;
                    break;
                case 7:
                    str = str15;
                    str2 = str16;
                    str12 = (String) aVarB.A(eVar, 7, kotlinx.serialization.internal.o1.a, str12);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    str15 = str;
                    str16 = str2;
                    break;
                case 8:
                    str = str15;
                    str2 = str16;
                    str11 = (String) aVarB.A(eVar, 8, kotlinx.serialization.internal.o1.a, str11);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    str15 = str;
                    str16 = str2;
                    break;
                case 9:
                    str = str15;
                    str2 = str16;
                    str10 = (String) aVarB.A(eVar, 9, kotlinx.serialization.internal.o1.a, str10);
                    i2 |= 512;
                    str15 = str;
                    str16 = str2;
                    break;
                case 10:
                    str7 = str15;
                    zX = aVarB.x(eVar, 10);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    str15 = str7;
                    break;
                case 11:
                    str = str15;
                    str2 = str16;
                    str9 = (String) aVarB.A(eVar, 11, kotlinx.serialization.internal.o1.a, str9);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    str15 = str;
                    str16 = str2;
                    break;
                case 12:
                    str = str15;
                    str2 = str16;
                    str8 = (String) aVarB.A(eVar, 12, kotlinx.serialization.internal.o1.a, str8);
                    i2 |= 4096;
                    str15 = str;
                    str16 = str2;
                    break;
                case 13:
                    str = str15;
                    str2 = str16;
                    list = (List) aVarB.D(eVar, 13, (kotlinx.serialization.b) hVarArr[13].getValue(), list);
                    i2 |= 8192;
                    str15 = str;
                    str16 = str2;
                    break;
                case 14:
                    str = str15;
                    str2 = str16;
                    list2 = (List) aVarB.D(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), list2);
                    i2 |= 16384;
                    str15 = str;
                    str16 = str2;
                    break;
                case 15:
                    str7 = str15;
                    zX2 = aVarB.x(eVar, 15);
                    i2 |= 32768;
                    str15 = str7;
                    break;
                case 16:
                    str = str15;
                    str2 = str16;
                    str13 = (String) aVarB.A(eVar, 16, kotlinx.serialization.internal.o1.a, str13);
                    i = 65536;
                    i2 |= i;
                    str15 = str;
                    str16 = str2;
                    break;
                case 17:
                    str = str15;
                    str2 = str16;
                    list3 = (List) aVarB.D(eVar, 17, (kotlinx.serialization.b) hVarArr[17].getValue(), list3);
                    i = 131072;
                    i2 |= i;
                    str15 = str;
                    str16 = str2;
                    break;
                case 18:
                    str = str15;
                    str2 = str16;
                    str14 = (String) aVarB.A(eVar, 18, kotlinx.serialization.internal.o1.a, str14);
                    i = 262144;
                    i2 |= i;
                    str15 = str;
                    str16 = str2;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        String str19 = str8;
        aVarB.c(eVar);
        return new p(i2, strM, strM2, strM3, str18, str15, str16, str17, str12, str11, str10, zX, str9, str19, list, list2, zX2, str13, list3, str14);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x016e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0182  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.n.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
