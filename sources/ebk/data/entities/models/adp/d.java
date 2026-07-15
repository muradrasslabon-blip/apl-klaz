package ebk.data.entities.models.adp;

import androidx.transition.l0;
import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlinx.serialization.internal.a0;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.p0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("ebk.data.entities.models.adp.PlatinumAdDetails", dVar, 19);
        b1Var.k("kaAdId", true);
        b1Var.k("title", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("kaAdvertiserId", true);
        b1Var.k("offerPriceInCents", true);
        b1Var.k("imageURLs", true);
        b1Var.k("condition", true);
        b1Var.k("kaCategoryIdsMappedExtended", true);
        b1Var.k("targetingCategories", true);
        b1Var.k("cpc", true);
        b1Var.k("originalPriceInCents", true);
        b1Var.k("unitPricingMeasure", true);
        b1Var.k("unitPricingBaseMeasure", true);
        b1Var.k("shipping", true);
        b1Var.k("shippingCostInCents", true);
        b1Var.k("energyEfficiency", true);
        b1Var.k("installmentPayment", true);
        b1Var.k("voucherCode", true);
        b1Var.k("pricePerUnit", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = f.t;
        o1 o1Var = o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD4 = io.ktor.utils.io.charsets.b.d(o1Var);
        p0 p0Var = p0.a;
        return new kotlinx.serialization.b[]{bVarD, bVarD2, bVarD3, bVarD4, io.ktor.utils.io.charsets.b.d(p0Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[5].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[7].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[8].getValue()), io.ktor.utils.io.charsets.b.d(a0.a), io.ktor.utils.io.charsets.b.d(p0Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(p0Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        List list;
        String str;
        int i;
        String str2;
        String str3;
        List list2;
        String str4;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = f.t;
        String str5 = null;
        Long l = null;
        Float f = null;
        List list3 = null;
        String str6 = null;
        List list4 = null;
        int i2 = 0;
        String str7 = null;
        Long l2 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        boolean z = true;
        String str13 = null;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        Long l3 = null;
        List list5 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str2 = str5;
                    str3 = str13;
                    z = false;
                    l = l;
                    str12 = str12;
                    str13 = str3;
                    str5 = str2;
                    break;
                case 0:
                    str2 = str5;
                    str3 = (String) aVarB.A(eVar, 0, o1.a, str13);
                    i2 |= 1;
                    l = l;
                    str12 = str12;
                    list4 = list4;
                    str13 = str3;
                    str5 = str2;
                    break;
                case 1:
                    str2 = str5;
                    list2 = list4;
                    str4 = str12;
                    str14 = (String) aVarB.A(eVar, 1, o1.a, str14);
                    i2 |= 2;
                    str15 = str15;
                    str12 = str4;
                    list4 = list2;
                    str5 = str2;
                    break;
                case 2:
                    str2 = str5;
                    list2 = list4;
                    str4 = str12;
                    str15 = (String) aVarB.A(eVar, 2, o1.a, str15);
                    i2 |= 4;
                    str12 = str4;
                    list4 = list2;
                    str5 = str2;
                    break;
                case 3:
                    str2 = str5;
                    list2 = list4;
                    str4 = str12;
                    str16 = (String) aVarB.A(eVar, 3, o1.a, str16);
                    i2 |= 8;
                    str12 = str4;
                    list4 = list2;
                    str5 = str2;
                    break;
                case 4:
                    str2 = str5;
                    list2 = list4;
                    str4 = str12;
                    l3 = (Long) aVarB.A(eVar, 4, p0.a, l3);
                    i2 |= 16;
                    str12 = str4;
                    list4 = list2;
                    str5 = str2;
                    break;
                case 5:
                    str2 = str5;
                    list2 = list4;
                    str4 = str12;
                    list5 = (List) aVarB.A(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list5);
                    i2 |= 32;
                    str12 = str4;
                    list4 = list2;
                    str5 = str2;
                    break;
                case 6:
                    str2 = str5;
                    list2 = list4;
                    str12 = (String) aVarB.A(eVar, 6, o1.a, str12);
                    i2 |= 64;
                    list4 = list2;
                    str5 = str2;
                    break;
                case 7:
                    str2 = str5;
                    list4 = (List) aVarB.A(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list4);
                    i2 |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    str12 = str12;
                    str5 = str2;
                    break;
                case 8:
                    list = list4;
                    str = str12;
                    list3 = (List) aVarB.A(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list3);
                    i2 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    str12 = str;
                    list4 = list;
                    break;
                case 9:
                    list = list4;
                    str = str12;
                    f = (Float) aVarB.A(eVar, 9, a0.a, f);
                    i2 |= 512;
                    str12 = str;
                    list4 = list;
                    break;
                case 10:
                    list = list4;
                    str = str12;
                    l = (Long) aVarB.A(eVar, 10, p0.a, l);
                    i2 |= UserVerificationMethods.USER_VERIFY_ALL;
                    str12 = str;
                    list4 = list;
                    break;
                case 11:
                    list = list4;
                    str = str12;
                    str5 = (String) aVarB.A(eVar, 11, o1.a, str5);
                    i2 |= APSEvent.EXCEPTION_LOG_SIZE;
                    str12 = str;
                    list4 = list;
                    break;
                case 12:
                    list = list4;
                    str = str12;
                    str6 = (String) aVarB.A(eVar, 12, o1.a, str6);
                    i2 |= 4096;
                    str12 = str;
                    list4 = list;
                    break;
                case 13:
                    list = list4;
                    str = str12;
                    str7 = (String) aVarB.A(eVar, 13, o1.a, str7);
                    i2 |= 8192;
                    str12 = str;
                    list4 = list;
                    break;
                case 14:
                    list = list4;
                    str = str12;
                    l2 = (Long) aVarB.A(eVar, 14, p0.a, l2);
                    i2 |= 16384;
                    str12 = str;
                    list4 = list;
                    break;
                case 15:
                    list = list4;
                    str = str12;
                    str8 = (String) aVarB.A(eVar, 15, o1.a, str8);
                    i = 32768;
                    i2 |= i;
                    str12 = str;
                    list4 = list;
                    break;
                case 16:
                    list = list4;
                    str = str12;
                    str9 = (String) aVarB.A(eVar, 16, o1.a, str9);
                    i = 65536;
                    i2 |= i;
                    str12 = str;
                    list4 = list;
                    break;
                case 17:
                    list = list4;
                    str = str12;
                    str10 = (String) aVarB.A(eVar, 17, o1.a, str10);
                    i = 131072;
                    i2 |= i;
                    str12 = str;
                    list4 = list;
                    break;
                case 18:
                    str = str12;
                    list = list4;
                    str11 = (String) aVarB.A(eVar, 18, o1.a, str11);
                    i = 262144;
                    i2 |= i;
                    str12 = str;
                    list4 = list;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        String str17 = str5;
        String str18 = str12;
        String str19 = str13;
        String str20 = str14;
        String str21 = str15;
        aVarB.c(eVar);
        return new f(i2, str19, str20, str21, str16, l3, list5, str18, list4, list3, f, l, str17, str6, str7, l2, str8, str9, str10, str11);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        String str;
        String str2;
        f fVar = (f) obj;
        fVar.getClass();
        String str3 = fVar.s;
        String str4 = fVar.r;
        String str5 = fVar.q;
        String str6 = fVar.p;
        Long l = fVar.o;
        String str7 = fVar.n;
        String str8 = fVar.m;
        String str9 = fVar.l;
        Long l2 = fVar.k;
        Float f = fVar.j;
        List list = fVar.i;
        List list2 = fVar.h;
        String str10 = fVar.g;
        List list3 = fVar.f;
        Long l3 = fVar.e;
        String str11 = fVar.d;
        String str12 = fVar.c;
        String str13 = fVar.b;
        String str14 = fVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = f.t;
        if (!bVarB.q(eVar) && str14 == null) {
            str = str7;
            str2 = str8;
        } else {
            str = str7;
            str2 = str8;
            bVarB.k(eVar, 0, o1.a, str14);
        }
        if (bVarB.q(eVar) || str13 != null) {
            bVarB.k(eVar, 1, o1.a, str13);
        }
        if (bVarB.q(eVar) || str12 != null) {
            bVarB.k(eVar, 2, o1.a, str12);
        }
        if (bVarB.q(eVar) || str11 != null) {
            bVarB.k(eVar, 3, o1.a, str11);
        }
        if (bVarB.q(eVar) || l3 != null) {
            bVarB.k(eVar, 4, p0.a, l3);
        }
        if (bVarB.q(eVar) || list3 != null) {
            bVarB.k(eVar, 5, (kotlinx.serialization.b) hVarArr[5].getValue(), list3);
        }
        if (bVarB.q(eVar) || str10 != null) {
            bVarB.k(eVar, 6, o1.a, str10);
        }
        if (bVarB.q(eVar) || list2 != null) {
            bVarB.k(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list2);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
        }
        if (bVarB.q(eVar) || f != null) {
            bVarB.k(eVar, 9, a0.a, f);
        }
        if (bVarB.q(eVar) || l2 != null) {
            bVarB.k(eVar, 10, p0.a, l2);
        }
        if (bVarB.q(eVar) || str9 != null) {
            bVarB.k(eVar, 11, o1.a, str9);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 12, o1.a, str2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 13, o1.a, str);
        }
        if (bVarB.q(eVar) || l != null) {
            bVarB.k(eVar, 14, p0.a, l);
        }
        if (bVarB.q(eVar) || str6 != null) {
            bVarB.k(eVar, 15, o1.a, str6);
        }
        if (bVarB.q(eVar) || str5 != null) {
            bVarB.k(eVar, 16, o1.a, str5);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 17, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 18, o1.a, str3);
        }
        bVarB.c(eVar);
    }
}
