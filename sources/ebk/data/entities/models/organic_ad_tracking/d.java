package ebk.data.entities.models.organic_ad_tracking;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.amazon.device.ads.DtbConstants;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.h;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("ebk.data.entities.models.organic_ad_tracking.OrganicAdTrackingData", dVar, 18);
        b1Var.k("eventName", false);
        b1Var.k("adId", false);
        b1Var.k("createdAt", true);
        b1Var.k("luckyNumber", true);
        b1Var.k("gaClientId", true);
        b1Var.k("platform", true);
        b1Var.k("pageType", true);
        b1Var.k("libertyGroup", true);
        b1Var.k("labsTestGroups", true);
        b1Var.k("pageStyle", true);
        b1Var.k("kaCategoryIdL1", true);
        b1Var.k("kaCategoryIdL2", true);
        b1Var.k("searchQuery", true);
        b1Var.k("adPosition", true);
        b1Var.k("numberOfOrganicAds", true);
        b1Var.k("srpPageNumber", true);
        b1Var.k("adTitle", true);
        b1Var.k("adPrice", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = f.s;
        o1 o1Var = o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD4 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD5 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD6 = io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[8].getValue());
        kotlinx.serialization.b bVarD7 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD8 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD9 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD10 = io.ktor.utils.io.charsets.b.d(o1Var);
        j0 j0Var = j0.a;
        return new kotlinx.serialization.b[]{o1Var, o1Var, bVarD, bVarD2, bVarD3, o1Var, bVarD4, bVarD5, bVarD6, bVarD7, bVarD8, bVarD9, bVarD10, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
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
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = f.s;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        List list = null;
        String str10 = null;
        String str11 = null;
        int i2 = 0;
        Integer num = null;
        Integer num2 = null;
        String str12 = null;
        String str13 = null;
        String str14 = null;
        Integer num3 = null;
        String str15 = null;
        boolean z = true;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String str16 = null;
        String str17 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str3 = str7;
                    str4 = str15;
                    z = false;
                    str15 = str4;
                    str7 = str3;
                    break;
                case 0:
                    str3 = str7;
                    str5 = str14;
                    str4 = str15;
                    strM = aVarB.m(eVar, 0);
                    i2 |= 1;
                    str14 = str5;
                    str15 = str4;
                    str7 = str3;
                    break;
                case 1:
                    str3 = str7;
                    str6 = str14;
                    strM2 = aVarB.m(eVar, 1);
                    i2 |= 2;
                    str14 = str6;
                    str7 = str3;
                    break;
                case 2:
                    str3 = str7;
                    str5 = str14;
                    str4 = str15;
                    str16 = (String) aVarB.A(eVar, 2, o1.a, str16);
                    i2 |= 4;
                    str14 = str5;
                    str15 = str4;
                    str7 = str3;
                    break;
                case 3:
                    str3 = str7;
                    str4 = str15;
                    str5 = str14;
                    str17 = (String) aVarB.A(eVar, 3, o1.a, str17);
                    i2 |= 8;
                    str14 = str5;
                    str15 = str4;
                    str7 = str3;
                    break;
                case 4:
                    str3 = str7;
                    str4 = str15;
                    str14 = (String) aVarB.A(eVar, 4, o1.a, str14);
                    i2 |= 16;
                    str15 = str4;
                    str7 = str3;
                    break;
                case 5:
                    str3 = str7;
                    str6 = str14;
                    strM3 = aVarB.m(eVar, 5);
                    i2 |= 32;
                    str14 = str6;
                    str7 = str3;
                    break;
                case 6:
                    str6 = str14;
                    str3 = str7;
                    str15 = (String) aVarB.A(eVar, 6, o1.a, str15);
                    i2 |= 64;
                    str14 = str6;
                    str7 = str3;
                    break;
                case 7:
                    str = str14;
                    str2 = str15;
                    str11 = (String) aVarB.A(eVar, 7, o1.a, str11);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    str14 = str;
                    str15 = str2;
                    break;
                case 8:
                    str = str14;
                    str2 = str15;
                    list = (List) aVarB.A(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    str14 = str;
                    str15 = str2;
                    break;
                case 9:
                    str = str14;
                    str2 = str15;
                    str9 = (String) aVarB.A(eVar, 9, o1.a, str9);
                    i2 |= 512;
                    str14 = str;
                    str15 = str2;
                    break;
                case 10:
                    str = str14;
                    str2 = str15;
                    str8 = (String) aVarB.A(eVar, 10, o1.a, str8);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    str14 = str;
                    str15 = str2;
                    break;
                case 11:
                    str = str14;
                    str2 = str15;
                    str7 = (String) aVarB.A(eVar, 11, o1.a, str7);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    str14 = str;
                    str15 = str2;
                    break;
                case 12:
                    str = str14;
                    str2 = str15;
                    str10 = (String) aVarB.A(eVar, 12, o1.a, str10);
                    i2 |= 4096;
                    str14 = str;
                    str15 = str2;
                    break;
                case 13:
                    str = str14;
                    str2 = str15;
                    num = (Integer) aVarB.A(eVar, 13, j0.a, num);
                    i2 |= 8192;
                    str14 = str;
                    str15 = str2;
                    break;
                case 14:
                    str = str14;
                    str2 = str15;
                    num2 = (Integer) aVarB.A(eVar, 14, j0.a, num2);
                    i2 |= 16384;
                    str14 = str;
                    str15 = str2;
                    break;
                case 15:
                    str = str14;
                    str2 = str15;
                    num3 = (Integer) aVarB.A(eVar, 15, j0.a, num3);
                    i = 32768;
                    i2 |= i;
                    str14 = str;
                    str15 = str2;
                    break;
                case 16:
                    str = str14;
                    str2 = str15;
                    str12 = (String) aVarB.A(eVar, 16, o1.a, str12);
                    i = 65536;
                    i2 |= i;
                    str14 = str;
                    str15 = str2;
                    break;
                case 17:
                    str = str14;
                    str2 = str15;
                    str13 = (String) aVarB.A(eVar, 17, o1.a, str13);
                    i = 131072;
                    i2 |= i;
                    str14 = str;
                    str15 = str2;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        String str18 = str7;
        String str19 = str16;
        aVarB.c(eVar);
        return new f(i2, strM, strM2, str19, str17, str14, strM3, str15, str11, list, str9, str8, str18, str10, num, num2, num3, str12, str13);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        String str = fVar.r;
        String str2 = fVar.q;
        Integer num = fVar.p;
        Integer num2 = fVar.o;
        Integer num3 = fVar.n;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        h[] hVarArr = f.s;
        String str3 = fVar.a;
        String str4 = fVar.m;
        String str5 = fVar.l;
        String str6 = fVar.k;
        String str7 = fVar.j;
        List list = fVar.i;
        String str8 = fVar.h;
        String str9 = fVar.g;
        String str10 = fVar.f;
        String str11 = fVar.e;
        String str12 = fVar.d;
        String str13 = fVar.c;
        bVarB.B(eVar, 0, str3);
        bVarB.B(eVar, 1, fVar.b);
        if (bVarB.q(eVar) || str13 != null) {
            bVarB.k(eVar, 2, o1.a, str13);
        }
        if (bVarB.q(eVar) || str12 != null) {
            bVarB.k(eVar, 3, o1.a, str12);
        }
        if (bVarB.q(eVar) || str11 != null) {
            bVarB.k(eVar, 4, o1.a, str11);
        }
        if (bVarB.q(eVar) || !n.d(str10, DtbConstants.NATIVE_OS_NAME)) {
            bVarB.B(eVar, 5, str10);
        }
        if (bVarB.q(eVar) || str9 != null) {
            bVarB.k(eVar, 6, o1.a, str9);
        }
        if (bVarB.q(eVar) || str8 != null) {
            bVarB.k(eVar, 7, o1.a, str8);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
        }
        if (bVarB.q(eVar) || str7 != null) {
            bVarB.k(eVar, 9, o1.a, str7);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 10, o1.a, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 11, o1.a, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 12, o1.a, str4);
        }
        if (bVarB.q(eVar) || num3 != null) {
            bVarB.k(eVar, 13, j0.a, num3);
        }
        if (bVarB.q(eVar) || num2 != null) {
            bVarB.k(eVar, 14, j0.a, num2);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 15, j0.a, num);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 16, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 17, o1.a, str);
        }
        bVarB.c(eVar);
    }
}
