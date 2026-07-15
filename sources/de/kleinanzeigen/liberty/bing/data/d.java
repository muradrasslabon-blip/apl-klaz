package de.kleinanzeigen.liberty.bing.data;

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
        b1 b1Var = new b1("de.kleinanzeigen.liberty.bing.data.BingRemoteSettings", dVar, 16);
        b1Var.k("usePrefetching", false);
        b1Var.k("isFullWidth", false);
        b1Var.k("isHideOnFailedLoad", false);
        b1Var.k("refreshOnImages", false);
        b1Var.k("loadBefore", false);
        b1Var.k("layoutName", false);
        b1Var.k("adUnitId", false);
        b1Var.k("mkt", false);
        b1Var.k("textFormat", false);
        b1Var.k("textDecorations", false);
        b1Var.k("templateId", false);
        b1Var.k("numberOfAds", false);
        b1Var.k("useAdp", false);
        b1Var.k("supportedProductAdExtensions", false);
        b1Var.k("prioritizedKeywordStrategies", false);
        b1Var.k("prefetchPriority", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = f.q;
        g gVar = g.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(gVar);
        j0 j0Var = j0.a;
        kotlinx.serialization.b bVarD4 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD5 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD6 = io.ktor.utils.io.charsets.b.d(de.kleinanzeigen.liberty.utils.serializers.b.a);
        kotlinx.serialization.b bVarD7 = io.ktor.utils.io.charsets.b.d(j0Var);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{bVarD, bVarD2, bVarD3, bVarD4, bVarD5, bVarD6, bVarD7, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[13].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[14].getValue()), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = f.q;
        Integer num5 = null;
        String str = null;
        Boolean bool = null;
        String str2 = null;
        Boolean bool2 = null;
        int i = 0;
        List list = null;
        List list2 = null;
        Integer num6 = null;
        Integer num7 = null;
        Integer num8 = null;
        de.kleinanzeigen.liberty.model.f fVar = null;
        Integer num9 = null;
        String str3 = null;
        boolean z = true;
        Boolean bool3 = null;
        Boolean bool4 = null;
        Boolean bool5 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z = false;
                    bool2 = bool2;
                    list2 = list2;
                    num6 = num6;
                    num8 = num8;
                    bool3 = bool3;
                    list = list;
                    i = i;
                    break;
                case 0:
                    num3 = num6;
                    num4 = num7;
                    bool2 = bool2;
                    list2 = list2;
                    num8 = num8;
                    bool3 = (Boolean) aVarB.A(eVar, 0, g.a, bool3);
                    i |= 1;
                    list = list;
                    num7 = num4;
                    num6 = num3;
                    break;
                case 1:
                    num3 = num6;
                    num4 = num7;
                    bool4 = (Boolean) aVarB.A(eVar, 1, g.a, bool4);
                    num8 = num8;
                    i |= 2;
                    list = list;
                    list2 = list2;
                    num7 = num4;
                    num6 = num3;
                    break;
                case 2:
                    num3 = num6;
                    bool5 = (Boolean) aVarB.A(eVar, 2, g.a, bool5);
                    num8 = num8;
                    i |= 4;
                    num7 = num7;
                    list2 = list2;
                    num6 = num3;
                    break;
                case 3:
                    int i2 = i;
                    num3 = num6;
                    num7 = (Integer) aVarB.A(eVar, 3, j0.a, num7);
                    num8 = num8;
                    i = i2 | 8;
                    num6 = num3;
                    break;
                case 4:
                    num8 = (Integer) aVarB.A(eVar, 4, j0.a, num8);
                    i |= 16;
                    num7 = num7;
                    break;
                case 5:
                    num = num7;
                    num2 = num8;
                    fVar = (de.kleinanzeigen.liberty.model.f) aVarB.A(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
                    i |= 32;
                    num7 = num;
                    num8 = num2;
                    break;
                case 6:
                    num = num7;
                    num2 = num8;
                    num9 = (Integer) aVarB.A(eVar, 6, j0.a, num9);
                    i |= 64;
                    num7 = num;
                    num8 = num2;
                    break;
                case 7:
                    num = num7;
                    num2 = num8;
                    str3 = (String) aVarB.A(eVar, 7, o1.a, str3);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    num7 = num;
                    num8 = num2;
                    break;
                case 8:
                    num = num7;
                    num2 = num8;
                    str2 = (String) aVarB.A(eVar, 8, o1.a, str2);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    num7 = num;
                    num8 = num2;
                    break;
                case 9:
                    num = num7;
                    num2 = num8;
                    bool = (Boolean) aVarB.A(eVar, 9, g.a, bool);
                    i |= 512;
                    num7 = num;
                    num8 = num2;
                    break;
                case 10:
                    num = num7;
                    num2 = num8;
                    str = (String) aVarB.A(eVar, 10, o1.a, str);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    num7 = num;
                    num8 = num2;
                    break;
                case 11:
                    num = num7;
                    num2 = num8;
                    num5 = (Integer) aVarB.A(eVar, 11, j0.a, num5);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    num7 = num;
                    num8 = num2;
                    break;
                case 12:
                    num = num7;
                    num2 = num8;
                    bool2 = (Boolean) aVarB.A(eVar, 12, g.a, bool2);
                    i |= 4096;
                    num7 = num;
                    num8 = num2;
                    break;
                case 13:
                    num = num7;
                    num2 = num8;
                    list = (List) aVarB.A(eVar, 13, (kotlinx.serialization.b) hVarArr[13].getValue(), list);
                    i |= 8192;
                    num7 = num;
                    num8 = num2;
                    break;
                case 14:
                    num = num7;
                    num2 = num8;
                    list2 = (List) aVarB.A(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), list2);
                    i |= 16384;
                    num7 = num;
                    num8 = num2;
                    break;
                case 15:
                    num = num7;
                    num2 = num8;
                    num6 = (Integer) aVarB.A(eVar, 15, j0.a, num6);
                    i |= 32768;
                    num7 = num;
                    num8 = num2;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        int i3 = i;
        List list3 = list;
        List list4 = list2;
        Integer num10 = num6;
        Integer num11 = num7;
        Integer num12 = num8;
        Boolean bool6 = bool3;
        Boolean bool7 = bool4;
        Boolean bool8 = bool5;
        Boolean bool9 = bool2;
        aVarB.c(eVar);
        if (65535 != (i3 & 65535)) {
            z0.j(i3, 65535, descriptor);
            throw null;
        }
        f fVar2 = new f();
        fVar2.a = bool6;
        fVar2.b = bool7;
        fVar2.c = bool8;
        fVar2.d = num11;
        fVar2.e = num12;
        fVar2.f = fVar;
        fVar2.g = num9;
        fVar2.h = str3;
        fVar2.i = str2;
        fVar2.j = bool;
        fVar2.k = str;
        fVar2.l = num5;
        fVar2.m = bool9;
        fVar2.n = list3;
        fVar2.o = list4;
        fVar2.p = num10;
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
        h[] hVarArr = f.q;
        g gVar = g.a;
        bVarB.k(eVar, 0, gVar, fVar.a);
        bVarB.k(eVar, 1, gVar, fVar.b);
        bVarB.k(eVar, 2, gVar, fVar.c);
        j0 j0Var = j0.a;
        bVarB.k(eVar, 3, j0Var, fVar.d);
        bVarB.k(eVar, 4, j0Var, fVar.e);
        bVarB.k(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar.f);
        bVarB.k(eVar, 6, j0Var, fVar.g);
        o1 o1Var = o1.a;
        bVarB.k(eVar, 7, o1Var, fVar.h);
        bVarB.k(eVar, 8, o1Var, fVar.i);
        bVarB.k(eVar, 9, gVar, fVar.j);
        bVarB.k(eVar, 10, o1Var, fVar.k);
        bVarB.k(eVar, 11, j0Var, fVar.l);
        bVarB.k(eVar, 12, gVar, fVar.m);
        bVarB.k(eVar, 13, (kotlinx.serialization.b) hVarArr[13].getValue(), fVar.n);
        bVarB.k(eVar, 14, (kotlinx.serialization.b) hVarArr[14].getValue(), fVar.o);
        bVarB.k(eVar, 15, j0Var, fVar.p);
        bVarB.c(eVar);
    }
}
