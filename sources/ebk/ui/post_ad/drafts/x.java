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
public final /* synthetic */ class x implements kotlinx.serialization.internal.b0 {
    public static final x a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        x xVar = new x();
        a = xVar;
        b1 b1Var = new b1("ebk.ui.post_ad.drafts.GetDraftDto", xVar, 13);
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
        b1Var.k("creationPlatform", false);
        b1Var.k("expiryDate", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = z.n;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[1].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(kotlinx.serialization.internal.j0.a), hVarArr[4].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), hVarArr[6].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[8].getValue()), kotlinx.serialization.internal.g.a, hVarArr[10].getValue(), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(ebk.data.entities.serializers.d.a)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        boolean z;
        String str;
        Date date;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = z.n;
        Date date2 = null;
        String str2 = null;
        List list = null;
        p pVar = null;
        boolean z2 = true;
        String str3 = null;
        int i = 0;
        String str4 = null;
        i iVar = null;
        String str5 = null;
        Integer num = null;
        Map map = null;
        String str6 = null;
        List list2 = null;
        int i2 = 1;
        boolean zX = false;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    date = date2;
                    z2 = false;
                    date2 = date;
                    i2 = 1;
                    break;
                case 0:
                    date = date2;
                    str4 = (String) aVarB.A(eVar, 0, o1.a, str4);
                    i |= 1;
                    z2 = z2;
                    date2 = date;
                    i2 = 1;
                    break;
                case 1:
                    z = z2;
                    str = str4;
                    iVar = (i) aVarB.A(eVar, i2, (kotlinx.serialization.b) hVarArr[i2].getValue(), iVar);
                    i |= 2;
                    z2 = z;
                    str4 = str;
                    break;
                case 2:
                    z = z2;
                    str = str4;
                    str5 = (String) aVarB.A(eVar, 2, o1.a, str5);
                    i |= 4;
                    z2 = z;
                    str4 = str;
                    break;
                case 3:
                    z = z2;
                    str = str4;
                    num = (Integer) aVarB.A(eVar, 3, kotlinx.serialization.internal.j0.a, num);
                    i |= 8;
                    z2 = z;
                    str4 = str;
                    break;
                case 4:
                    z = z2;
                    str = str4;
                    map = (Map) aVarB.D(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map);
                    i |= 16;
                    z2 = z;
                    str4 = str;
                    break;
                case 5:
                    z = z2;
                    str = str4;
                    str6 = (String) aVarB.A(eVar, 5, o1.a, str6);
                    i |= 32;
                    z2 = z;
                    str4 = str;
                    break;
                case 6:
                    z = z2;
                    str = str4;
                    list2 = (List) aVarB.D(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list2);
                    i |= 64;
                    z2 = z;
                    str4 = str;
                    break;
                case 7:
                    z = z2;
                    str = str4;
                    str3 = (String) aVarB.A(eVar, 7, o1.a, str3);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    z2 = z;
                    str4 = str;
                    break;
                case 8:
                    z = z2;
                    str = str4;
                    pVar = (p) aVarB.A(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), pVar);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    z2 = z;
                    str4 = str;
                    break;
                case 9:
                    zX = aVarB.x(eVar, 9);
                    i |= 512;
                    z2 = z2;
                    break;
                case 10:
                    z = z2;
                    str = str4;
                    list = (List) aVarB.D(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    z2 = z;
                    str4 = str;
                    break;
                case 11:
                    z = z2;
                    str = str4;
                    str2 = (String) aVarB.A(eVar, 11, o1.a, str2);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    z2 = z;
                    str4 = str;
                    break;
                case 12:
                    z = z2;
                    str = str4;
                    date2 = (Date) aVarB.A(eVar, 12, ebk.data.entities.serializers.d.a, date2);
                    i |= 4096;
                    z2 = z;
                    str4 = str;
                    break;
                default:
                    androidx.transition.l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        return new z(i, str4, iVar, str5, num, map, str6, list2, str3, pVar, zX, list, str2, date2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        kotlin.h[] hVarArr;
        z zVar = (z) obj;
        zVar.getClass();
        List list = zVar.k;
        boolean z = zVar.j;
        p pVar = zVar.i;
        String str = zVar.h;
        List list2 = zVar.g;
        String str2 = zVar.f;
        Map map = zVar.e;
        Integer num = zVar.d;
        String str3 = zVar.c;
        i iVar = zVar.b;
        String str4 = zVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr2 = z.n;
        if (!bVarB.q(eVar) && str4 == null) {
            hVarArr = hVarArr2;
        } else {
            hVarArr = hVarArr2;
            bVarB.k(eVar, 0, o1.a, str4);
        }
        if (bVarB.q(eVar) || iVar != null) {
            bVarB.k(eVar, 1, (kotlinx.serialization.b) hVarArr[1].getValue(), iVar);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 2, o1.a, str3);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 3, kotlinx.serialization.internal.j0.a, num);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(map, kotlin.collections.h0.a)) {
            bVarB.g(eVar, 4, (kotlinx.serialization.b) hVarArr[4].getValue(), map);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 5, o1.a, str2);
        }
        boolean zQ = bVarB.q(eVar);
        kotlin.collections.g0 g0Var = kotlin.collections.g0.a;
        if (zQ || !kotlin.jvm.internal.n.d(list2, g0Var)) {
            bVarB.g(eVar, 6, (kotlinx.serialization.b) hVarArr[6].getValue(), list2);
        }
        if (bVarB.q(eVar) || str != null) {
            bVarB.k(eVar, 7, o1.a, str);
        }
        if (bVarB.q(eVar) || pVar != null) {
            bVarB.k(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), pVar);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 9, z);
        }
        if (bVarB.q(eVar) || !kotlin.jvm.internal.n.d(list, g0Var)) {
            bVarB.g(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
        }
        o1 o1Var = o1.a;
        String str5 = zVar.l;
        Date date = zVar.m;
        bVarB.k(eVar, 11, o1Var, str5);
        if (bVarB.q(eVar) || date != null) {
            bVarB.k(eVar, 12, ebk.data.entities.serializers.d.a, date);
        }
        bVarB.c(eVar);
    }
}
