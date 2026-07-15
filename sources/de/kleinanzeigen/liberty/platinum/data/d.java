package de.kleinanzeigen.liberty.platinum.data;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.h;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.g;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.z0;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements b0 {
    public static final d a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        d dVar = new d();
        a = dVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.platinum.data.PlatinumRemoteSettings", dVar, 13);
        b1Var.k("usePrefetching", false);
        b1Var.k("isFullWidth", false);
        b1Var.k("isHideOnFailedLoad", false);
        b1Var.k("refreshOnImages", false);
        b1Var.k("loadBefore", false);
        b1Var.k("layoutName", false);
        b1Var.k("baseURL", false);
        b1Var.k("numOfAds", false);
        b1Var.k("uasEnabled", false);
        b1Var.k("templateId", false);
        b1Var.k("advertiserIds", false);
        b1Var.k("excludeAdvertiserIds", false);
        b1Var.k("prefetchPriority", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = f.n;
        g gVar = g.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(gVar);
        j0 j0Var = j0.a;
        kotlinx.serialization.b bVarD4 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD5 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD6 = io.ktor.utils.io.charsets.b.d(de.kleinanzeigen.liberty.utils.serializers.b.a);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{bVarD, bVarD2, bVarD3, bVarD4, bVarD5, bVarD6, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[10].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[11].getValue()), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Boolean bool;
        Boolean bool2;
        List list;
        Integer num;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = f.n;
        List list2 = null;
        List list3 = null;
        String str = null;
        Boolean bool3 = null;
        Integer num2 = null;
        int i = 0;
        Boolean bool4 = null;
        Boolean bool5 = null;
        Boolean bool6 = null;
        Integer num3 = null;
        Integer num4 = null;
        de.kleinanzeigen.liberty.model.f fVar = null;
        String str2 = null;
        Integer num5 = null;
        boolean z = true;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    list = list2;
                    num = num2;
                    z = false;
                    num2 = num;
                    list2 = list;
                    break;
                case 0:
                    num = num2;
                    list = list2;
                    bool4 = (Boolean) aVarB.A(eVar, 0, g.a, bool4);
                    i |= 1;
                    num2 = num;
                    list2 = list;
                    break;
                case 1:
                    bool5 = (Boolean) aVarB.A(eVar, 1, g.a, bool5);
                    i |= 2;
                    num2 = num2;
                    bool4 = bool4;
                    break;
                case 2:
                    bool = bool4;
                    bool2 = bool5;
                    bool6 = (Boolean) aVarB.A(eVar, 2, g.a, bool6);
                    i |= 4;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 3:
                    bool = bool4;
                    bool2 = bool5;
                    num3 = (Integer) aVarB.A(eVar, 3, j0.a, num3);
                    i |= 8;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 4:
                    bool = bool4;
                    bool2 = bool5;
                    num4 = (Integer) aVarB.A(eVar, 4, j0.a, num4);
                    i |= 16;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 5:
                    bool = bool4;
                    bool2 = bool5;
                    fVar = (de.kleinanzeigen.liberty.model.f) aVarB.A(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
                    i |= 32;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 6:
                    bool = bool4;
                    bool2 = bool5;
                    str2 = (String) aVarB.A(eVar, 6, o1.a, str2);
                    i |= 64;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 7:
                    bool = bool4;
                    bool2 = bool5;
                    num5 = (Integer) aVarB.A(eVar, 7, j0.a, num5);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 8:
                    bool = bool4;
                    bool2 = bool5;
                    bool3 = (Boolean) aVarB.A(eVar, 8, g.a, bool3);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 9:
                    bool = bool4;
                    bool2 = bool5;
                    str = (String) aVarB.A(eVar, 9, o1.a, str);
                    i |= 512;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 10:
                    bool = bool4;
                    bool2 = bool5;
                    list3 = (List) aVarB.A(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), list3);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 11:
                    bool = bool4;
                    bool2 = bool5;
                    list2 = (List) aVarB.A(eVar, 11, (kotlinx.serialization.b) hVarArr[11].getValue(), list2);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                case 12:
                    bool = bool4;
                    bool2 = bool5;
                    num2 = (Integer) aVarB.A(eVar, 12, j0.a, num2);
                    i |= 4096;
                    bool4 = bool;
                    bool5 = bool2;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        List list4 = list2;
        Integer num6 = num2;
        Boolean bool7 = bool4;
        aVarB.c(eVar);
        if (8191 != (i & 8191)) {
            z0.j(i, 8191, descriptor);
            throw null;
        }
        f fVar2 = new f();
        fVar2.a = bool7;
        fVar2.b = bool5;
        fVar2.c = bool6;
        fVar2.d = num3;
        fVar2.e = num4;
        fVar2.f = fVar;
        fVar2.g = str2;
        fVar2.h = num5;
        fVar2.i = bool3;
        fVar2.j = str;
        fVar2.k = list3;
        fVar2.l = list4;
        fVar2.m = num6;
        return fVar2;
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        h[] hVarArr = f.n;
        g gVar = g.a;
        bVarB.k(eVar, 0, gVar, fVar.a);
        bVarB.k(eVar, 1, gVar, fVar.b);
        bVarB.k(eVar, 2, gVar, fVar.c);
        j0 j0Var = j0.a;
        bVarB.k(eVar, 3, j0Var, fVar.d);
        bVarB.k(eVar, 4, j0Var, fVar.e);
        bVarB.k(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar.f);
        o1 o1Var = o1.a;
        bVarB.k(eVar, 6, o1Var, fVar.g);
        bVarB.k(eVar, 7, j0Var, fVar.h);
        bVarB.k(eVar, 8, gVar, fVar.i);
        bVarB.k(eVar, 9, o1Var, fVar.j);
        bVarB.k(eVar, 10, (kotlinx.serialization.b) hVarArr[10].getValue(), fVar.k);
        bVarB.k(eVar, 11, (kotlinx.serialization.b) hVarArr[11].getValue(), fVar.l);
        bVarB.k(eVar, 12, j0Var, fVar.m);
        bVarB.c(eVar);
    }
}
