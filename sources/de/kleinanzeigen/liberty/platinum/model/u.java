package de.kleinanzeigen.liberty.platinum.model;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements kotlinx.serialization.internal.b0 {
    public static final u a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        u uVar = new u();
        a = uVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.platinum.model.SearchQuery", uVar, 12);
        b1Var.k("queryString", false);
        b1Var.k("searchQuery", true);
        b1Var.k("cqt", true);
        b1Var.k("location", true);
        b1Var.k("domCategories", true);
        b1Var.k("pageCategories", true);
        b1Var.k("priceRange", true);
        b1Var.k("numOfAds", true);
        b1Var.k("excludeKaAdIds", true);
        b1Var.k("advertiserIds", true);
        b1Var.k("excludeAdvertiserIds", true);
        b1Var.k("adTitle", true);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = w.m;
        o1 o1Var = o1.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(o1Var);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(d.a);
        a aVar = a.a;
        return new kotlinx.serialization.b[]{o1Var, bVarD, bVarD2, bVarD3, io.ktor.utils.io.charsets.b.d(aVar), io.ktor.utils.io.charsets.b.d(aVar), io.ktor.utils.io.charsets.b.d(o.a), io.ktor.utils.io.charsets.b.d(j0.a), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[8].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[9].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[10].getValue()), io.ktor.utils.io.charsets.b.d(o1Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        boolean z;
        String str;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr = w.m;
        String str2 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        boolean z2 = true;
        Integer num = null;
        int i = 0;
        String strM = null;
        String str3 = null;
        String str4 = null;
        f fVar = null;
        c cVar2 = null;
        c cVar3 = null;
        q qVar = null;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z2 = false;
                    continue;
                case 0:
                    i |= 1;
                    strM = aVarB.m(eVar, 0);
                    z2 = z2;
                    continue;
                case 1:
                    z = z2;
                    str = strM;
                    str3 = (String) aVarB.A(eVar, 1, o1.a, str3);
                    i |= 2;
                    break;
                case 2:
                    z = z2;
                    str = strM;
                    str4 = (String) aVarB.A(eVar, 2, o1.a, str4);
                    i |= 4;
                    break;
                case 3:
                    z = z2;
                    str = strM;
                    fVar = (f) aVarB.A(eVar, 3, d.a, fVar);
                    i |= 8;
                    break;
                case 4:
                    z = z2;
                    str = strM;
                    cVar2 = (c) aVarB.A(eVar, 4, a.a, cVar2);
                    i |= 16;
                    break;
                case 5:
                    z = z2;
                    str = strM;
                    cVar3 = (c) aVarB.A(eVar, 5, a.a, cVar3);
                    i |= 32;
                    break;
                case 6:
                    z = z2;
                    str = strM;
                    qVar = (q) aVarB.A(eVar, 6, o.a, qVar);
                    i |= 64;
                    break;
                case 7:
                    z = z2;
                    str = strM;
                    num = (Integer) aVarB.A(eVar, 7, j0.a, num);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    break;
                case 8:
                    z = z2;
                    str = strM;
                    list3 = (List) aVarB.A(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list3);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    break;
                case 9:
                    z = z2;
                    str = strM;
                    list2 = (List) aVarB.A(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), list2);
                    i |= 512;
                    break;
                case 10:
                    z = z2;
                    str = strM;
                    list = (List) aVarB.A(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    break;
                case 11:
                    z = z2;
                    str = strM;
                    str2 = (String) aVarB.A(eVar, 11, o1.a, str2);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
            z2 = z;
            strM = str;
        }
        aVarB.c(eVar);
        return new w(i, strM, str3, str4, fVar, cVar2, cVar3, qVar, num, list3, list2, list, str2);
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        w wVar = (w) obj;
        wVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = w.m;
        String str = wVar.a;
        String str2 = wVar.l;
        List list = wVar.k;
        List list2 = wVar.j;
        List list3 = wVar.i;
        Integer num = wVar.h;
        q qVar = wVar.g;
        c cVar = wVar.f;
        c cVar2 = wVar.e;
        f fVar = wVar.d;
        String str3 = wVar.c;
        String str4 = wVar.b;
        bVarB.B(eVar, 0, str);
        if (bVarB.q(eVar) || str4 != null) {
            bVarB.k(eVar, 1, o1.a, str4);
        }
        if (bVarB.q(eVar) || str3 != null) {
            bVarB.k(eVar, 2, o1.a, str3);
        }
        if (bVarB.q(eVar) || fVar != null) {
            bVarB.k(eVar, 3, d.a, fVar);
        }
        if (bVarB.q(eVar) || cVar2 != null) {
            bVarB.k(eVar, 4, a.a, cVar2);
        }
        if (bVarB.q(eVar) || cVar != null) {
            bVarB.k(eVar, 5, a.a, cVar);
        }
        if (bVarB.q(eVar) || qVar != null) {
            bVarB.k(eVar, 6, o.a, qVar);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 7, j0.a, num);
        }
        if (bVarB.q(eVar) || list3 != null) {
            bVarB.k(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list3);
        }
        if (bVarB.q(eVar) || list2 != null) {
            bVarB.k(eVar, 9, (kotlinx.serialization.b) hVarArr[9].getValue(), list2);
        }
        if (bVarB.q(eVar) || list != null) {
            bVarB.k(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list);
        }
        if (bVarB.q(eVar) || str2 != null) {
            bVarB.k(eVar, 11, o1.a, str2);
        }
        bVarB.c(eVar);
    }
}
