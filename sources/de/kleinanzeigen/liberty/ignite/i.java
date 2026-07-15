package de.kleinanzeigen.liberty.ignite;

import androidx.transition.l0;
import com.amazon.aps.shared.analytics.APSEvent;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.List;
import kotlin.collections.g0;
import kotlin.jvm.internal.n;
import kotlinx.serialization.internal.b0;
import kotlinx.serialization.internal.b1;
import kotlinx.serialization.internal.j0;
import kotlinx.serialization.internal.o1;

/* JADX INFO: compiled from: r8-map-id-c14cbe1d17976b430fc06e39085cab0c13fe435ce6db7f2610cd557b57b51af9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i implements b0 {
    public static final i a;
    private static final kotlinx.serialization.descriptors.e descriptor;

    static {
        i iVar = new i();
        a = iVar;
        b1 b1Var = new b1("de.kleinanzeigen.liberty.ignite.EcgNativeSettings", iVar, 14);
        b1Var.k("usePrefetching", true);
        b1Var.k("isFullWidth", true);
        b1Var.k("isHideOnFailedLoad", true);
        b1Var.k("refreshOnImages", true);
        b1Var.k("loadBefore", true);
        b1Var.k("layoutName", true);
        b1Var.k("baseURL", true);
        b1Var.k("templateId", true);
        b1Var.k("numberOfAds", true);
        b1Var.k("action", true);
        b1Var.k("channel", true);
        b1Var.k("subType", true);
        b1Var.k("icasExperimentTags", true);
        b1Var.k("prefetchPriority", true);
        descriptor = b1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.serialization.internal.b0
    public final kotlinx.serialization.b[] childSerializers() {
        kotlin.h[] hVarArr = k.o;
        kotlinx.serialization.internal.g gVar = kotlinx.serialization.internal.g.a;
        j0 j0Var = j0.a;
        o1 o1Var = o1.a;
        return new kotlinx.serialization.b[]{gVar, gVar, gVar, io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(j0Var), io.ktor.utils.io.charsets.b.d(de.kleinanzeigen.liberty.utils.serializers.b.a), o1Var, o1Var, io.ktor.utils.io.charsets.b.d(j0Var), o1Var, o1Var, o1Var, hVarArr[12].getValue(), io.ktor.utils.io.charsets.b.d(j0Var)};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(kotlinx.serialization.encoding.c cVar) {
        Integer num;
        kotlin.h[] hVarArr;
        boolean z;
        kotlin.h[] hVarArr2;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.a aVarB = cVar.b(eVar);
        kotlin.h[] hVarArr3 = k.o;
        Integer num2 = null;
        List list = null;
        Integer num3 = null;
        boolean z2 = true;
        int i = 0;
        boolean zX = false;
        boolean zX2 = false;
        boolean zX3 = false;
        Integer num4 = null;
        Integer num5 = null;
        de.kleinanzeigen.liberty.model.f fVar = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        while (z2) {
            int iN = aVarB.n(eVar);
            switch (iN) {
                case -1:
                    z2 = false;
                    break;
                case 0:
                    hVarArr = hVarArr3;
                    z = z2;
                    zX = aVarB.x(eVar, 0);
                    i |= 1;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 1:
                    hVarArr2 = hVarArr3;
                    zX2 = aVarB.x(eVar, 1);
                    i |= 2;
                    hVarArr3 = hVarArr2;
                    break;
                case 2:
                    hVarArr2 = hVarArr3;
                    zX3 = aVarB.x(eVar, 2);
                    i |= 4;
                    hVarArr3 = hVarArr2;
                    break;
                case 3:
                    hVarArr = hVarArr3;
                    z = z2;
                    num4 = (Integer) aVarB.A(eVar, 3, j0.a, num4);
                    i |= 8;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 4:
                    hVarArr = hVarArr3;
                    z = z2;
                    num5 = (Integer) aVarB.A(eVar, 4, j0.a, num5);
                    i |= 16;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 5:
                    hVarArr = hVarArr3;
                    z = z2;
                    fVar = (de.kleinanzeigen.liberty.model.f) aVarB.A(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
                    i |= 32;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 6:
                    hVarArr2 = hVarArr3;
                    strM = aVarB.m(eVar, 6);
                    i |= 64;
                    hVarArr3 = hVarArr2;
                    break;
                case 7:
                    hVarArr2 = hVarArr3;
                    strM2 = aVarB.m(eVar, 7);
                    i |= UserVerificationMethods.USER_VERIFY_PATTERN;
                    hVarArr3 = hVarArr2;
                    break;
                case 8:
                    hVarArr = hVarArr3;
                    z = z2;
                    num3 = (Integer) aVarB.A(eVar, 8, j0.a, num3);
                    i |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 9:
                    hVarArr2 = hVarArr3;
                    strM3 = aVarB.m(eVar, 9);
                    i |= 512;
                    hVarArr3 = hVarArr2;
                    break;
                case 10:
                    hVarArr2 = hVarArr3;
                    strM4 = aVarB.m(eVar, 10);
                    i |= UserVerificationMethods.USER_VERIFY_ALL;
                    hVarArr3 = hVarArr2;
                    break;
                case 11:
                    hVarArr2 = hVarArr3;
                    strM5 = aVarB.m(eVar, 11);
                    i |= APSEvent.EXCEPTION_LOG_SIZE;
                    hVarArr3 = hVarArr2;
                    break;
                case 12:
                    hVarArr = hVarArr3;
                    z = z2;
                    list = (List) aVarB.D(eVar, 12, (kotlinx.serialization.b) hVarArr[12].getValue(), list);
                    i |= 4096;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                case 13:
                    hVarArr = hVarArr3;
                    z = z2;
                    num2 = (Integer) aVarB.A(eVar, 13, j0.a, num2);
                    i |= 8192;
                    hVarArr3 = hVarArr;
                    z2 = z;
                    break;
                default:
                    l0.e(iN);
                    return null;
            }
        }
        aVarB.c(eVar);
        k kVar = new k();
        if ((i & 1) == 0) {
            kVar.a = false;
        } else {
            kVar.a = zX;
        }
        if ((i & 2) == 0) {
            kVar.b = false;
        } else {
            kVar.b = zX2;
        }
        if ((i & 4) == 0) {
            kVar.c = false;
        } else {
            kVar.c = zX3;
        }
        if ((i & 8) == 0) {
            num = null;
            kVar.d = null;
        } else {
            num = null;
            kVar.d = num4;
        }
        if ((i & 16) == 0) {
            kVar.e = num;
        } else {
            kVar.e = num5;
        }
        if ((i & 32) == 0) {
            kVar.f = de.kleinanzeigen.liberty.model.f.DEFAULT;
        } else {
            kVar.f = fVar;
        }
        if ((i & 64) == 0) {
            kVar.g = "";
        } else {
            kVar.g = strM;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_PATTERN) == 0) {
            kVar.h = "";
        } else {
            kVar.h = strM2;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 0) {
            kVar.i = null;
        } else {
            kVar.i = num3;
        }
        if ((i & 512) == 0) {
            kVar.j = "";
        } else {
            kVar.j = strM3;
        }
        if ((i & UserVerificationMethods.USER_VERIFY_ALL) == 0) {
            kVar.k = "";
        } else {
            kVar.k = strM4;
        }
        if ((i & APSEvent.EXCEPTION_LOG_SIZE) == 0) {
            kVar.l = "";
        } else {
            kVar.l = strM5;
        }
        if ((i & 4096) == 0) {
            kVar.m = g0.a;
        } else {
            kVar.m = list;
        }
        if ((i & 8192) == 0) {
            kVar.n = null;
            return kVar;
        }
        kVar.n = num2;
        return kVar;
    }

    @Override // kotlinx.serialization.b
    public final kotlinx.serialization.descriptors.e getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.b
    public final void serialize(kotlinx.serialization.encoding.d dVar, Object obj) {
        Integer num;
        k kVar = (k) obj;
        kVar.getClass();
        Integer num2 = kVar.n;
        List list = kVar.m;
        String str = kVar.l;
        String str2 = kVar.k;
        String str3 = kVar.j;
        Integer num3 = kVar.i;
        String str4 = kVar.h;
        String str5 = kVar.g;
        de.kleinanzeigen.liberty.model.f fVar = kVar.f;
        Integer num4 = kVar.e;
        Integer num5 = kVar.d;
        boolean z = kVar.c;
        boolean z2 = kVar.b;
        boolean z3 = kVar.a;
        kotlinx.serialization.descriptors.e eVar = descriptor;
        kotlinx.serialization.encoding.b bVarB = dVar.b(eVar);
        kotlin.h[] hVarArr = k.o;
        if (bVarB.q(eVar) || z3) {
            num = num2;
            bVarB.z(eVar, 0, z3);
        } else {
            num = num2;
        }
        if (bVarB.q(eVar) || z2) {
            bVarB.z(eVar, 1, z2);
        }
        if (bVarB.q(eVar) || z) {
            bVarB.z(eVar, 2, z);
        }
        if (bVarB.q(eVar) || num5 != null) {
            bVarB.k(eVar, 3, j0.a, num5);
        }
        if (bVarB.q(eVar) || num4 != null) {
            bVarB.k(eVar, 4, j0.a, num4);
        }
        if (bVarB.q(eVar) || fVar != de.kleinanzeigen.liberty.model.f.DEFAULT) {
            bVarB.k(eVar, 5, de.kleinanzeigen.liberty.utils.serializers.b.a, fVar);
        }
        if (bVarB.q(eVar) || !n.d(str5, "")) {
            bVarB.B(eVar, 6, str5);
        }
        if (bVarB.q(eVar) || !n.d(str4, "")) {
            bVarB.B(eVar, 7, str4);
        }
        if (bVarB.q(eVar) || num3 != null) {
            bVarB.k(eVar, 8, j0.a, num3);
        }
        if (bVarB.q(eVar) || !n.d(str3, "")) {
            bVarB.B(eVar, 9, str3);
        }
        if (bVarB.q(eVar) || !n.d(str2, "")) {
            bVarB.B(eVar, 10, str2);
        }
        if (bVarB.q(eVar) || !n.d(str, "")) {
            bVarB.B(eVar, 11, str);
        }
        if (bVarB.q(eVar) || !n.d(list, g0.a)) {
            bVarB.g(eVar, 12, (kotlinx.serialization.b) hVarArr[12].getValue(), list);
        }
        if (bVarB.q(eVar) || num != null) {
            bVarB.k(eVar, 13, j0.a, num);
        }
        bVarB.c(eVar);
    }
}
