package de.kleinanzeigen.liberty.dfp.data;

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
        b1 b1Var = new b1("de.kleinanzeigen.liberty.dfp.data.DfpRemoteSettings", dVar, 14);
        b1Var.k("usePrefetching", false);
        b1Var.k("isFullWidth", false);
        b1Var.k("isHideOnFailedLoad", false);
        b1Var.k("refreshOnImages", false);
        b1Var.k("loadBefore", false);
        b1Var.k("layoutName", false);
        b1Var.k("adUnitIdAndroid", false);
        b1Var.k("tabletSize", false);
        b1Var.k("size", false);
        b1Var.k("subtype", false);
        b1Var.k("placeholderSize", false);
        b1Var.k("collapsible", false);
        b1Var.k("page", false);
        b1Var.k("prefetchPriority", false);
        descriptor = b1Var;
    }

    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        h[] hVarArr = f.o;
        g gVar = g.a;
        kotlinx.serialization.b bVarD = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.b bVarD2 = io.ktor.utils.io.charsets.b.d(gVar);
        kotlinx.serialization.b bVarD3 = io.ktor.utils.io.charsets.b.d(gVar);
        j0 j0Var = j0.a;
        kotlinx.serialization.b bVarD4 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD5 = io.ktor.utils.io.charsets.b.d(j0Var);
        kotlinx.serialization.b bVarD6 = io.ktor.utils.io.charsets.b.d(de.kleinanzeigen.liberty.utils.serializers.b.a);
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{bVarD, bVarD2, bVarD3, bVarD4, bVarD5, bVarD6, io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[7].getValue()), io.ktor.utils.io.charsets.b.d((kotlinx.serialization.b) hVarArr[8].getValue()), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(gVar), io.ktor.utils.io.charsets.b.d(o1Var), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Boolean bool;
        Boolean bool2;
        String str;
        Integer num;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        h[] hVarArr = f.o;
        Boolean bool6 = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        String str4 = null;
        int i = 0;
        Integer num2 = null;
        Boolean bool7 = null;
        Boolean bool8 = null;
        Integer num3 = null;
        Integer num4 = null;
        de.kleinanzeigen.liberty.model.f fVar = null;
        String str5 = null;
        List list2 = null;
        boolean z = true;
        Boolean bool9 = null;
        while (z) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    str = str4;
                    num = num2;
                    bool3 = bool8;
                    bool4 = bool9;
                    bool5 = bool6;
                    z = false;
                    bool6 = bool5;
                    bool9 = bool4;
                    bool8 = bool3;
                    str4 = str;
                    num2 = num;
                    break;
                case 0:
                    str = str4;
                    num = num2;
                    bool3 = bool8;
                    Boolean bool10 = bool9;
                    bool5 = bool6;
                    bool4 = (Boolean) aVarB.A(eVar, 0, g.a, bool10);
                    i |= 1;
                    bool7 = bool7;
                    bool6 = bool5;
                    bool9 = bool4;
                    bool8 = bool3;
                    str4 = str;
                    num2 = num;
                    break;
                case 1:
                    num = num2;
                    bool3 = bool8;
                    str = str4;
                    bool7 = (Boolean) aVarB.A(eVar, 1, g.a, bool7);
                    i |= 2;
                    bool8 = bool3;
                    str4 = str;
                    num2 = num;
                    break;
                case 2:
                    num = num2;
                    bool8 = (Boolean) aVarB.A(eVar, 2, g.a, bool8);
                    i |= 4;
                    bool7 = bool7;
                    num2 = num;
                    break;
                case 3:
                    bool = bool7;
                    bool2 = bool8;
                    num3 = (Integer) aVarB.A(eVar, 3, j0.a, num3);
                    i |= 8;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 4:
                    bool = bool7;
                    bool2 = bool8;
                    num4 = (Integer) aVarB.A(eVar, 4, j0.a, num4);
                    i |= 16;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 5:
                    bool = bool7;
                    bool2 = bool8;
                    fVar = (de.kleinanzeigen.liberty.model.f) aVarB.A(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
                    i |= 32;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 6:
                    bool = bool7;
                    bool2 = bool8;
                    str5 = (String) aVarB.A(eVar, 6, o1.a, str5);
                    i |= 64;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 7:
                    bool = bool7;
                    bool2 = bool8;
                    list2 = (List) aVarB.A(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), list2);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 8:
                    bool = bool7;
                    bool2 = bool8;
                    list = (List) aVarB.A(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), list);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 9:
                    bool = bool7;
                    bool2 = bool8;
                    str3 = (String) aVarB.A(eVar, 9, o1.a, str3);
                    i |= 512;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 10:
                    bool = bool7;
                    bool2 = bool8;
                    str2 = (String) aVarB.A(eVar, 10, o1.a, str2);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 11:
                    bool = bool7;
                    bool2 = bool8;
                    bool6 = (Boolean) aVarB.A(eVar, 11, g.a, bool6);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 12:
                    bool = bool7;
                    bool2 = bool8;
                    str4 = (String) aVarB.A(eVar, 12, o1.a, str4);
                    i |= 4096;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                case 13:
                    bool = bool7;
                    bool2 = bool8;
                    num2 = (Integer) aVarB.A(eVar, 13, j0.a, num2);
                    i |= 8192;
                    bool7 = bool;
                    bool8 = bool2;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        String str6 = str4;
        Integer num5 = num2;
        Boolean bool11 = bool8;
        Boolean bool12 = bool9;
        Boolean bool13 = bool6;
        Boolean bool14 = bool7;
        aVarB.c(eVar);
        if (16383 != (i & 16383)) {
            z0.j(i, 16383, descriptor);
            throw null;
        }
        f fVar2 = new f();
        fVar2.a = bool12;
        fVar2.b = bool14;
        fVar2.c = bool11;
        fVar2.d = num3;
        fVar2.e = num4;
        fVar2.f = fVar;
        fVar2.g = str5;
        fVar2.h = list2;
        fVar2.i = list;
        fVar2.j = str3;
        fVar2.k = str2;
        fVar2.l = bool13;
        fVar2.m = str6;
        fVar2.n = num5;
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
        h[] hVarArr = f.o;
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
        bVarB.k(eVar, 7, (kotlinx.serialization.b) hVarArr[7].getValue(), fVar.h);
        bVarB.k(eVar, 8, (kotlinx.serialization.b) hVarArr[8].getValue(), fVar.i);
        bVarB.k(eVar, 9, o1Var, fVar.j);
        bVarB.k(eVar, 10, o1Var, fVar.k);
        bVarB.k(eVar, 11, gVar, fVar.l);
        bVarB.k(eVar, 12, o1Var, fVar.m);
        bVarB.k(eVar, 13, j0Var, fVar.n);
        bVarB.c(eVar);
    }
}
