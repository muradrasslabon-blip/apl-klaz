package ebk.data.entities.models;

import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements kotlinx.serialization.internal.b0 {
    public static final l a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        l lVar = new l();
        a = lVar;
        kotlinx.serialization.internal.b1 b1Var = new kotlinx.serialization.internal.b1("ebk.data.entities.models.AttributeMetadata", lVar, 20);
        b1Var.k(AppMeasurementSdk.ConditionalUserProperty.NAME, false);
        b1Var.k("isRequired", true);
        b1Var.k("type", true);
        b1Var.k("localizedLabel", true);
        b1Var.k("localizedValues", true);
        b1Var.k("values", true);
        b1Var.k("unit", true);
        b1Var.k("minValue", true);
        b1Var.k("maxValue", true);
        b1Var.k("dateType", true);
        b1Var.k("precision", true);
        b1Var.k("increment", true);
        b1Var.k("isFakeSubCategory", true);
        b1Var.k("isMultiSelectable", true);
        b1Var.k("dependentAttributeMetadata", true);
        b1Var.k("dependentAttribute", true);
        b1Var.k("descriptions", true);
        b1Var.k("moreInfoLinks", true);
        b1Var.k("renderType", true);
        b1Var.k("hintParagraphs", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = AttributeMetadata.u;
        kotlinx.serialization.internal.o1 o1Var = kotlinx.serialization.internal.o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{bVarD, gVar, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[4].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[5].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[14].getValue()), io.ktor.utils.io.charsets.b.d(t0.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[16].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[17].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[19].getValue())};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int i;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = AttributeMetadata.u;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        Boolean bool = null;
        String str11 = null;
        int i2 = 0;
        Map map = null;
        Boolean bool2 = null;
        DependentAttribute dependentAttribute = null;
        List list = null;
        List list2 = null;
        String str12 = null;
        List list3 = null;
        boolean z = true;
        boolean zX = false;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        List list4 = null;
        List list5 = null;
        String str16 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str = str7;
                    str2 = str10;
                    str3 = str13;
                    z = false;
                    str7 = str;
                    str13 = str3;
                    str10 = str2;
                    break;
                case 0:
                    str = str7;
                    str2 = str10;
                    str3 = (String) aVarB.A(eVar, 0, kotlinx.serialization.internal.o1.a, str13);
                    i2 |= 1;
                    str14 = str14;
                    str11 = str11;
                    str7 = str;
                    str13 = str3;
                    str10 = str2;
                    break;
                case 1:
                    str4 = str7;
                    str2 = str10;
                    zX = aVarB.x(eVar, 1);
                    i2 |= 2;
                    str7 = str4;
                    str10 = str2;
                    break;
                case 2:
                    str4 = str7;
                    str2 = str10;
                    str5 = str11;
                    str14 = (String) aVarB.A(eVar, 2, kotlinx.serialization.internal.o1.a, str14);
                    i2 |= 4;
                    str11 = str5;
                    str7 = str4;
                    str10 = str2;
                    break;
                case 3:
                    str4 = str7;
                    str2 = str10;
                    str5 = str11;
                    str15 = (String) aVarB.A(eVar, 3, kotlinx.serialization.internal.o1.a, str15);
                    i2 |= 8;
                    str11 = str5;
                    str7 = str4;
                    str10 = str2;
                    break;
                case 4:
                    str4 = str7;
                    str2 = str10;
                    str5 = str11;
                    list4 = (List) aVarB.A(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), list4);
                    i2 |= 16;
                    str11 = str5;
                    str7 = str4;
                    str10 = str2;
                    break;
                case 5:
                    str4 = str7;
                    str2 = str10;
                    str5 = str11;
                    list5 = (List) aVarB.A(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list5);
                    i2 |= 32;
                    str11 = str5;
                    str7 = str4;
                    str10 = str2;
                    break;
                case 6:
                    str4 = str7;
                    str2 = str10;
                    str5 = str11;
                    str16 = (String) aVarB.A(eVar, 6, kotlinx.serialization.internal.o1.a, str16);
                    i2 |= 64;
                    str11 = str5;
                    str7 = str4;
                    str10 = str2;
                    break;
                case 7:
                    str4 = str7;
                    str2 = str10;
                    str11 = (String) aVarB.A(eVar, 7, kotlinx.serialization.internal.o1.a, str11);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    str7 = str4;
                    str10 = str2;
                    break;
                case 8:
                    str10 = (String) aVarB.A(eVar, 8, kotlinx.serialization.internal.o1.a, str10);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    str11 = str11;
                    str7 = str7;
                    break;
                case 9:
                    str2 = str10;
                    str6 = str11;
                    str9 = (String) aVarB.A(eVar, 9, kotlinx.serialization.internal.o1.a, str9);
                    i2 |= 512;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 10:
                    str2 = str10;
                    str6 = str11;
                    str8 = (String) aVarB.A(eVar, 10, kotlinx.serialization.internal.o1.a, str8);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 11:
                    str2 = str10;
                    str6 = str11;
                    str7 = (String) aVarB.A(eVar, 11, kotlinx.serialization.internal.o1.a, str7);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 12:
                    str2 = str10;
                    str6 = str11;
                    bool = (Boolean) aVarB.A(eVar, 12, kotlinx.serialization.internal.g.a, bool);
                    i2 |= 4096;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 13:
                    str2 = str10;
                    str6 = str11;
                    bool2 = (Boolean) aVarB.A(eVar, 13, kotlinx.serialization.internal.g.a, bool2);
                    i2 |= 8192;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 14:
                    str2 = str10;
                    str6 = str11;
                    map = (Map) aVarB.A(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), map);
                    i2 |= 16384;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 15:
                    str2 = str10;
                    str6 = str11;
                    dependentAttribute = (DependentAttribute) aVarB.A(eVar, 15, t0.a, dependentAttribute);
                    i = 32768;
                    i2 |= i;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 16:
                    str2 = str10;
                    str6 = str11;
                    list = (List) aVarB.A(eVar, 16, (kotlinx.serialization.b) hVarArr[16].getValue(), list);
                    i = 65536;
                    i2 |= i;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 17:
                    str2 = str10;
                    str6 = str11;
                    list2 = (List) aVarB.A(eVar, 17, (kotlinx.serialization.b) hVarArr[17].getValue(), list2);
                    i = 131072;
                    i2 |= i;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 18:
                    str2 = str10;
                    str6 = str11;
                    str12 = (String) aVarB.A(eVar, 18, kotlinx.serialization.internal.o1.a, str12);
                    i = 262144;
                    i2 |= i;
                    str11 = str6;
                    str10 = str2;
                    break;
                case 19:
                    str6 = str11;
                    str2 = str10;
                    list3 = (List) aVarB.A(eVar, 19, (kotlinx.serialization.b) hVarArr[19].getValue(), list3);
                    i = 524288;
                    i2 |= i;
                    str11 = str6;
                    str10 = str2;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        String str17 = str10;
        String str18 = str11;
        String str19 = str13;
        String str20 = str14;
        aVarB.c(eVar);
        List list6 = list3;
        String str21 = str16;
        List list7 = list;
        return new AttributeMetadata(i2, str19, zX, str20, str15, list4, list5, str21, str18, str17, str9, str8, str7, bool, bool2, map, dependentAttribute, list7, list2, str12, list6);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a5  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.l.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
