package ebk.ui.post_ad.drafts;

import com.adjust.sdk.plugin.AdjustSociomantic;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j0 implements kotlinx.serialization.internal.b0 {
    public static final j0 a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        j0 j0Var = new j0();
        a = j0Var;
        b1 b1Var = new b1("ebk.ui.post_ad.drafts.SaveDraftDto", j0Var, 13);
        b1Var.k("id", true);
        b1Var.k("adType", true);
        b1Var.k("title", true);
        b1Var.k("categoryId", true);
        b1Var.k("attributeMap", true);
        b1Var.k(AdjustSociomantic.SCMDescription, true);
        b1Var.k("shippingOptions", true);
        b1Var.k("priceAmount", true);
        b1Var.k("priceType", true);
        b1Var.k("buyNow", true);
        b1Var.k("adImages", true);
        b1Var.k("creationPlatform", true);
        b1Var.k("expiryDate", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = l0.n;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.j0.a), hVarArr[4].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[6].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[8].getValue()), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.g.a), hVarArr[10].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(ebk.data.entities.serializers.d.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        String str;
        i iVar;
        String str2;
        List list;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = l0.n;
        String str3 = null;
        List list2 = null;
        Boolean bool = null;
        p pVar = null;
        Date date = null;
        String str4 = null;
        int i = 0;
        String str5 = null;
        i iVar2 = null;
        String str6 = null;
        Integer num = null;
        Map map = null;
        String str7 = null;
        List list3 = null;
        int i2 = 1;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str2 = str3;
                    list = list2;
                    z = false;
                    list2 = list;
                    str3 = str2;
                    i2 = 1;
                    break;
                case 0:
                    str2 = str3;
                    list = list2;
                    str5 = (String) aVarB.A(eVar, 0, o1.a, str5);
                    i |= 1;
                    list2 = list;
                    str3 = str2;
                    i2 = 1;
                    break;
                case 1:
                    iVar2 = (i) aVarB.A(eVar, i2, (kotlinx.serialization.b) hVarArr[i2].getValue(), iVar2);
                    i |= 2;
                    str5 = str5;
                    str3 = str3;
                    break;
                case 2:
                    str = str5;
                    iVar = iVar2;
                    str6 = (String) aVarB.A(eVar, 2, o1.a, str6);
                    i |= 4;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 3:
                    str = str5;
                    iVar = iVar2;
                    num = (Integer) aVarB.A(eVar, 3, kotlinx.serialization.internal.j0.a, num);
                    i |= 8;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 4:
                    str = str5;
                    iVar = iVar2;
                    map = (Map) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map);
                    i |= 16;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 5:
                    str = str5;
                    iVar = iVar2;
                    str7 = (String) aVarB.A(eVar, 5, o1.a, str7);
                    i |= 32;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 6:
                    str = str5;
                    iVar = iVar2;
                    list3 = (List) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list3);
                    i |= 64;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 7:
                    str = str5;
                    iVar = iVar2;
                    str4 = (String) aVarB.A(eVar, 7, o1.a, str4);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 8:
                    str = str5;
                    iVar = iVar2;
                    pVar = (p) aVarB.A(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), pVar);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 9:
                    str = str5;
                    iVar = iVar2;
                    bool = (Boolean) aVarB.A(eVar, 9, kotlinx.serialization.internal.g.a, bool);
                    i |= 512;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 10:
                    str = str5;
                    iVar = iVar2;
                    list2 = (List) aVarB.D(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list2);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 11:
                    str = str5;
                    iVar = iVar2;
                    str3 = (String) aVarB.A(eVar, 11, o1.a, str3);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                case 12:
                    str = str5;
                    iVar = iVar2;
                    date = (Date) aVarB.A(eVar, 12, ebk.data.entities.serializers.d.a, date);
                    i |= 4096;
                    str5 = str;
                    iVar2 = iVar;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        List list4 = list2;
        aVarB.c(eVar);
        return new l0(i, str5, iVar2, str6, num, map, str7, list3, str4, pVar, bool, list4, str3, date);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Date date;
        kotlin.h[] hVarArr;
        l0 l0Var = (l0) obj;
        l0Var.getClass();
        Date date2 = l0Var.m;
        String str = l0Var.l;
        List list = l0Var.k;
        Boolean bool = l0Var.j;
        p pVar = l0Var.i;
        String str2 = l0Var.h;
        List list2 = l0Var.g;
        String str3 = l0Var.f;
        Map map = l0Var.e;
        Integer num = l0Var.d;
        String str4 = l0Var.c;
        i iVar = l0Var.b;
        String str5 = l0Var.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr2 = l0.n;
        if (!bVarB.q(eVar) && str5 == null) {
            date = date2;
            hVarArr = hVarArr2;
        } else {
            hVarArr = hVarArr2;
            date = date2;
            bVarB.k(eVar, 0, o1.a, str5);
        }
        if (bVarB.q(eVar) || iVar != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), iVar);
        }
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 2, o1.a, str4);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.j0.a, num);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, kotlin.collections.h0.a)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 5, o1.a, str3);
        }
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list2);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 7, o1.a, str2);
        }
        if (bVarB.q(eVar) || pVar != null) {
            bVarB.k(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), pVar);
        }
        if (bVarB.q(eVar) || bool != null) {
            bVarB.k(eVar, 9, kotlinx.serialization.internal.g.a, bool);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 11, o1.a, str);
        }
        if (bVarB.q(eVar) || date != null) {
            bVarB.k(eVar, 12, ebk.data.entities.serializers.d.a, date);
        }
        bVarB.c(eVar);
    }
}
