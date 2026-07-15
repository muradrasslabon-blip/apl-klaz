package ebk.data.entities.models.search;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import ebk.data.entities.models.b3;
import java.util.Map;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.u;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements b0 {
    public static final k a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        k kVar = new k();
        a = kVar;
        b1 b1Var = new b1("ebk.data.entities.models.search.SearchModel", kVar, 19);
        b1Var.k("keyword", true);
        b1Var.k("categoryId", true);
        b1Var.k("categoryName", true);
        b1Var.k("minPrice", true);
        b1Var.k("maxPrice", true);
        b1Var.k("latitude", true);
        b1Var.k("longitude", true);
        b1Var.k("locationId", true);
        b1Var.k("locationName", true);
        b1Var.k("distance", true);
        b1Var.k("adType", true);
        b1Var.k("posterType", true);
        b1Var.k("sortType", true);
        b1Var.k("topAds", true);
        b1Var.k("attributes", true);
        b1Var.k("buyNowOnly", true);
        b1Var.k("shippingCarrier", true);
        b1Var.k("shippable", true);
        b1Var.k("globalShippingType", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = SearchModel.t;
        o1 o1Var = o1.a;
        u uVar = u.a;
        j0 j0Var = j0.a;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, o1Var, uVar, uVar, uVar, uVar, j0Var, o1Var, j0Var, hVarArr[10].getValue(), hVarArr[11].getValue(), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[12].getValue()), gVar, hVarArr[14].getValue(), gVar, hVarArr[16].getValue(), io.ktor.utils.io.charsets.b.d(gVar), hVarArr[18].getValue()};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String str;
        String str2;
        int i;
        String str3;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = SearchModel.t;
        double dC = 0.0d;
        double dC2 = 0.0d;
        double dC3 = 0.0d;
        double dC4 = 0.0d;
        Boolean bool = null;
        t tVar = null;
        Map map = null;
        b3 b3Var = null;
        GlobalShippingType globalShippingType = null;
        SearchAdType searchAdType = null;
        n nVar = null;
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        int iK = 0;
        String strM4 = null;
        int iK2 = 0;
        boolean z = true;
        boolean zX = false;
        boolean zX2 = false;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str = strM2;
                    z = false;
                    strM2 = str;
                    break;
                case 0:
                    str = strM2;
                    i2 |= 1;
                    strM = aVarB.m(eVar, 0);
                    strM2 = str;
                    break;
                case 1:
                    str3 = strM;
                    strM2 = aVarB.m(eVar, 1);
                    i2 |= 2;
                    strM = str3;
                    break;
                case 2:
                    str3 = strM;
                    strM3 = aVarB.m(eVar, 2);
                    i2 |= 4;
                    strM = str3;
                    break;
                case 3:
                    str3 = strM;
                    dC = aVarB.C(eVar, 3);
                    i2 |= 8;
                    strM = str3;
                    break;
                case 4:
                    str3 = strM;
                    dC2 = aVarB.C(eVar, 4);
                    i2 |= 16;
                    strM = str3;
                    break;
                case 5:
                    str3 = strM;
                    dC3 = aVarB.C(eVar, 5);
                    i2 |= 32;
                    strM = str3;
                    break;
                case 6:
                    str3 = strM;
                    dC4 = aVarB.C(eVar, 6);
                    i2 |= 64;
                    strM = str3;
                    break;
                case 7:
                    str3 = strM;
                    iK = aVarB.k(eVar, 7);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    strM = str3;
                    break;
                case 8:
                    str3 = strM;
                    strM4 = aVarB.m(eVar, 8);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    strM = str3;
                    break;
                case 9:
                    str3 = strM;
                    iK2 = aVarB.k(eVar, 9);
                    i2 |= 512;
                    strM = str3;
                    break;
                case 10:
                    str2 = strM;
                    str = strM2;
                    searchAdType = (SearchAdType) aVarB.D(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), searchAdType);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    strM = str2;
                    strM2 = str;
                    break;
                case 11:
                    str2 = strM;
                    str = strM2;
                    nVar = (n) aVarB.D(eVar, 11, (kotlinx.serialization.b) hVarArr[11].getValue(), nVar);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    strM = str2;
                    strM2 = str;
                    break;
                case 12:
                    str2 = strM;
                    str = strM2;
                    b3Var = (b3) aVarB.A(eVar, 12, (kotlinx.serialization.b) hVarArr[12].getValue(), b3Var);
                    i2 |= 4096;
                    strM = str2;
                    strM2 = str;
                    break;
                case 13:
                    str3 = strM;
                    zX = aVarB.x(eVar, 13);
                    i2 |= 8192;
                    strM = str3;
                    break;
                case 14:
                    str2 = strM;
                    str = strM2;
                    map = (Map) aVarB.D(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), map);
                    i2 |= 16384;
                    strM = str2;
                    strM2 = str;
                    break;
                case 15:
                    str3 = strM;
                    zX2 = aVarB.x(eVar, 15);
                    i2 |= 32768;
                    strM = str3;
                    break;
                case 16:
                    str2 = strM;
                    str = strM2;
                    tVar = (t) aVarB.D(eVar, 16, (kotlinx.serialization.b) hVarArr[16].getValue(), tVar);
                    i = 65536;
                    i2 |= i;
                    strM = str2;
                    strM2 = str;
                    break;
                case 17:
                    str2 = strM;
                    str = strM2;
                    bool = (Boolean) aVarB.A(eVar, 17, kotlinx.serialization.internal.g.a, bool);
                    i = 131072;
                    i2 |= i;
                    strM = str2;
                    strM2 = str;
                    break;
                case 18:
                    str2 = strM;
                    str = strM2;
                    globalShippingType = (GlobalShippingType) aVarB.D(eVar, 18, (kotlinx.serialization.b) hVarArr[18].getValue(), globalShippingType);
                    i = 262144;
                    i2 |= i;
                    strM = str2;
                    strM2 = str;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new SearchModel(i2, strM, strM2, strM3, dC, dC2, dC3, dC4, iK, strM4, iK2, searchAdType, nVar, b3Var, zX, map, zX2, tVar, bool, globalShippingType);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0188 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019a  */
    @Override // kotlinx.serialization.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void serialize(kotlinx.serialization.encoding.d r27, java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ebk.data.entities.models.search.k.serialize(kotlinx.serialization.encoding.d, java.lang.Object):void");
    }
}
